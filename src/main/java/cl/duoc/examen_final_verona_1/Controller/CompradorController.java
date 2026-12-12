package cl.duoc.examen_final_verona_1.Controller;

import cl.duoc.examen_final_verona_1.model.*;
import cl.duoc.examen_final_verona_1.repository.CompradorRepository;
import cl.duoc.examen_final_verona_1.repository.PrendaRepository;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.sql.SQLException;


public class CompradorController {
    public CheckBox checkboxEstaRegistrado;
    public TextField txtRUT;
    public TextField txtNombreComprador;
    public TextField txtApellido;
    public CheckBox checkboxEsSocio;
    public ComboBox<String> comboboxPrenda;
    public TextField txtCodigo;
    public TextField txtNombrePrenda;
    public TextField txtPrecio;
    public ComboBox<String> comboboxTalla;
    public TextField txtColor;
    public TextField txtMarca;
    public DatePicker dateFecha;
    public ComboBox<String> comboboxTipoManga;
    public ComboBox<String>comboboxTipoMaterial;
    public ComboBox<String> comboboxTipoCorte;
    public ComboBox<String> comboboxTipoTela;
    public ComboBox<String> comboboxTipoCuello;
    public ComboBox<String> comboboxTipoBoton;
    public ComboBox<String> comboboxRegistrado;
    public Label lblMensaje;
    public Label LblTipoCuello;
    public Label LblTipoBoton;
    public Label LblTipoManga;
    public Label LblTipoCorte;
    public Label LblTipoMaterial;
    public Label LblPantalon;
    public Label LblCamisa;
    public Label LblPolera;
    public Label LblTipoTela;

    private Prenda prendaEditando;

    public void initialize(){
        comboboxPrenda.getItems().addAll("Polera", "Pantalon", "Camisa");
        comboboxTalla.getItems().addAll("S", "M", "L");
        comboboxTipoManga.getItems().addAll("Larga", "Corta");
        comboboxTipoMaterial.getItems().addAll("Algodón", "Poliéster");
        comboboxTipoCorte.getItems().addAll("Recto", "Ancho");
        comboboxTipoTela.getItems().addAll("Mezclilla", "Algodón");
        comboboxTipoCuello.getItems().addAll("Redondo", "En V");
        comboboxTipoBoton.getItems().addAll("Chico", "Grande");

        cargaCompradores();
        comboboxPrenda.valueProperty().addListener((observable, oldValue, newValue) -> actualizarCamposPorTipo(newValue));
        actualizarCamposPorTipo(null);

        checkboxEstaRegistrado.selectedProperty().addListener((observable, oldValue, isSelected) -> actualizarCamposComprador(isSelected) );
        actualizarCamposComprador(false);

        comboboxRegistrado.getSelectionModel().selectedItemProperty().addListener(((observable, oldValue, rutSeleccionado) ->
                autocompletarDatosComprador(rutSeleccionado) ));
        txtRUT.textProperty().addListener((observable, oldValue, newValue) -> verificarCamposManuales());
        txtNombreComprador.textProperty().addListener((observable, oldValue, newValue) -> verificarCamposManuales());
        txtApellido.textProperty().addListener((observable, oldValue, newValue) -> verificarCamposManuales());
    }

    private void actualizarCamposPorTipo(String tipo){
        boolean esPolera = "Polera".equals(tipo);
        boolean esPantalon = "Pantalon".equals(tipo);
        boolean esCamisa = "Camisa".equals(tipo);

        LblPolera.setDisable(!esPolera);
        LblTipoManga.setDisable(!esPolera);
        LblTipoMaterial.setDisable(!esPolera);
        comboboxTipoManga.setDisable(!esPolera);
        comboboxTipoMaterial.setDisable(!esPolera);
        if(!esPolera){
            comboboxTipoManga.setValue(null);
            comboboxTipoMaterial.setValue(null);
        }

        if(esPolera){
            txtCodigo.setPromptText("PO-0001");
        } else if (esPantalon) {
            txtCodigo.setPromptText("PA-0001");
        } else if (esCamisa) {
            txtCodigo.setPromptText("CA-0001");
        }else{
            txtCodigo.setPromptText("PO-0001");
        }

        LblPantalon.setDisable(!esPantalon);
        LblTipoCorte.setDisable(!esPantalon);
        LblTipoTela.setDisable(!esPantalon);
        comboboxTipoCorte.setDisable((!esPantalon));
        comboboxTipoTela.setDisable(!esPantalon);
        if(!esPantalon){
            comboboxTipoCorte.setValue(null);
            comboboxTipoTela.setValue(null);
        }

        LblCamisa.setDisable(!esCamisa);
        LblTipoCuello.setDisable(!esCamisa);
        LblTipoBoton.setDisable(!esCamisa);
        comboboxTipoCuello.setDisable(!esCamisa);
        comboboxTipoBoton.setDisable(!esCamisa);
        if(!esCamisa){
            comboboxTipoCuello.setValue(null);
            comboboxTipoBoton.setValue(null);
        }

    }

    private void autocompletarDatosComprador(String rutSeleccionado){
        txtRUT.clear();
        txtNombreComprador.clear();
        txtApellido.clear();
        checkboxEsSocio.setSelected(false);
        if(rutSeleccionado == null || rutSeleccionado.isBlank()){
            return;
        }
        String rutBuscado = rutSeleccionado.trim();
        Comprador encontrado = null;

        for(Comprador c : PrendaController.compradores ){
            if(c.getRut() != null && c.getRut().trim().equalsIgnoreCase(rutBuscado)){
                encontrado = c;
                break;
            }
        }

        if(encontrado == null){
            try {
                encontrado = new CompradorRepository().obtenerComprador(rutBuscado);
            } catch (SQLException ex) {
                lblMensaje.setText("Error al cargar comprador: " + ex.getMessage());
            }
        }

        if(encontrado != null){
            txtRUT.setText(encontrado.getRut());
            txtNombreComprador.setText(encontrado.getNombre());
            txtApellido.setText(encontrado.getApellido());
            checkboxEsSocio.setSelected(encontrado.isEsSocio());
        }
    }

    private void actualizarCamposComprador(boolean yaRegistrado){
        comboboxRegistrado.setDisable(!yaRegistrado);
        txtRUT.setDisable(yaRegistrado);
        txtNombreComprador.setDisable(yaRegistrado);
        txtApellido.setDisable(yaRegistrado);
        checkboxEsSocio.setDisable(yaRegistrado);

        if(yaRegistrado){
            txtRUT.clear();
            txtNombreComprador.clear();
            txtApellido.clear();
            checkboxEsSocio.setSelected(false);
        }else {
            comboboxRegistrado.setValue(null);
            txtRUT.clear();
            txtNombreComprador.clear();
            txtApellido.clear();
            checkboxEsSocio.setSelected(false);
        }
    }

    private void verificarCamposManuales(){
        if(!checkboxEstaRegistrado.isSelected()){
            boolean escribiendo = !txtRUT.getText().isBlank() || !txtNombreComprador.getText().isBlank()
                    || !txtApellido.getText().isBlank();
            checkboxEstaRegistrado.setDisable(escribiendo);
        }
    }

    public void cargaCompradores(){
        comboboxRegistrado.getItems().clear();
        for (Comprador c : PrendaController.compradores) {
            comboboxRegistrado.getItems().add(c.getRut());
        }
    }

    @FXML
    public void registrarPrenda(){
        try {
            if(txtCodigo.getText().isBlank() || txtNombrePrenda.getText().isBlank() ||
            txtPrecio.getText().isBlank() || txtColor.getText().isBlank() || txtMarca.getText().isBlank()) {
                lblMensaje.setText("Debe completar los campos obligatorios");
                return;
            }
            if(comboboxPrenda.getValue() == null ||
            comboboxTalla.getValue() == null ||
            dateFecha.getValue() == null){
                lblMensaje.setText("Debe seleccionar tipo de prenda, talla y fecha");
                return;
            }
            double precio = Double.parseDouble(txtPrecio.getText());
            if(precio <=0){
                lblMensaje.setText("El precio debe ser mayor a cero");
                return;
            }

            String codigo = txtCodigo.getText().trim();
            String nombre = txtNombrePrenda.getText().trim();
            String talla = comboboxTalla.getValue();
            String color = txtColor.getText();
            String marca = txtMarca.getText();
            java.time.LocalDate fecha = dateFecha.getValue();
            String tipo = comboboxPrenda.getValue();

            if(prendaEditando == null && !validarCodigoPorTipo(tipo, codigo)){
                lblMensaje.setText("Código invalido para " + tipo + "((Polera: PO-4 digitos), (Pantalon: PA-4 digitos) o (Camisa: CA-4digitos))");
                return;
            }

            if(prendaEditando != null){
                if(txtNombreComprador.getText().isBlank() || txtApellido.getText().isBlank()){
                    lblMensaje.setText("Complete nombre y apellido del comprador");
                    return;
                }
                prendaEditando.setNombre(nombre);
                prendaEditando.setPrecio(precio);
                prendaEditando.setTalla(talla);
                prendaEditando.setColor(color);
                prendaEditando.setMarca(marca);
                prendaEditando.setFechaIngreso(fecha);

                if(prendaEditando instanceof Polera ){
                    Polera polera = (Polera) prendaEditando;
                    if(comboboxTipoManga.getValue() == null || comboboxTipoMaterial.getValue() == null){
                        lblMensaje.setText("Seleccione el tipo de manga y material");
                        return;
                    }
                    polera.setTipoManga(comboboxTipoManga.getValue());
                    polera.setMaterial(comboboxTipoMaterial.getValue());
                } else if (prendaEditando instanceof  Pantalon) {
                    Pantalon pantalon = (Pantalon) prendaEditando;
                    if (comboboxTipoCorte.getValue() == null || comboboxTipoTela.getValue() == null){
                        lblMensaje.setText("Seleccione el tipo de corte y tela");
                        return;
                    }
                    pantalon.setTipoCorte(comboboxTipoCorte.getValue());
                    pantalon.setTipoTela(comboboxTipoTela.getValue());
                } else if (prendaEditando instanceof Camisa) {
                    Camisa camisa = (Camisa) prendaEditando;
                    if(comboboxTipoCuello.getValue() == null || comboboxTipoBoton.getValue() == null){
                        lblMensaje.setText("Seleccione el tipo de cuello y botón");
                        return;
                    }
                    camisa.setTipoCuello(comboboxTipoCuello.getValue());
                    camisa.setTipoBoton(comboboxTipoBoton.getValue());
                }
                Comprador compradorActual = prendaEditando.getComprador();
                boolean respComprador = true;
                if(compradorActual != null){
                    compradorActual.setNombre(txtNombreComprador.getText().trim());
                    compradorActual.setApellido(txtApellido.getText().trim());
                    compradorActual.setEsSocio(checkboxEsSocio.isSelected());
                    respComprador = new CompradorRepository().modificarComprador(compradorActual);
                }
                if (respComprador) {
                    boolean respPrenda = new PrendaRepository().modificarPrenda(prendaEditando);
                    if(respPrenda){
                        lblMensaje.setText("Prenda y comprador modificados");
                        cerrarVentana();
                    }else {
                        lblMensaje.setText("Prenda no modificada en BD");
                    }
                }else{
                    lblMensaje.setText("Comprador no modificado en la BD");
                }
                return;
            }

            Comprador comprador = null;
            boolean esCompradorNuevo = !checkboxEstaRegistrado.isSelected();

            if(checkboxEstaRegistrado.isSelected()){
                String rut = comboboxRegistrado.getValue();
                if(rut == null){
                    lblMensaje.setText("Debe seleccionar un comprador");
                    return;
                }
                for (Comprador c : PrendaController.compradores){
                    if(c.getRut().equalsIgnoreCase(rut)){
                        comprador = c;
                        break;
                    }
                }
                if(comprador == null){
                    lblMensaje.setText("Comprador no encontrado");
                    return;
                }
            }else {
                if(txtRUT.getText().isBlank() || txtNombreComprador.getText().isBlank() || txtApellido.getText().isBlank()){
                    lblMensaje.setText("Complete los  datos del comprador");
                    return;
                }

                String rut = txtRUT.getText().trim();

                for(Comprador c : PrendaController.compradores){
                    if(c.getRut().equalsIgnoreCase(rut)){
                        lblMensaje.setText("El comprador ya esta registrado");
                        return;
                    }
                }
                comprador = new Comprador(rut, txtNombreComprador.getText(), txtApellido.getText(), checkboxEsSocio.isSelected());
            }

            if(new PrendaRepository().obtenerPrenda(codigo) != null){
                lblMensaje.setText("El código de la prenda ya existe en la BD");
                return;
            }
            for(Prenda existente : PrendaController.prendas){
                if(existente.getCodigo().equalsIgnoreCase(codigo)){
                    lblMensaje.setText("El código de la prenda ya existe");
                    return;
                }
            }
            Prenda p;

            if(tipo.equals("Polera")){
                String manga = comboboxTipoManga.getValue();
                String material = comboboxTipoMaterial.getValue();
                if(manga == null || material == null){
                    lblMensaje.setText("Seleccione el tipo de manga y material");
                    return;
                }
                p = new Polera(codigo, nombre, precio, talla, color, marca,fecha, manga, material);

            } else if (tipo.equals("Pantalon")) {
                String corte = comboboxTipoCorte.getValue();
                String tela = comboboxTipoTela.getValue();
                if(corte == null || tela == null){
                    lblMensaje.setText("Seleccione el tipo de corte y tela");
                    return;
                }
                p = new Pantalon(codigo, nombre, precio, talla, color, marca, fecha, corte, tela);

            }else{
                String cuello =  comboboxTipoCuello.getValue();
                String boton = comboboxTipoBoton.getValue();
                if(cuello == null || boton == null){
                    lblMensaje.setText("Seleccione el tipo de cuello y botón");
                    return;
                }
                p = new Camisa(codigo, nombre, precio, talla, color, marca, fecha, cuello, boton);
            }

            comprador.agregarPrenda(p);
            boolean respComprador = true;
            if(esCompradorNuevo){
                respComprador = new CompradorRepository().agregarComprador(comprador);
            }
            if(respComprador){
                if(esCompradorNuevo){
                    PrendaController.compradores.add(comprador);
                }
                boolean resPrenda = new PrendaRepository().agregarPrenda(p);
                if(resPrenda){
                    PrendaController.prendas.add(p);
                    lblMensaje.setText("Prenda registrada");
                    cerrarVentana();
                }else {
                    lblMensaje.setText("Prenda no registrada en BD");
                }
            }else {
                lblMensaje.setText("Comprador no registrado en BD");
            }
        } catch (NumberFormatException ex) {
            lblMensaje.setText("Debe ingresar un precio válido");
        } catch (Exception ex) {
            lblMensaje.setText("Error: "+ex.getMessage());
        }

    }

    public void cargarPrendaParaEditar(Prenda p){
        prendaEditando = p;

        txtCodigo.setText(p.getCodigo());
        txtCodigo.setDisable(true);

        txtNombrePrenda.setText(p.getNombre());
        txtPrecio.setText(String.valueOf(p.getPrecio()));
        txtColor.setText(p.getColor());
        txtMarca.setText(p.getMarca());
        comboboxTalla.setValue(p.getTalla());
        dateFecha.setValue(p.getFechaIngreso());

        Comprador c = p.getComprador();
        if(c != null){
            checkboxEstaRegistrado.setSelected(false);
            checkboxEstaRegistrado.setDisable(true);
            comboboxRegistrado.setDisable(true);

            txtRUT.setText(c.getRut());
            txtRUT.setDisable(true);
            txtNombreComprador.setText(c.getNombre());
            txtNombreComprador.setDisable(false);
            txtApellido.setText(c.getApellido());
            txtApellido.setDisable(false);
            checkboxEsSocio.setSelected(c.isEsSocio());
            checkboxEsSocio.setDisable(false);

        }
        if(p instanceof Polera){
            Polera polera = (Polera) p;
            comboboxPrenda.setValue("Polera");
            actualizarCamposPorTipo("Polera");
            comboboxTipoManga.setValue(polera.getTipoManga());
            comboboxTipoMaterial.setValue(polera.getMaterial());
        } else if (p instanceof  Pantalon) {
            Pantalon pantalon = (Pantalon) p;
            comboboxPrenda.setValue("Pantalon");
            actualizarCamposPorTipo("Pantalon");
            comboboxTipoCorte.setValue(pantalon.getTipoCorte());
            comboboxTipoTela.setValue(pantalon.getTipoTela());
        } else if (p instanceof  Camisa) {
            Camisa camisa = (Camisa) p;
            comboboxPrenda.setValue("Camisa");
            actualizarCamposPorTipo("Camisa");
            comboboxTipoCuello.setValue(camisa.getTipoCuello());
            comboboxTipoBoton.setValue(camisa.getTipoBoton());

        }
        comboboxPrenda.setDisable(true);
        lblMensaje.setText("Modificando prenda: " + p.getCodigo());
    }

    public void cancelar(){
        cerrarVentana();
    }

    private void cerrarVentana(){
        Stage stage = (Stage) txtCodigo.getScene().getWindow();
        stage.close();
    }

    public void limpiar(){
        txtRUT.clear();
        txtNombreComprador.clear();
        txtApellido.clear();

        txtCodigo.clear();
        txtNombrePrenda.clear();
        txtPrecio.clear();

        txtColor.clear();
        txtMarca.clear();

        dateFecha.setValue(null);

        comboboxPrenda.setValue(null);
        comboboxTalla.setValue(null);

        comboboxTipoManga.setValue(null);
        comboboxTipoMaterial.setValue(null);

        comboboxTipoCorte.setValue(null);
        comboboxTipoTela.setValue(null);

        comboboxTipoCuello.setValue(null);
        comboboxTipoBoton.setValue(null);

        checkboxEstaRegistrado.setSelected(false);

        lblMensaje.setText("-");

        checkboxEsSocio.setSelected(false);
        cargaCompradores();
    }

    private boolean validarCodigoPorTipo(String tipo, String codigo){
        String codigoEsperado;
        if("Polera".equals(tipo)){
            codigoEsperado = "PO-";
        } else if ("Pantalon".equals(tipo)) {
            codigoEsperado = "PA-";
        } else{
            codigoEsperado = "CA-";
        }
        if(codigo.length() != 7 || !codigo.startsWith(codigoEsperado)){
            return false;
        }
        String numeros = codigo.substring(3);
        for (int i =0; i < numeros.length(); i++){
            if(!Character.isDigit(numeros.charAt(1))){
                return false;
            }
        }
        return true;
    }
}
