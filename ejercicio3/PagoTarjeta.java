package ejercicio3;

import ejercicio3.excepciones.DatosPagoInvalidosException;
import ejercicio3.excepciones.DevolucionNoPermitidaException;
import ejercicio3.excepciones.PagoRechazadoException;
import ejercicio3.interfaces.MetodoPago;
import ejercicio3.interfaces.Reembolsable;
import ejercicio3.interfaces.Verificable;

import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class PagoTarjeta implements MetodoPago, Reembolsable, Verificable {
    private static final int DIAS_DEVOLUCION = 30;
    private static final DateTimeFormatter FORMATO = DateTimeFormatter.ofPattern("MM/yyyy");

    private String numeroTarjeta;
    private String cvv;
    private YearMonth fechaExpiracion;
    private String titular;
    private double montoPagado;
    private String referencia;

    public PagoTarjeta(String numeroTarjeta, String cvv, String fechaExpiracion, String titular) {
        setNumeroTarjeta(numeroTarjeta);
        setCvv(cvv);
        setFechaExpiracion(fechaExpiracion);
        setTitular(titular);
        this.montoPagado = 0;
        this.referencia = null;
    }

    public String getNumeroTarjeta() {
        return numeroTarjeta;
    }

    public void setNumeroTarjeta(String numeroTarjeta) {
        if (numeroTarjeta == null || !numeroTarjeta.matches("\\d{16}")) {
            throw new DatosPagoInvalidosException(
                    "El número de tarjeta debe tener exactamente 16 dígitos: " + numeroTarjeta);
        }
        this.numeroTarjeta = numeroTarjeta;
    }

    public String getCvv() {
        return cvv;
    }

    public void setCvv(String cvv) {
        if (cvv == null || !cvv.matches("\\d{3}")) {
            throw new DatosPagoInvalidosException(
                    "El CVV debe tener exactamente 3 dígitos: " + cvv);
        }
        this.cvv = cvv;
    }

    public YearMonth getFechaExpiracion() {
        return fechaExpiracion;
    }

    public void setFechaExpiracion(String fecha) {
        if (fecha == null) {
            throw new DatosPagoInvalidosException("La fecha de expiración no puede ser nula");
        }
        try {
            this.fechaExpiracion = YearMonth.parse(fecha, FORMATO);
        } catch (DateTimeParseException e) {
            throw new DatosPagoInvalidosException(
                    "Formato de fecha inválido (MM/yyyy): " + fecha, e);
        }
    }

    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        if (titular == null || titular.trim().isEmpty()) {
            throw new DatosPagoInvalidosException("El titular no puede estar vacío");
        }
        this.titular = titular;
    }

    public double getMontoPagado() {
        return montoPagado;
    }

    @Override
    public void validar() {
        if (fechaExpiracion.isBefore(YearMonth.now())) {
            throw new DatosPagoInvalidosException(
                    "Tarjeta expirada: " + fechaExpiracion.format(FORMATO));
        }
        System.out.println("✓ Validación exitosa");
    }

    @Override
    public void verificarIdentidad(String documento) {
        if (documento == null || !documento.matches("\\d{10}")) {
            throw new PagoRechazadoException("Documento de identidad inválido: " + documento);
        }
        System.out.println("✓ Identidad verificada: CI " + documento);
    }

    @Override
    public boolean esSeguro() {
        return true;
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
        System.out.println("💳 Pago procesado: $" + monto + " - Ref: " + referencia);
    }

    @Override
    public String generarComprobante() {
        if (referencia == null || montoPagado <= 0) {
            throw new PagoRechazadoException(
                    "No se ha procesado ningún pago para generar comprobante");
        }
        return "TARJETA-xxxx-" + numeroTarjeta.substring(12) + "-" + referencia;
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
