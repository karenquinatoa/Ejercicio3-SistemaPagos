package ejercicio3;

import ejercicio3.excepciones.DevolucionNoPermitidaException;
import ejercicio3.excepciones.PagoRechazadoException;
import ejercicio3.interfaces.MetodoPago;
import ejercicio3.interfaces.Reembolsable;
import ejercicio3.interfaces.Verificable;

public class ProcesadorPagos {
    private double totalProcesado;
    private double totalDevuelto;

    public ProcesadorPagos() {
        this.totalProcesado = 0;
        this.totalDevuelto = 0;
    }

    public String realizarPago(MetodoPago pago, double monto, String referencia, String documento) {
        if (monto <= 0) {
            throw new PagoRechazadoException("El monto debe ser mayor que cero: " + monto);
        }
        pago.validar();
        if (pago instanceof Verificable) {
            Verificable verificable = (Verificable) pago;
            verificable.verificarIdentidad(documento);
            if (!verificable.esSeguro()) {
                throw new PagoRechazadoException(
                        "El método de pago no cumple con los requisitos de seguridad");
            }
            System.out.println("✓ Método de pago seguro");
        }
        pago.procesarPago(monto, referencia);
        totalProcesado += monto;
        return pago.generarComprobante();
    }

    public void realizarDevolucion(MetodoPago pago, double monto, String motivo) {
        if (!(pago instanceof Reembolsable)) {
            throw new DevolucionNoPermitidaException(
                    "Este método de pago no permite devoluciones");
        }
        Reembolsable reembolsable = (Reembolsable) pago;
        reembolsable.procesarDevolucion(monto, motivo);
        totalDevuelto += monto;
    }

    public double getTotalProcesado() {
        return totalProcesado;
    }

    public double getTotalDevuelto() {
        return totalDevuelto;
    }

    public double getNeto() {
        return totalProcesado - totalDevuelto;
    }
}
