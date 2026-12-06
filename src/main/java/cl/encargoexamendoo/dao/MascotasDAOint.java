package cl.encargoexamendoo.dao;
import cl.encargoexamendoo.model.*;

import java.sql.SQLException;
import java.util.List;

public interface MascotasDAOint  {


    List<Mascota> ListarMascotas () throws PerstistenciaException, SQLException;

    void AgregarMascotas(Mascota mascota) throws PerstistenciaException;

    void ActualizarMascota (Mascota mascota) throws PerstistenciaException;

    void EliminarMascota (String cod) throws PerstistenciaException;

    void InsertarTutor(Tutor tutor) throws PerstistenciaException;
}
