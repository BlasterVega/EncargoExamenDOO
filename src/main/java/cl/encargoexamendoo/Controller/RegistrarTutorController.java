package cl.encargoexamendoo.Controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import java.awt.*;

public class RegistrarTutorController {

    @FXML
    private TextField txtNombreTutor;
    @FXML
    private TextField txtRutTutor;
    @FXML
    private TextField txtTelefonoTutor;
    @FXML
    private Button btnRegistrarTutor;
    @FXML
    private Button btnCancelarTutor;

    @FXML
    public void initialize (){

    }

    @FXML
    public void oncancelarTutor (ActionEvent event) {

        abrirVentamaModal("/cl/encargoexamendoo/Main-viw.fxml","Main-view",event);

    }

    private void abrirVentamaModal(String rutaFXML, String titulo, ActionEvent event) {

    }

    @FXML
    public void onRegistrarTutor (ActionEvent event) {

    }

}
