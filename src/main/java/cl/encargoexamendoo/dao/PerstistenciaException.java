package cl.encargoexamendoo.dao;

public class PerstistenciaException extends RuntimeException {

    public PerstistenciaException(String message) {
        super(message);
    }
    public PerstistenciaException(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }

}
