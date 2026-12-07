package ejercicio3.excepciones;

public class PagoRechazadoException extends PagoException {
    public PagoRechazadoException(String mensaje) {
        super(mensaje);
    }

    public PagoRechazadoException(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }
}
