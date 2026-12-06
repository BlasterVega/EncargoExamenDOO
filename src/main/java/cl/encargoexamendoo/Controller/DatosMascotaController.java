package cl.encargoexamendoo.Controller;


import cl.encargoexamendoo.dao.MascotasDAO;
import cl.encargoexamendoo.dao.PersistenciaException;
import cl.encargoexamendoo.model.Exotico;
import cl.encargoexamendoo.model.Gato;
import cl.encargoexamendoo.model.Mascota;
import cl.encargoexamendoo.model.Perro;
import javafx.beans.property.SimpleStringProperty;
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

import java.io.IOException;
import java.sql.SQLException;
import java.util.Optional;


public class DatosMascotaController {
    @FXML
    private TableView<Mascota> tvDatosMascotas;
    @FXML private TableColumn<Mascota, String> clCodigo;
    @FXML private TableColumn<Mascota, String> clNombre;
    @FXML private TableColumn<Mascota, Integer> clEdad;
    @FXML private TableColumn<Mascota, Double> clPeso;

    @FXML private TableColumn<Mascota, String> clRaza;
    @FXML private TableColumn<Mascota, String> clTamanio;
    @FXML private TableColumn<Mascota, String> clTipoPelo;
    @FXML private TableColumn<Mascota, String> clChip;
    @FXML private TableColumn<Mascota, String> clTipoExotico;
    @FXML private TableColumn<Mascota, String> clHabitatTermico;

    @FXML private Label lblMsg;

    @FXML
    private Button btnEliminarMascota;
    @FXML
    private Button btnActualizarMascota;
    @FXML
    private Button btnVolverVista;

    private static final ObservableList<Mascota> datosMascotas = FXCollections.observableArrayList();
    MascotasDAO mascotasDAO = new MascotasDAO();

    @FXML
    public void initialize(){
        configurarColumnas();
        cargarMascotasBD();
        tvDatosMascotas.setItems(datosMascotas);
    }

    private void configurarColumnas() {
        clCodigo.setCellValueFactory(new PropertyValueFactory<>("codigoFicha"));
        clNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        clEdad.setCellValueFactory(new PropertyValueFactory<>("edad"));
        clPeso.setCellValueFactory(new PropertyValueFactory<>("peso"));

        clRaza.setCellValueFactory(cell -> {
            Mascota mascota = cell.getValue();
            if (mascota instanceof Perro perro){
                return new SimpleStringProperty(perro.getRaza());
            }
            return new SimpleStringProperty( "/");
        });

        clTamanio.setCellValueFactory(cell -> {
            Mascota mascota = cell.getValue();
            if (mascota instanceof Perro perro){
                return new SimpleStringProperty(perro.getTamanio());
            }
            return new SimpleStringProperty( "/");
        });


        clTipoPelo.setCellValueFactory(cell -> {
            Mascota mascota = cell.getValue();
            if (mascota instanceof Gato gato){
                return new SimpleStringProperty(gato.getTipoPelaje());
            }
            return new SimpleStringProperty( "/");
        });
        clChip.setCellValueFactory(cell -> {
            Mascota mascota = cell.getValue();
            if (mascota instanceof Gato gato){
                if (gato.isTieneChip()){
                    return new SimpleStringProperty("Si");
                }else {
                    return new SimpleStringProperty("No");
                }
            }
            return new SimpleStringProperty( "/");
        });


        clTipoExotico.setCellValueFactory(cell -> {
           Mascota mascota = cell.getValue();
           if (mascota instanceof Exotico exotico){
               return new SimpleStringProperty(exotico.getEspecie());
           }
           return new SimpleStringProperty("/");
        });

        clHabitatTermico.setCellValueFactory(cell -> {
            Mascota mascota = cell.getValue();
            if (mascota instanceof Exotico exotico){
                if (exotico.isHabitatTermico()){
                    return new SimpleStringProperty("Si");
                }else {
                    return new SimpleStringProperty("No");
                }
            }
            return new SimpleStringProperty("—");
        });
    }

    @FXML
    private void onActualizarMascotas(ActionEvent event){
        Mascota seleccionada = tvDatosMascotas.getSelectionModel().getSelectedItem();
        if (seleccionada == null) {
            lblMsg.setText("Selecciona una mascota de la tabla para actualizar.");
            return;
        }
        lblMsg.setText("Editando ficha: " + seleccionada.getCodigoFicha());

        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/cl/encargoexamendoo/RegistrarMascota-view.fxml"));
            Parent root = loader.load();

            RegistrarMascotaController controller = loader.getController();
            controller.cargarMascotaParaEditar(seleccionada);

            Stage nuevaVentana = new Stage();
            nuevaVentana.setTitle("Editar Mascota - " + seleccionada.getCodigoFicha());
            nuevaVentana.setScene(new Scene(root));
            nuevaVentana.setResizable(false);
            nuevaVentana.show();

            Stage ventanaActual = (Stage) ((Node) event.getSource()).getScene().getWindow();
            ventanaActual.hide();

        }catch (IOException e){
            lblMsg.setText("Error al abrir la vista de edición.");
            e.printStackTrace();
        }
    }

    @FXML
    private void onEliminarMascota(ActionEvent event){
        Mascota seleccionada = tvDatosMascotas.getSelectionModel().getSelectedItem();
        if (seleccionada == null) {
            lblMsg.setText("Debe Seleccionar una Mascota para Eliminar. ");
            return;
        }

        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION);
        confirm.setTitle("Confirmar eliminación");
        confirm.setHeaderText(null);
        confirm.setContentText("¿Seguro que deseas eliminar a " + seleccionada.getNombre() + " (" + seleccionada.getCodigoFicha() + ")?");

        Optional<ButtonType> resultado = confirm.showAndWait();
        if (resultado.isPresent() && resultado.get() == ButtonType.OK) {
            try {
                mascotasDAO.EliminarMascota(seleccionada.getCodigoFicha());
                datosMascotas.remove(seleccionada);
                lblMsg.setText("Mascota eliminada correctamente.");
            } catch (Exception e) {
                lblMsg.setText("Error al eliminar mascota: " + e.getMessage());
            }
        }
    }

    @FXML
    private void  onVolverVistaPrincipal(ActionEvent event) {
        abrirVentanaModal("/cl/encargoexamendoo/RegistrarMascota-view.fxml", "Clinica Patitas Felices", event);
    }

    private void abrirVentanaModal(String rutaFXML, String titulo, ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(rutaFXML));
            Parent root = loader.load();

            Stage nuevaVentana = new Stage();
            nuevaVentana.setTitle(titulo);
            nuevaVentana.setScene(new Scene(root));
            nuevaVentana.setResizable(false);
            nuevaVentana.show();

            Stage ventanaActual = (Stage) ((Node) event.getSource()).getScene().getWindow();
            ventanaActual.close();
        } catch (IOException e) {
            lblMsg.setText("Error al cargar vista: " + rutaFXML);
            e.printStackTrace();
        }
    }

    private void cargarMascotasBD() {
        try {
            datosMascotas.setAll(mascotasDAO.ListarMascotas());
        } catch (Exception e) {
            lblMsg.setText("Error al cargar mascotas: " + e.getMessage());
        }
    }
}
