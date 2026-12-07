package ejercicio3;

import ejercicio3.excepciones.DatosPagoInvalidosException;
import ejercicio3.excepciones.DevolucionNoPermitidaException;
import ejercicio3.excepciones.PagoRechazadoException;
import ejercicio3.interfaces.MetodoPago;
import ejercicio3.interfaces.Reembolsable;

public class PagoPayPal implements MetodoPago, Reembolsable {
    private static final int DIAS_DEVOLUCION = 180;
    private static final String EMAIL_REGEX = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";

    private String email;
    private String token;
    private double montoPagado;
    private String referencia;

    public PagoPayPal(String email, String token) {
        setEmail(email);
        setToken(token);
        this.montoPagado = 0;
        this.referencia = null;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        if (email == null || !email.matches(EMAIL_REGEX)) {
            throw new DatosPagoInvalidosException("Email inválido: " + email);
        }
        this.email = email;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        if (token == null || token.trim().isEmpty()) {
            throw new DatosPagoInvalidosException("El token de PayPal no puede estar vacío");
        }
        this.token = token;
    }

    public double getMontoPagado() {
        return montoPagado;
    }

    @Override
    public void validar() {
        System.out.println("✓ Validación exitosa");
    }

    @Override
    public void procesarPago(double monto, String referencia) {
        if (monto <= 0) {
            throw new PagoRechazadoException("El monto debe ser mayor que cero: " + monto);
        }
        if (referencia == null || referencia.trim().isEmpty()) {
            throw new PagoRechazadoException("La referencia de pago no puede estar vacía");
        }
        this.montoPagado = monto;
        this.referencia = referencia;
        System.out.println("💰 Pago procesado: $" + monto + " - Ref: " + referencia);
    }

    @Override
    public String generarComprobante() {
        if (referencia == null || montoPagado <= 0) {
            throw new PagoRechazadoException(
                    "No se ha procesado ningún pago para generar comprobante");
        }
        return "PAYPAL-" + email + "-" + referencia;
    }

    @Override
    public void procesarDevolucion(double monto, String motivo) {
        if (monto <= 0 || monto > montoPagado) {
            throw new DevolucionNoPermitidaException(
                    "Monto de devolución inválido: $" + monto + " (pagado: $" + montoPagado + ")");
        }
        montoPagado -= monto;
        System.out.println("✓ Devolución procesada: $" + monto);
        System.out.println("Motivo: " + motivo);
        System.out.println("Días permitidos: " + diasParaDevolucion() + " días");
    }

    @Override
    public int diasParaDevolucion() {
        return DIAS_DEVOLUCION;
    }
}
