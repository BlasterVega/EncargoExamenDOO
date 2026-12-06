package cl.encargoexamendoo.Controller;

import cl.encargoexamendoo.dao.MascotasDAO;
import cl.encargoexamendoo.dao.PersistenciaException;
import cl.encargoexamendoo.model.Tutor;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Modality;
import javafx.stage.Stage;


import java.io.IOException;

public class RegistrarTutorController {
    MascotasDAO mascotasDAO = new MascotasDAO();
    @FXML
    private Button btnRegistrarTutor;
    @FXML
    private TextField txtNombreTutor;
    @FXML
    private TextField txtRutTutor;
    @FXML
    private TextField txtTelefonoTutor;

    @FXML
    private Button btnCancelar;
    @FXML
    private Label lblMsgad;

    @FXML
    public void initialize (){

    }

    @FXML
    public void onCancelar (ActionEvent event) {
        abrirVentanaModal("/cl/encargoexamendoo/RegistrarMascota-view.fxml","Patitas Felices",event);
    }

    @FXML
    public void onRegistarTutor (ActionEvent event) {
        if (txtNombreTutor.getText() == null || txtNombreTutor.getText().trim().isEmpty()){
            lblMsgad.setText("Debe ingresar el nombre del tutor.");
            return;
        }
        if (txtRutTutor.getText() == null || txtRutTutor.getText().length() != 9){
            lblMsgad.setText("Debe ingresar el rut del tutor (sin guión).");
            return;
        }
        if (txtTelefonoTutor.getText() == null || txtTelefonoTutor.getText().isEmpty()){
            lblMsgad.setText("Debe ingresar el teléfono del tutor.");
            return;
        }
        try{
            Tutor tutor = new Tutor(txtNombreTutor.getText(),txtRutTutor.getText(),Integer.parseInt(txtTelefonoTutor.getText()));
            mascotasDAO.InsertarTutor(tutor);
            //TODO muestra una alerta antes de pasar al main view
        } catch (NumberFormatException e) {
            lblMsgad.setText(e.getMessage());   //TODO mete la excepción de la validacion en la clase del modelo
            return;
        } catch (PersistenciaException e) {
            lblMsgad.setText(e.getMessage());   //TODO mete la excepción de la validacion en la clase del modelo
            return;
        }
        abrirVentanaModal("/cl/encargoexamendoo/RegistrarMascota-view.fxml","Patitas Felices",event);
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

            nuevaVentana.showAndWait();
            //test commit
        } catch (IOException e) {
            lblMsgad.setText("Error al cargar vista: " + rutaFXML);
            e.printStackTrace();
        }

    }
}
