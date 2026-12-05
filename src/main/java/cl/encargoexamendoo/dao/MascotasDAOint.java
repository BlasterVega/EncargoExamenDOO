package cl.encargoexamendoo.dao;
import cl.encargoexamendoo.model.*;

import java.sql.SQLException;
import java.util.List;

public interface MascotasDAOint  {


    List<Mascota> ListarMascotas () throws PestistenciaException, SQLException;

    void AgregarMascotas() throws PestistenciaException;

    void ActualizarMascota () throws PestistenciaException;

    void EliminarMascota () throws PestistenciaException;

    void InsertarTutor() throws PestistenciaException;
}
