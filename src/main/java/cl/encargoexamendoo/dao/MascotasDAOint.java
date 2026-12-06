package cl.encargoexamendoo.dao;
import cl.encargoexamendoo.model.*;

import java.sql.SQLException;
import java.util.List;

public interface MascotasDAOint  {


    List<Mascota> ListarMascotas () throws PersistenciaException, SQLException;

    void AgregarMascotas(Mascota mascota) throws PersistenciaException;

    void ActualizarMascota (Mascota mascota) throws PersistenciaException;

    void EliminarMascota (String cod) throws PersistenciaException;

    void InsertarTutor(Tutor tutor) throws PersistenciaException;

    boolean ActualizarTutor(Tutor tutor)throws PersistenciaException;

    void EliminarTutor(String rut) throws PersistenciaException;
}
