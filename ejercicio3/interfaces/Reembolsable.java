package ejercicio3.interfaces;

public interface Reembolsable {
    /**
     * Procesa una devolución por el monto y motivo indicados.
     * Puede lanzar {@link ejercicio3.excepciones.DevolucionNoPermitidaException}
     * si el monto es menor o igual a cero o supera el monto pagado.
     */
    void procesarDevolucion(double monto, String motivo);

    /**
     * Devuelve la cantidad de días permitidos para realizar una devolución.
     */
    int diasParaDevolucion();
}
