package cl.encargoexamendoo.Controller;

import cl.encargoexamendoo.dao.MascotasDAO;
import cl.encargoexamendoo.model.Mascota;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class DatosMascotaController {
    private static final ObservableList<Mascota> datosMascotas = FXCollections.observableArrayList();
    MascotasDAO mascotasDAO = new MascotasDAO();
}
