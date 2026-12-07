package ejercicio3.excepciones;

public class DatosPagoInvalidosException extends PagoException {
    public DatosPagoInvalidosException(String mensaje) {
        super(mensaje);
    }

    public DatosPagoInvalidosException(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }
}
