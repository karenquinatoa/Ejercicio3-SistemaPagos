package ejercicio3.interfaces;

public interface MetodoPago {
    /**
     * Valida que el método de pago esté vigente y listo para usarse.
     * Puede lanzar {@link ejercicio3.excepciones.DatosPagoInvalidosException}
     * si, por ejemplo, una tarjeta se encuentra expirada.
     */
    void validar();

    /**
     * Procesa el pago por el monto y referencia indicados.
     * Puede lanzar {@link ejercicio3.excepciones.PagoRechazadoException}
     * si el monto es menor o igual a cero o la referencia es inválida.
     */
    void procesarPago(double monto, String referencia);

    /**
     * Genera el comprobante del pago procesado.
     * Puede lanzar {@link ejercicio3.excepciones.PagoRechazadoException}
     * si aún no se ha realizado ningún pago previo.
     */
    String generarComprobante();
}
