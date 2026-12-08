package cl.duoc.examen_final_verona_1.Controller;

import cl.duoc.examen_final_verona_1.model.*;
import javafx.scene.control.*;

import java.util.Locale;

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

    private Prenda prendaEditando;

    public void initialize(){
        comboboxPrenda.getItems().addAll("Polera", "Pantalon", "Camisa");
        comboboxTalla.getItems().addAll("S", "M", "L");
        comboboxTipoManga.getItems().addAll("Larga", "Corta");
        comboboxTipoMaterial.getItems().addAll("Algodón", "Poliester");
        comboboxTipoCorte.getItems().addAll("Recto", "Ancho");
        comboboxTipoTela.getItems().addAll("Mezclilla", "Algodón");
        comboboxTipoCuello.getItems().addAll("Redondo", "En V");
        comboboxTipoBoton.getItems().addAll("Chico", "Grande");

        cargaCompradores();
    }

    public void cargaCompradores(){
        comboboxRegistrado.getItems().clear();

        for (Comprador c : PrendaController.compradores) {
            comboboxRegistrado.getItems().add(c.getRut());
        }
    }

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
                lblMensaje.setText("Debe seleccionar tipo, talla y fecha");
                return;
            }

            double precio = Double.parseDouble(txtPrecio.getText());

            if(precio <=0){
                lblMensaje.setText("Elprecio debe ser mayor a cero");
                return;
            }

            Comprador comprador =  null;

            if(checkboxEstaRegistrado.isSelected()){

                String rut  = comboboxRegistrado.getValue();
                if(rut == null{
                    lblMensaje.setText("Debe seleccionar un comprador");
                    return;
                }

                for(Comprador c : PrendaController.compradores){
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
                    lblMensaje.setText("Complete los datos del comprador");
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

            String codigo = txtCodigo.getText().trim();
            String nombre = txtNombrePrenda.getText().trim();
            String talla = comboboxTalla.getValue();
            String color = txtColor.getText();
            String marca = txtMarca.getText();
            java.time.LocalDate fecha = dateFecha.getValue();
            String tipo = comboboxPrenda.getValue();

            for(Prenda existente : PrendaController.prendas){
                if(existente.getCodigo().equalsIgnoreCase(codigo) && existente != prendaEditando){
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

            Comprador.agregarPrenda(p);




        } catch (Exception e) {
            throw new RuntimeException(e);
        }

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

        cargaCompradores();
    }
}
