package cl.encargoexamendoo.Controller;

import cl.encargoexamendoo.model.Tutor;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.stage.Modality;
import javafx.stage.Stage;

import javax.swing.*;
import java.io.IOException;
import java.util.List;

public class RegistrarMascota {
    @FXML private ComboBox<String> tipoMascotas;
    @FXML private TextField nombreMascota;
    @FXML private TextField edadMascotas;
    @FXML private TextField pesoMascotas;
    @FXML private ComboBox<Tutor> cbSelectTutor;
    @FXML private Label lblMsg;

    @FXML private GridPane gpPerro;
    @FXML private GridPane gpGato;
    @FXML private GridPane gpExotico;

    @FXML private TextField razaPerro;
    @FXML private ComboBox<String> tamanioPerro;

    @FXML private ComboBox<String> pelajeGato;
    @FXML private CheckBox ckTieneChip;

    @FXML private ComboBox<String> tipoExotico;
    @FXML private CheckBox tieneHabitatTermico;

    @FXML private Button btnRegistrar;

    @FXML private Button irRegistrarTutor;
    @FXML private Button irDatosTutor;
    @FXML private Button irDatosMascotas;

    @FXML
    public void initialize() {
        tipoMascotas.getItems().addAll("Perro", "Gato", "Exótico");
        tamanioPerro.getItems().addAll("Pequeño", "Mediano", "Grande");
        pelajeGato.getItems().addAll("Corto", "Largo", "Sin pelo");
        tipoExotico.getItems().addAll("Ave", "Reptil", "Roedor");
        tipoMascotas.valueProperty().addListener((obs, anterior, seleccionado) -> {
            limpiarCamposEspecificos();
            mostrarPanelSegunTipo(seleccionado);
        });
    }


    private void mostrarPanelSegunTipo(String tipo){
        configurarGrid(gpPerro, "Perro".equalsIgnoreCase(tipo));
        configurarGrid(gpGato, "Gato".equalsIgnoreCase(tipo));
        configurarGrid(gpExotico,"Exotico".equalsIgnoreCase(tipo));
    }

    private void configurarGrid(GridPane gridPane, boolean activo){
        gridPane.setVisible(activo);
        gridPane.setManaged(activo);
        gridPane.setDisable(!activo);
    }

    @FXML
    private void onMascotaRegistro(ActionEvent event){
        String tipo = tipoMascotas.getValue();
        String nombre = nombreMascota.getText().trim();
        /*String tutor = cbSelectTutor.getValue().getNombreCompleto();*/
        if (tipo == null || nombre.isBlank()
                || edadMascotas.getText().isBlank()
                || pesoMascotas.getText().isBlank()
                /*|| tutor == null*/){

            lblMsg.setText("Ingresar Datos los Datos de la Mascota.");
            return;
        }

        try {
            int edad = Integer.parseInt(edadMascotas.getText().trim());
            double peso = Double.parseDouble(pesoMascotas.getText().trim());

            if (edad < 0){
                lblMsg.setText("Edad no puede ser negativa.");
                return;
            }

            if (peso <= 0){
                lblMsg.setText("Peso debe ser mayor a 0.");
                return;
            }

            lblMsg.setText("Mascota " + nombre + " " + tipo + " guardar.");

        }catch (NumberFormatException e){
            lblMsg.setText("Edad y Peso deben ser numeros validos.");
        }
    }


    @FXML
    private void onIrRegistrarTutor(ActionEvent event) {
        abrirStage("/cl/encargoexamendoo/Controller/egistrarTutor-view.fxml", "Registrar Tutor", event);
    }

    @FXML
    private void onIrDatosTutor(ActionEvent event){
        abrirStage("/cl/encargoexamendoo/Controller/IrDatosTutor-view.fxml", "Datos de Tutores", event);
    }

    @FXML
    private void onIrDatosMascotas(ActionEvent event){
        abrirStage("/cl/encargoexamendoo/Controller/IrDatosMascotas-view.fxml", "Listado de Mascotas", event);
    }

    private void limpiarCamposEspecificos(){
        razaPerro.clear();
        tamanioPerro.getSelectionModel().clearSelection();

        pelajeGato.getSelectionModel().clearSelection();
        ckTieneChip.setSelected(false);

        tipoExotico.getSelectionModel().clearSelection();
        tieneHabitatTermico.setSelected(false);
    }

    private void abrirStage(String ruta, String titula, ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(ruta));
            Parent root = loader.load();

            Stage ventana = new Stage();
            ventana.setTitle(titula);
            ventana.setScene(new Scene(root));
            Stage ventanaActual = (Stage) ((Node) event.getSource()).getScene().getWindow();
            ventana.initModality(Modality.WINDOW_MODAL);

            ventana.showAndWait();

        }catch (IOException e){
            lblMsg.setText("Error al cargar vista: " + ruta);
            e.printStackTrace();
        }
    }

}
