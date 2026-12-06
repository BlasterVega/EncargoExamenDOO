package cl.encargoexamendoo.Controller;

import cl.encargoexamendoo.dao.MascotasDAO;
import cl.encargoexamendoo.model.Mascota;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableView;

public class DatosMascotaController {
    private static final ObservableList<Mascota> datosMascotas = FXCollections.observableArrayList();
    MascotasDAO mascotasDAO = new MascotasDAO();

    @FXML
    private Label lblMsg;
    @FXML
    private TableView tvMascotas;
    @FXML
    private Button btnEliminar;
    @FXML
    private Button btnActualizar;
    @FXML
    private Button btnVolver;

    @FXML
    public void initialize(){
        mascotasDAO.ListarMascotas();
    }
    @FXML
    private void onVolver(){

    }
    @FXML
    private void onActualizarMascota(){

    }
    @FXML
    private void onEliminarMascota(){

    }

}
