package cl.encargoexamendoo.Controller;

import cl.encargoexamendoo.dao.MascotasDAO;
import cl.encargoexamendoo.dao.PersistenciaException;
import cl.encargoexamendoo.model.*;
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

public class RegistrarMascotaController {
    private int serie = 1000; //TODO cambiar por valor maximo presente en las fichas
    MascotasDAO mascotasDAO = new MascotasDAO();

    @FXML private ComboBox<String> tipoMascotas;
    @FXML private TextField nombreMascota;
    @FXML private TextField edadMascotas;
    @FXML private TextField pesoMascotas;
    @FXML private ComboBox<Tutor> cbSelectTutor;
    @FXML private ComboBox<String> cbSelectEstado;
    @FXML private Label lblMsg;

    @FXML private GridPane gpPerro;
    @FXML private GridPane gpGato;
    @FXML private GridPane gpExotico;

    @FXML private TextField razaPerro;
    @FXML private ComboBox<String> tamanioPerro;

    @FXML private ComboBox<String> pelajeGato;
    @FXML private CheckBox ckTieneChip;

    @FXML private ComboBox<String> tipoExotico; //TODO no es visible
    @FXML private CheckBox tieneHabitatTermico; //TODO no es visible

    @FXML private Button btnRegistrar;

    @FXML private Button irRegistrarTutor;
    @FXML private Button irDatosMascotas;


    @FXML
    public void initialize() {
        tipoMascotas.getItems().addAll("Perro", "Gato", "Exótico");
        tamanioPerro.getItems().addAll("Pequeño", "Mediano", "Grande");
        pelajeGato.getItems().addAll("Corto", "Largo", "Sin pelo");
        tipoExotico.getItems().addAll("Ave", "Reptil", "Roedor");
        cbSelectEstado.getItems().addAll("Ingresado","En tratamiento","De alta","Entregado");

        try {
            cbSelectTutor.getItems().addAll(mascotasDAO.ListarTutores());
        }catch (Exception e){
            lblMsg.setText("Error al cargar Tutores." + e.getMessage());
        }

        tipoMascotas.valueProperty().addListener((obs, anterior, seleccionado) -> {
            limpiarCamposEspecificos();
            mostrarPanelSegunTipo(seleccionado);
        });
    }


    private void mostrarPanelSegunTipo(String tipo){
        configurarGrid(gpPerro, "Perro".equalsIgnoreCase(tipo));
        configurarGrid(gpGato, "Gato".equalsIgnoreCase(tipo));
        configurarGrid(gpExotico,"Exótico".equalsIgnoreCase(tipo));
    }

    private void configurarGrid(GridPane gridPane, boolean activo){
        gridPane.setVisible(activo);
        gridPane.setManaged(activo);
        gridPane.setDisable(!activo);
    }

    @FXML
    private void onMascotaRegistro(ActionEvent event){
        Tutor tutorSeleccionado = cbSelectTutor.getValue();
        String tipo = tipoMascotas.getValue();
        String nombre = nombreMascota.getText().trim();
        if (tipo == null || nombre.isBlank()
                || edadMascotas.getText().isBlank()
                || pesoMascotas.getText().isBlank()
                || tutorSeleccionado == null){
            lblMsg.setText("Ingresar los datos de la mascota.");
            return;
        }

        try {
            int edad = Integer.parseInt(edadMascotas.getText().trim());
            double peso = Double.parseDouble(pesoMascotas.getText().trim());

            if (edad < 0){
                lblMsg.setText("La edad no puede ser negativa.");
                return;
            }

            if (peso <= 0){
                lblMsg.setText("El peso debe ser mayor a 0.");
                return;
            }

            String nuevaFicha;
            Mascota nuevaMascota;
            switch (tipo){
                case "Perro":
                    if (razaPerro.getText() == null || razaPerro.getText().trim().isBlank()){
                        lblMsg.setText("Escriba la raza del perro.");
                        break;
                    }

                    if (tamanioPerro.getValue() == null) {
                        lblMsg.setText("Debe seleccionar el tamaño del perro.");
                        break;
                    }
                    if (cbSelectTutor.getValue() == null){
                        lblMsg.setText("Debe seleccionar un tutor para la mascota.");
                        break;
                    }
                    nuevaFicha = "VET" + serie;
                    nuevaMascota = new Perro(nuevaFicha,1,nombreMascota.getText(),
                            edad,peso,cbSelectEstado.getValue(),
                            razaPerro.getText(),tamanioPerro.getValue());
                    try {
                        AsociarMascotaConTutor(nuevaMascota,tutorSeleccionado);
                        mascotasDAO.AgregarMascotas(nuevaMascota);
                        serie++;
                    } catch (PersistenciaException e) {
                        lblMsg.setText(e.getMessage());
                    }
                    break;
                case "Gato":
                    if (pelajeGato.getValue() == null){
                        lblMsg.setText("Debe seleccionar el pelaje del gato.");
                        break;
                    }
                    if (cbSelectTutor.getValue() == null){
                        lblMsg.setText("Debe seleccionar un tutor para la mascota.");
                        break;
                    }
                    nuevaFicha = "VET" + serie;
                    nuevaMascota = new Gato(nuevaFicha,2,nombreMascota.getText(),
                            edad,peso,cbSelectEstado.getValue(),
                            pelajeGato.getValue(),ckTieneChip.isPressed());
                    try {
                        AsociarMascotaConTutor(nuevaMascota, tutorSeleccionado);
                        mascotasDAO.AgregarMascotas(nuevaMascota);
                        serie++;
                    } catch (PersistenciaException e) {
                        lblMsg.setText(e.getMessage());
                    }
                    break;
                case "Exótico":
                    if (tipoExotico.getValue() == null) {
                        lblMsg.setText("Seleccione la especie de animal exótico");
                        break;
                    }
                    if (cbSelectTutor.getValue() == null){
                        lblMsg.setText("Debe seleccionar un tutor para la mascota.");
                        break;
                    }
                    nuevaFicha = "VET" + serie;
                    nuevaMascota = new Exotico(nuevaFicha,3,nombreMascota.getText(),
                            edad,peso,cbSelectEstado.getValue(),tipoExotico.getValue());
                    try {
                        AsociarMascotaConTutor(nuevaMascota,tutorSeleccionado);
                        mascotasDAO.AgregarMascotas(nuevaMascota);
                        serie++;
                    } catch (PersistenciaException e) {
                        lblMsg.setText(e.getMessage());
                        break;
                    }
            }
        }catch (NumberFormatException e){
            lblMsg.setText("Edad y peso deben ser numeros validos.");
        }
    }
    public void AsociarMascotaConTutor(Mascota mascota,Tutor tutor){
        try {
            tutor.getMascotas().add(mascota);
        } catch (ArrayIndexOutOfBoundsException e){
            lblMsg.setText("Excede la capacidad máxima de mascotas del tutor");
        }
    }


    @FXML
    private void onIrRegistrarTutor(ActionEvent event) {
        abrirStage("/cl/encargoexamendoo/RegistrarTutor-view.fxml", "Registrar Tutor", event);
    }

    @FXML
    private void onIrDatosMascotas(ActionEvent event){
        abrirStage("/cl/encargoexamendoo/DatosMascota-view.fxml", "Listado de Mascotas", event);
    }

    private void limpiarCamposEspecificos(){
        razaPerro.clear();
        tamanioPerro.getSelectionModel().clearSelection();

        pelajeGato.getSelectionModel().clearSelection();
        ckTieneChip.setSelected(false);

        tipoExotico.getSelectionModel().clearSelection();
        tieneHabitatTermico.setSelected(false);
    }

    private void abrirStage(String ruta, String titulo, ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(ruta));
            Parent root = loader.load();

            Stage ventana = new Stage();
            ventana.setTitle(titulo);
            ventana.setScene(new Scene(root));
            Stage ventanaActual = (Stage) ((Node) event.getSource()).getScene().getWindow();
            ventanaActual.close();
            ventana.initModality(Modality.WINDOW_MODAL);
            ventana.setResizable(false);

            ventana.show();

        }catch (IOException e){
            lblMsg.setText("Error al cargar vista: " + ruta);
            e.printStackTrace();
        }
    }

}
