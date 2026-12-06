package cl.duoc.examen_final_verona_1.Controller;

import cl.duoc.examen_final_verona_1.model.Comprador;
import cl.duoc.examen_final_verona_1.model.Pantalon;
import cl.duoc.examen_final_verona_1.model.Polera;
import cl.duoc.examen_final_verona_1.model.Prenda;
import javafx.beans.property.SimpleListProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

public class PrendaController {


    public TableView<Prenda>tablevRegistro;
    public TableColumn <Prenda, String>tablecCodigo;
    public TableColumn <Prenda, String>tablecTipo;
    public TableColumn <Prenda, String>tablecNombre;
    public TableColumn <Prenda, String>tablecComprador;
    public TableColumn <Prenda, String>tablecEstado;
    public TableColumn <Prenda, String>tablecPrecioFinal;
    public Button buttonAgregarPrenda;
    public Button buttonModificar;
    public Button buttonComprar;
    public TextField textfieldBuscar;
    public Button buttonEliminar;
    public Label lblMensaje;


    public static final ObservableList<Prenda> prendas = FXCollections.observableArrayList();

    public static final ObservableList<Comprador> compradores = FXCollections.observableArrayList();



    private void initialize() {
        cargarTabla();
    }

    private void cargarTabla() {
        tablecCodigo.setCellValueFactory(celda -> new SimpleStringProperty(celda.getValue().getCodigo()));
        tablecNombre.setCellValueFactory(celda -> new SimpleStringProperty(celda.getValue().getNombre()));
        tablecEstado.setCellValueFactory(celda -> new SimpleStringProperty(celda.getValue().getEstado()));

        tablecTipo.setCellValueFactory(celda -> {
            Prenda p = celda.getValue();
            if (p instanceof Polera) {
                return new SimpleStringProperty("Polera");
            } else if (p instanceof Pantalon) {
                return new SimpleStringProperty("Pantalon");
            } else {
                return new SimpleStringProperty("Camisa");
            }
        });

        tablecComprador.setCellValueFactory(celda -> {
            Comprador c = celda.getValue().getComprador();
            if (c == null) {
                return new SimpleStringProperty("Sin Comprador");
            } else {
                return new SimpleStringProperty(c.getNombre());
            }
        });

        tablecPrecioFinal.setCellValueFactory(celda ->
                new SimpleStringProperty(String.valueOf(celda.getValue().calcularPrecioFinal())));
        tablevRegistro.setItems(prendas);
    }

    public void eliminarPrenda() {
        try{
            Prenda p = tablevRegistro.getSelectionModel().getSelectedItem();
            if (p == null) {
                lblMensaje.setText("Por favor seleccione el registro");
                return;
            }
            if (!"Disponible".equals(p.getEstado())) {
                lblMensaje.setText("Solo se pueden eliminar prendas disponibles");
                return;
            }
            prendas.remove(p);
            cargarTabla();

            lblMensaje.setText("Prenda Eliminada");

        }catch (Exception ex){
            lblMensaje.setText(ex.getMessage());
        }
    }


    public void BuscarPrenda() {
        try{
            String codigo = textfieldBuscar.getText();

            boolean encontrada = false;

            for (Prenda p : prendas) {
                if (p.getCodigo().equalsIgnoreCase(codigo) || (p.getComprador().getRut().equalsIgnoreCase(codigo)) ) {
                    tablevRegistro.getSelectionModel().select(p);

                    encontrada = true;
                    break;
                }
            }

            if (!encontrada) {
                lblMensaje.setText("No se encontró la prenda");
            }else{
                lblMensaje.setText("Prenda encontrada");
            }

        }catch (Exception ex){
            lblMensaje.setText(ex.getMessage());
        }
    }

    public void comprarPrenda() {

        try{
            Prenda p = tablevRegistro.getSelectionModel().getSelectedItem();

            if (p == null) {
                lblMensaje.setText("Por favor seleccione el registro");
                return;
            }
            p.avanzarEstado();

            cargarTabla();

            lblMensaje.setText("Prenda comprada");
        }catch (Exception ex){
            lblMensaje.setText(ex.getMessage());
        }
    }

    public void modificarPrenda() {
        try{
            Prenda p = tablevRegistro.getSelectionModel().getSelectedItem();

            if (p == null) {
                lblMensaje.setText("Debe seleccionar una prenda");
                return;
            }

            if ("Vendida".equals(p.getEstado())) {
                lblMensaje.setText("No se puede modificar prenda vendida");
                return;
            }
            lblMensaje.setText("Seleccione modificar desde el formulario");
        }catch (Exception ex){
            lblMensaje.setText(ex.getMessage());

        }
    }

    public void mostrarMensaje(String mensaje) {
        Alert alerta = new Alert(Alert.AlertType.INFORMATION);
        alerta.setTitle("Mensaje");
        alerta.setContentText(mensaje);

        alerta.show();
    }



}


