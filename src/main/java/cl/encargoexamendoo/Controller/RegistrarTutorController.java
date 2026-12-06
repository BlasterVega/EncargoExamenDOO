package cl.encargoexamendoo.Controller;

import cl.encargoexamendoo.dao.MascotasDAO;
import cl.encargoexamendoo.dao.PersistenciaException;
import cl.encargoexamendoo.model.Tutor;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Modality;
import javafx.stage.Stage;


import javax.swing.*;
import java.io.IOException;
import java.util.Optional;

public class RegistrarTutorController {

    MascotasDAO mascotasDAO = new MascotasDAO();

    @FXML private Button btnRegistrarTutor;
    @FXML private Button btnActualizarTutor;
    @FXML private Button btnEliminarTutor;
    @FXML private Button btnCancelar;

    @FXML private TextField txtNombreTutor;
    @FXML private TextField txtRutTutor;
    @FXML private TextField txtTelefonoTutor;
    @FXML private Label lblMsg;

    @FXML private TableView<Tutor> tvTutor;
    @FXML private TableColumn<Tutor, String> clNombreTutor;
    @FXML private TableColumn<Tutor, String> clRutTutor;
    @FXML private TableColumn<Tutor, Integer> clTelefonoTutor;
    @FXML private TableColumn<Tutor, Integer> clCantMascotaTutor;

    private final ObservableList<Tutor> listaTutores = FXCollections.observableArrayList();
    private Tutor tutorSeleccionado = null;
    @FXML
    public void initialize (){
        configurarColumnas();
        tvTutor.setItems(listaTutores);
        cargarTutoresDesdeBD();

        tvTutor.getSelectionModel().selectedItemProperty().addListener((obs, anterior, seleccionado) -> {
            if (seleccionado != null) {
                tutorSeleccionado = seleccionado;
                txtNombreTutor.setText(seleccionado.getNombreCompleto());
                txtRutTutor.setText(seleccionado.getRut());
                txtRutTutor.setDisable(true);
                txtTelefonoTutor.setText(String.valueOf(seleccionado.getTelefono()));
            }
        });
    }
    private void configurarColumnas() {
        clNombreTutor.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        clRutTutor.setCellValueFactory(new PropertyValueFactory<>("rut"));
        clTelefonoTutor.setCellValueFactory(new PropertyValueFactory<>("telefono"));

        clCantMascotaTutor.setCellValueFactory(cell -> {
            Tutor tutor = cell.getValue();
            int cantidad = 0;
            if (tutor.getCantMascota() != 0) {
                cantidad = tutor.getCantMascota();
            }
            return new SimpleIntegerProperty(cantidad).asObject();
        });
    }

    private void cargarTutoresDesdeBD() {
        try {
            listaTutores.setAll(mascotasDAO.ListarTutores());
        } catch (PersistenciaException e) {
            lblMsg.setText("Error al cargar la lista de tutores desde la base de datos.");
        }
    }

    @FXML
    public void onCancelar (ActionEvent event) {
        abrirVentanaModal("/cl/encargoexamendoo/RegistrarMascota-view.fxml","Patitas Felices",event);
    }

    @FXML
    public void onRegistarTutor (ActionEvent event) {
        if (txtNombreTutor.getText() == null || txtNombreTutor.getText().trim().isEmpty()){
            lblMsg.setText("Debe ingresar el nombre del tutor.");
            return;
        }
        if (txtRutTutor.getText() == null || txtRutTutor.getText().length() != 9){
            lblMsg.setText("Debe ingresar un rut válido para el tutor (sin guión).");
            return;
        }
        if (txtTelefonoTutor.getText() == null || txtTelefonoTutor.getText().isEmpty()){
            lblMsg.setText("Debe ingresar el teléfono del tutor.");
            return;
        }
        try{
            Tutor tutor = new Tutor(txtNombreTutor.getText(),txtRutTutor.getText(),Integer.parseInt(txtTelefonoTutor.getText()));
            mascotasDAO.InsertarTutor(tutor);
            //TODO muestra una alerta de registro exitoso antes de pasar al main view
            Alert alerta = new Alert(Alert.AlertType.INFORMATION);
            alerta.setTitle("Registro Exitoso");
            alerta.setHeaderText(null);
            alerta.setContentText("El tutor " + tutor.getNombreCompleto() + " fue registrado correctamente.");
            alerta.showAndWait();

            cerrarVentanaActual(event);

        } catch (NumberFormatException e) {
            lblMsg.setText("Debe ingresar un valor numérico para el teléfono");
            return;
        } catch (PersistenciaException e) {
            lblMsg.setText("Ha fallado la conexión con la base de datos");
            return;
        } catch (IllegalArgumentException iae){
            lblMsg.setText(iae.getMessage());
            return;
        }
        abrirVentanaModal("/cl/encargoexamendoo/RegistrarMascota-view.fxml","Patitas Felices",event);
    }

    @FXML
    public void onActualizarTutor (ActionEvent event){
        if (tutorSeleccionado == null) {
            lblMsg.setText("Seleccione un tutor de la tabla para actualizar.");
            return;
        }
        if (txtNombreTutor.getText().trim().isEmpty() || txtTelefonoTutor.getText().trim().isEmpty()) {
            lblMsg.setText("Nombre y teléfono no pueden quedar vacíos.");
            return;
        }

        try {
            tutorSeleccionado.setNombreCompleto(txtNombreTutor.getText().trim());
            tutorSeleccionado.setTelefono(Integer.parseInt(txtTelefonoTutor.getText().trim()));
            mascotasDAO.ActualizarTutor(tutorSeleccionado);
            tvTutor.refresh();
            limpiarCampos();
            lblMsg.setText("Tutor actualizado correctamente.");
        } catch (NumberFormatException e) {
            lblMsg.setText("El teléfono debe ser numérico.");
        } catch (PersistenciaException e) {
            lblMsg.setText("Error al actualizar en la base de datos.");
        }
    }
    public void onEliminarTutor (ActionEvent event){
        if (tutorSeleccionado == null) {
            lblMsg.setText("Seleccione un tutor de la tabla para eliminar.");
            return;
        }

        Alert confirmacion = new Alert(Alert.AlertType.CONFIRMATION);
        confirmacion.setTitle("Confirmar Eliminación");
        confirmacion.setHeaderText(null);
        confirmacion.setContentText("¿Seguro que desea eliminar al tutor " + tutorSeleccionado.getNombreCompleto() + "?");

        Optional<ButtonType> resultado = confirmacion.showAndWait();
        if (resultado.isPresent() && resultado.get() == ButtonType.OK) {
            try {
                mascotasDAO.EliminarTutor(tutorSeleccionado.getRut());
                listaTutores.remove(tutorSeleccionado);
                limpiarCampos();
                lblMsg.setText("Tutor eliminado correctamente.");
            } catch (PersistenciaException e) {
                lblMsg.setText("No se pudo eliminar (verifique que no tenga mascotas asociadas).");
            }
        }
    }

    private void limpiarCampos() {
        tutorSeleccionado = null;
        txtNombreTutor.clear();
        txtRutTutor.clear();
        txtRutTutor.setDisable(false);
        txtTelefonoTutor.clear();
        tvTutor.getSelectionModel().clearSelection();
    }

    private void cerrarVentanaActual(ActionEvent event) {
        Stage ventanaActual = (Stage) ((Node) event.getSource()).getScene().getWindow();
        ventanaActual.close();
    }

    private void abrirVentanaModal(String rutaFXML, String titulo, ActionEvent event) {

        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(rutaFXML));
            Parent root = loader.load();

            Stage nuevaVentana = new Stage();
            nuevaVentana.setTitle(titulo);
            nuevaVentana.setScene(new Scene(root));
            Stage ventanaActual = (Stage) ((Node) event.getSource()).getScene().getWindow();
            ventanaActual.hide();
            nuevaVentana.initOwner(ventanaActual);
            nuevaVentana.initModality(Modality.WINDOW_MODAL);

            nuevaVentana.show();

        } catch (IOException e) {
            lblMsg.setText("Error al cargar vista: " + rutaFXML);
            e.printStackTrace();
        }

    }
}
