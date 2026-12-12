package cl.duoc.examen_final_verona_1.Controller;

import cl.duoc.examen_final_verona_1.model.Comprador;
import cl.duoc.examen_final_verona_1.model.Pantalon;
import cl.duoc.examen_final_verona_1.model.Polera;
import cl.duoc.examen_final_verona_1.model.Prenda;
import cl.duoc.examen_final_verona_1.repository.CompradorRepository;
import cl.duoc.examen_final_verona_1.repository.PrendaRepository;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.Optional;

public class PrendaController {

    @FXML
    public TableView<Prenda>tablevRegistro;
    @FXML
    public TableColumn <Prenda, String>tablecCodigo;
    @FXML
    public TableColumn <Prenda, String>tablecTipo;
    @FXML
    public TableColumn <Prenda, String>tablecNombre;
    @FXML
    public TableColumn <Prenda, String>tablecComprador;
    @FXML
    public TableColumn <Prenda, String>tablecEstado;
    @FXML
    public TableColumn <Prenda, String>tablecPrecioFinal;
    @FXML
    public Button buttonAgregarPrenda;
    @FXML
    public Button buttonModificar;
    @FXML
    public Button buttonComprar;
    @FXML
    public TextField textfieldBuscar;
    @FXML
    public Button buttonEliminar;
    @FXML
    public Label lblMensaje;


    public static final ObservableList<Comprador> compradores = FXCollections.observableArrayList();
    public static final ObservableList<Prenda> prendas = FXCollections.observableArrayList();

    private FilteredList<Prenda> prendasFiltradas;

    @FXML
    public void initialize() {
        cargarTabla();
        configurarBusquedaTiempoReal();

        actualizarEstadoBotones(null);
        tablevRegistro.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> actualizarEstadoBotones(newValue));
    }

    private void cargarTabla() {
        tablecCodigo.setCellValueFactory(celda -> new SimpleStringProperty(celda.getValue().getCodigo()));
        tablecNombre.setCellValueFactory(celda -> new SimpleStringProperty(celda.getValue().getNombre()));
        tablecEstado.setCellValueFactory(celda -> new SimpleStringProperty(celda.getValue().getEstado()));

        tablecEstado.setCellFactory(columna -> new TableCell<Prenda, String>(){
            @Override
            protected void updateItem(String estado, boolean empty){
                super.updateItem(estado, empty);

                if(empty || estado == null){
                    setText(null);
                    setStyle("");
                }else {
                    setText(estado);
                    if("Disponible".equals(estado)){
                        setStyle("-fx-text-fill: #1b7a3d; -fx-font-weight: bold;");
                    } else if ("Reservada".equals(estado)) {
                        setStyle("-fx-text-fill: #d97706; -fx-font-weight: bold;");
                    } else if ("Vendida".equals(estado)) {
                        setStyle("-fx-text-fill: #c62828; -fx-font-weight: bold;");
                    }else {
                        setStyle("");
                    }
                }
            }
        });

        tablecTipo.setCellValueFactory(celda -> {
            Prenda p = celda.getValue();
            if (p instanceof Polera) {
                return new SimpleStringProperty("Polera");
            } else if (p instanceof Pantalon) {
                return new SimpleStringProperty("Pantalon");
            } else {
                return new SimpleStringProperty("Camisa");}
        });
        tablecComprador.setCellValueFactory(celda -> {
            Comprador c = celda.getValue().getComprador();
            if (c == null) {
                return new SimpleStringProperty("Sin Comprador");
            } else {
                return new SimpleStringProperty(c.getNombre() + " " + c.getApellido() + " ("+c.getRut() + ")");}
        });
        tablecPrecioFinal.setCellValueFactory(celda ->
                new SimpleStringProperty(String.format("$%.0f",celda.getValue().calcularPrecioFinal())));
        try {
            compradores.setAll(new CompradorRepository().obtenerCompradores());
            prendas.setAll(new PrendaRepository().obtenerPrendas());
        } catch (Exception ex) {
            lblMensaje.setText("Error al cargar los datos: "+ ex.getMessage());
        }
        prendasFiltradas = new FilteredList<>(prendas, p -> true);
        tablevRegistro.setItems(prendasFiltradas);
        actualizarEstadoBotones(tablevRegistro.getSelectionModel().getSelectedItem());
    }

    private void actualizarEstadoBotones(Prenda seleccionada){
        buttonAgregarPrenda.setDisable(false);

        if(seleccionada == null){
            buttonComprar.setText("Reservar");
            buttonComprar.setDisable(true);
            buttonModificar.setDisable(true);
            buttonEliminar.setDisable(true);
            return;
        }
        boolean esVendida = "Vendida".equals(seleccionada.getEstado());
        buttonComprar.setText("Disponible".equals(seleccionada.getEstado()) ? "Reservar" : "Comprar");
        buttonComprar.setDisable(esVendida);
        buttonModificar.setDisable(esVendida);
        buttonEliminar.setDisable(esVendida);
        if (esVendida) {
            lblMensaje.setText("Prenda " + seleccionada.getCodigo() + " vendida");
        }
    }

    private void configurarBusquedaTiempoReal(){
        if(textfieldBuscar != null){
            textfieldBuscar.textProperty().addListener((observable, oldValue, newValue ) -> {
                prendasFiltradas.setPredicate(prenda ->{
                    if(newValue == null || newValue.isBlank()){
                        return true;
                    }
                    String filtro = newValue.toLowerCase().trim();

                    boolean coincideCodigo = prenda.getCodigo() != null && prenda.getCodigo().toLowerCase().contains(filtro);

                    boolean coincideComprador = false;
                    if(prenda.getComprador() != null) {
                        Comprador c = prenda.getComprador();
                        coincideComprador = (c.getRut() != null && c.getRut().toLowerCase().contains(filtro)) || (c.getNombre() != null && c.getNombre().toLowerCase().contains(filtro)) || (c.getApellido() != null && c.getApellido().toLowerCase().contains(filtro));
                    }
                    return coincideCodigo || coincideComprador;
                });
            });
        }
    }


    @FXML
    public void abrirFormularioAgregar(){
        abrirModalFormulario(null);
    }

    @FXML
    public void modificarPrenda() {

        Prenda p = tablevRegistro.getSelectionModel().getSelectedItem();
        if (p == null) {
            mostrarMensaje("Atención", "Debe seleccionar una prenda para modificar",Alert.AlertType.WARNING);
            return;
        }

        if ("Vendida".equals(p.getEstado())) {
            mostrarMensaje("Acción no permitida", "No se puede modificar una prenda que ya está vendida", Alert.AlertType.ERROR);
            return;
        }
        abrirModalFormulario(p);
    }

    private void abrirModalFormulario(Prenda prendaEditar){
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/cl/duoc/examen_final_verona_1/formulario-prenda-view.fxml"));
            Parent root = loader.load();

            CompradorController controller = loader.getController();
            if(prendaEditar != null){
                controller.cargarPrendaParaEditar(prendaEditar);
            }
            Stage stage = new Stage();
            stage.setTitle(prendaEditar == null ? "Registrar nueva prenda - Vérona" : "Editar prenda - Vérona");
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.setResizable(false);
            stage.setScene(new Scene(root));
            stage.showAndWait();
            cargarTabla();
            configurarBusquedaTiempoReal();

        } catch (IOException ex) {
            lblMensaje.setText("Error al abrir el formulario: " + ex.getMessage());
        }
    }

    public void comprarPrenda() {
        try{
            Prenda p = tablevRegistro.getSelectionModel().getSelectedItem();
            if (p == null) {
                lblMensaje.setText("Por favor seleccione un registro");
                return;
            }
            if("Vendida".equals(p.getEstado())){
                lblMensaje.setText("Esta prenda ya se encuentra Vendida");
                return;
            }
            try {
                String estadoAnterior = p.getEstado();
                p.avanzarEstado();
                boolean resp = new PrendaRepository().modificarPrenda(p);
                if(resp){
                    tablevRegistro.refresh();
                    actualizarEstadoBotones(p);
                    mostrarMensaje("Estado actualizado","la prenda " + p.getCodigo() + " ahora está: " + p.getEstado(), Alert.AlertType.INFORMATION);
                }else{
                    mostrarMensaje("Error de Base de Datos", "no se puede actualizar estado en la BD (sigue en " + estadoAnterior + ")", Alert.AlertType.ERROR);
                    cargarTabla();
                    configurarBusquedaTiempoReal();
                }
            } catch (Exception ex) {
                lblMensaje.setText("Error al actualizar los estados en la BD: " + ex.getMessage());
            }
        }catch (Exception ex){
            lblMensaje.setText(ex.getMessage());
        }
    }

    public void eliminarPrenda() {
        try{
            Prenda p = tablevRegistro.getSelectionModel().getSelectedItem();
            if (p == null) {
                lblMensaje.setText("Por favor seleccione el registro que desea eliminar");
                return;
            }
            if ("Vendida".equals(p.getEstado())) {
                lblMensaje.setText("No se pueden eliminar prendas en estado Vendida");
                return;
            }
            Alert confirmacion =new Alert(Alert.AlertType.CONFIRMATION);
            confirmacion.setTitle("Confirmar eliminación");
            confirmacion.setHeaderText("¿Eliminar prenda " + p.getCodigo() + "?");
            confirmacion.setContentText("Esta acción eliminará la prenda " + p.getCodigo());

            Optional<ButtonType> resultado = confirmacion.showAndWait();
            if(resultado.isPresent() && resultado.get()==ButtonType.OK){
                try {
                    boolean resp = new PrendaRepository().eliminarPrenda(p.getCodigo());
                    if(resp){
                        prendas.remove(p);
                        tablevRegistro.refresh();
                        actualizarEstadoBotones(tablevRegistro.getSelectionModel().getSelectedItem());
                        mostrarMensaje("Eliminación exitosa", "La prenda " + p.getCodigo() + " fue eliminada correctamente", Alert.AlertType.INFORMATION);
                    }else {
                        lblMensaje.setText("No se puede eliminar la prenda de la base de datos");
                    }
                } catch (Exception ex) {
                    lblMensaje.setText("Error al eliminar en BD: " + ex.getMessage());
                }
            }
        }catch (Exception ex){
            lblMensaje.setText(ex.getMessage());
        }
    }


    public void BuscarPrenda() {
        try{
            String codigo = textfieldBuscar.getText();
            codigo = codigo.trim();

            boolean encontrada = false;

            for (Prenda p : prendas) {
                if ((p.getCodigo() != null && p.getCodigo().equalsIgnoreCase(codigo)) || (p.getComprador() != null &&
                        p.getComprador().getRut() != null && p.getComprador().getRut().equalsIgnoreCase(codigo))) {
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



    public void mostrarMensaje(String titulo, String mensaje, Alert.AlertType tipo) {
        lblMensaje.setText(mensaje);
        Alert alerta = new Alert(tipo);
        alerta.setTitle(titulo);
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.show();
    }
}


