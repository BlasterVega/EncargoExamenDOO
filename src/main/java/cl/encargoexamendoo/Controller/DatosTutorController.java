package cl.encargoexamendoo.Controller;

import cl.encargoexamendoo.dao.MascotasDAO;
import cl.encargoexamendoo.model.Tutor;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class DatosTutorController {
    private static final ObservableList<Tutor> datosTutores = FXCollections.observableArrayList();
    MascotasDAO mascotasDAO = new MascotasDAO();
}
