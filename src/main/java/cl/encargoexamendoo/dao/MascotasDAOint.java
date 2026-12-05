package cl.encargoexamendoo.dao;
import cl.encargoexamendoo.model.*;

import java.util.List;

public interface MascotasDAOint  {

    List<Mascota> ListarMascotas () throws PestistenciaException;

    void AgregarMascotas() throws PestistenciaException;

    void ActualizarMascota () throws PestistenciaException;

    void EliminarMascota () throws PestistenciaException;


}
