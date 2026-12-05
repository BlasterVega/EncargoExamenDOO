package cl.encargoexamendoo.dao;

public class PestistenciaException extends RuntimeException {

    public PestistenciaException(String message) {
        super(message);
    }
    public PestistenciaException(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }

}
