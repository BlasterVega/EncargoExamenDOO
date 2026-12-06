package cl.encargoexamendoo.Controller;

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
    @FXML
    private Button btnRegistrarTutor;
    @FXML
    private TextField txtNombreTutor;
    @FXML
    private TextField txtRutTutor;
    @FXML
    private TextField txtTelefonoTutor;

    @FXML
    private Button btnCancelarTutor;
    @FXML
    private Label lblMsgad;

    @FXML
    public void initialize (){

    }

    @FXML
    public void onCancelar (ActionEvent event) {
        abrirVentamaModal("/cl/encargoexamendoo/Main-viw.fxml","Main-view",event);
    }

    @FXML
    public void onRegistarTutor (ActionEvent event) {
        abrirVentamaModal("/cl/encargoexamendoo/Main-viw.fxml","Main-view",event);
    }

    private void abrirVentamaModal(String rutaFXML, String titulo, ActionEvent event) {

        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(rutaFXML));
            Parent root = loader.load();

            Stage nuevaVentana = new Stage();
            nuevaVentana.setTitle(titulo);
            nuevaVentana.setScene(new Scene(root));
            Stage ventanaActual = (Stage) ((Node) event.getSource()).getScene().getWindow();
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
