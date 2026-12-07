package ejercicio3.interfaces;

public interface Verificable {
    /**
     * Verifica la identidad del pagador mediante su documento.
     * Puede lanzar {@link ejercicio3.excepciones.PagoRechazadoException}
     * si el documento no tiene exactamente 10 dígitos.
     */
    void verificarIdentidad(String documento);

    /**
     * Indica si el método de pago cumple con los criterios de seguridad.
     */
    boolean esSeguro();
}
