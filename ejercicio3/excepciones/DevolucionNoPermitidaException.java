package ejercicio3.excepciones;

public class DevolucionNoPermitidaException extends PagoException {
    public DevolucionNoPermitidaException(String mensaje) {
        super(mensaje);
    }

    public DevolucionNoPermitidaException(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }
}
