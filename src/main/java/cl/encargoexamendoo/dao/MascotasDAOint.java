package cl.encargoexamendoo.dao;
import cl.encargoexamendoo.model.*;

import javax.print.DocFlavor;
import java.sql.SQLException;
import java.util.List;

public interface MascotasDAOint  {


    List<Mascota> ListarMascotas () throws PestistenciaException, SQLException;

    void AgregarMascotas(Mascota mascota) throws PestistenciaException;

    void ActualizarMascota (Mascota mascota) throws PestistenciaException;

    void EliminarMascota (String cod) throws PestistenciaException;

    void InsertarTutor(Tutor tutor) throws PestistenciaException;
}
