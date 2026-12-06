package cl.duoc.examen_final_verona_1.Controller;

import cl.duoc.examen_final_verona_1.model.*;
import javafx.scene.control.*;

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

        try{

            Comprador comprador = null;

            if (checkboxEstaRegistrado.isSelected()){
                String rut = comboboxRegistrado.getValue();

                if (rut == null) {
                    lblMensaje.setText("Debe seleccionar un comprador");
                    return;
                }

                for (Comprador c: PrendaController.compradores) {

                    if (c.getRut().equals(rut)) {
                        comprador = c;
                        break;
                    }
                }
                if (comprador == null){
                    lblMensaje.setText("Comprador no encontrado");
                    return;
                }

            } else {
                String rut = txtRUT.getText();
                String nombre = txtNombreComprador.getText();
                String apellido = txtApellido.getText();

                boolean socio = checkboxEsSocio.isSelected();

                comprador = new Comprador(rut, nombre, apellido, socio);

                PrendaController.compradores.add(comprador);
            }

            String codigo = txtCodigo.getText();
            String nombrePrenda = txtNombrePrenda.getText();

            double precio = Double.parseDouble(txtPrecio.getText());

            String talla = comboboxTalla.getValue();
            String color = txtColor.getText();
            String marca = txtMarca.getText();

            java.time.LocalDate fecha = dateFecha.getValue();

            String tipo = comboboxPrenda.getValue();

            if (tipo == null) {
                lblMensaje.setText("Debe seleccionar un tipo de prenda");
                return;
            }

            Prenda p;

            if (tipo.equals("Polera")) {
                String manga = comboboxTipoManga.getValue();
                String material = comboboxTipoCorte.getValue();

                p = new Polera(codigo, nombrePrenda, precio, talla, color, marca, fecha, manga, material);

            }else if (tipo.equals("Pantalon")) {
                String corte = comboboxTipoCorte.getValue();
                String tela = comboboxTipoTela.getValue();

                p = new Pantalon(codigo, nombrePrenda, precio, talla, color, marca, fecha, corte, tela);
            }else{
                String cuello = comboboxTipoCuello.getValue();
                String boton = comboboxTipoBoton.getValue();
                p = new Camisa(codigo, nombrePrenda, precio, talla, color, marca, fecha, cuello, boton);

            }

            comprador.agregarPrenda(p);
            PrendaController.prendas.add(p);
            lblMensaje.setText("Prenda agregada con exito");

            limpiar();

        } catch (NumberFormatException ex) {
            lblMensaje.setText("Debe ingresar números en el precio");
        }catch (Exception ex) {
            lblMensaje.setText(ex.getMessage());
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
