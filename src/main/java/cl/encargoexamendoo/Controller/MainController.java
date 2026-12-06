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

import java.io.IOException;

public class MainController {

    // Campos generales
    @FXML private ComboBox<String> tiposMascotas;
    @FXML private TextField nombreMascota;
    @FXML private TextField edadMascotas;
    @FXML private TextField pesoMascotas;
    @FXML private ComboBox<Tutor> cbSelectTutor; //testing
    @FXML private Label lbMsg;

    // Campos de Tipo
    @FXML private GridPane gpPerro;
    @FXML private GridPane gpGato;
    @FXML private GridPane gpExotico;

    // Campos Perro
    @FXML private TextField razaPerro;
    @FXML private ComboBox<String> tamanioPerro;

    // Campos Gato
    @FXML private ComboBox<String> pelajeGato;
    @FXML private CheckBox ckTieneChip;

    // Campos Exótico
    @FXML private ComboBox<String> tipoExotico;
    @FXML private CheckBox tieneHabitatTermico;

    // Botones de navegación
    @FXML
    private Button irRegistrarTutor;
    @FXML private Button irDatosTutor;
    @FXML private Button irDatosMascotas;

    @FXML
    public void initialize() {
        tiposMascotas.getItems().addAll("Perro", "Gato", "Exótico");
        tamanioPerro.getItems().addAll("Pequeño", "Mediano", "Grande");
        pelajeGato.getItems().addAll("Corto", "Largo", "Sin pelo");
        tipoExotico.getItems().addAll("Ave", "Reptil", "Roedor");
        tiposMascotas.valueProperty().addListener((obs, anterior, seleccionado) -> {
            limpiarCamposEspecificos();
            mostrarPanelSegunTipo(seleccionado);
        });
    }

    private void mostrarPanelSegunTipo(String tipo) {
        configurarGrid(gpPerro, "Perro".equals(tipo));
        configurarGrid(gpGato, "Gato".equals(tipo));
        configurarGrid(gpExotico, "Exótico".equals(tipo));
    }

    private void configurarGrid(GridPane grid, boolean activo) {
        grid.setVisible(activo);
        grid.setManaged(activo);
        grid.setDisable(!activo);
    }

    @FXML
    private void onRegistrarMascota(ActionEvent event) {
        String tipo = tiposMascotas.getValue();
        String nombre = nombreMascota.getText().trim();

        if (tipo == null || nombre.isEmpty() || edadMascotas.getText().isBlank() || pesoMascotas.getText().isBlank()) {
            lbMsg.setText("Completa los datos obligatorios de la mascota.");
            return;
        }

        try {
            int edad = Integer.parseInt(edadMascotas.getText().trim());
            double peso = Double.parseDouble(pesoMascotas.getText().trim());

            if (edad < 0 || peso <= 0) {
                lbMsg.setText("Edad no puede ser negativa y peso debe ser mayor a 0.");
                return;
            }


            lbMsg.setText("Mascota '" + nombre + "' (" + tipo + ") lista para guardar.");

        } catch (NumberFormatException e) {
            lbMsg.setText("Edad y Peso deben ser números válidos.");
        }
    }

    @FXML
    private void onIrRegistrarTutor(ActionEvent event) {

        abrirVentanaModal("/cl/encargoexamendoo/RegistrarTutor-view.fxml", "Registrar Tutor", event);
    }

    @FXML
    private void onIrDatosTutor(ActionEvent event) {
        abrirVentanaModal("/cl/encargoexamendoo/DatosTutor-view.fxml", "Datos de Tutores", event);
    }

    @FXML
    private void onIrDatosMascotas(ActionEvent event) {
        abrirVentanaModal("/cl/encargoexamendoo/DatosMascotas-view.fxml", "Listado de Mascotas", event);
    }


    private void limpiarCamposEspecificos() {
        // Limpiar datos de Perro
        razaPerro.clear();
        tamanioPerro.getSelectionModel().clearSelection();

        // Limpiar datos de Gato
        pelajeGato.getSelectionModel().clearSelection();
        ckTieneChip.setSelected(false);

        // Limpiar datos de Exótico
        tipoExotico.getSelectionModel().clearSelection();
        tieneHabitatTermico.setSelected(false);
    }

    private void abrirVentanaModal(String rutaFxml, String titulo, ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(rutaFxml));
            Parent root = loader.load();

            Stage nuevaVentana = new Stage();
            nuevaVentana.setTitle(titulo);
            nuevaVentana.setScene(new Scene(root));
            Stage ventanaActual = (Stage) ((Node) event.getSource()).getScene().getWindow();
            nuevaVentana.initOwner(ventanaActual);
            nuevaVentana.initModality(Modality.WINDOW_MODAL);

            nuevaVentana.showAndWait();

        } catch (IOException e) {
            lbMsg.setText("Error al cargar vista: " + rutaFxml);
            e.printStackTrace();
        }
    }
}
