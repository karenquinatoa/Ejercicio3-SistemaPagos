package ejercicio3;

import ejercicio3.excepciones.DatosPagoInvalidosException;
import ejercicio3.excepciones.PagoRechazadoException;
import ejercicio3.interfaces.MetodoPago;
import ejercicio3.interfaces.Verificable;

public class PagoTransferencia implements MetodoPago, Verificable {
    private String numeroCuenta;
    private String banco;
    private String titular;
    private String referencia;
    private double montoPagado;

    public PagoTransferencia(String numeroCuenta, String banco, String titular) {
        setNumeroCuenta(numeroCuenta);
        setBanco(banco);
        setTitular(titular);
        this.referencia = null;
        this.montoPagado = 0;
    }

    public String getNumeroCuenta() {
        return numeroCuenta;
    }

    public void setNumeroCuenta(String numeroCuenta) {
        if (numeroCuenta == null || !numeroCuenta.matches("\\d{10}")) {
            throw new DatosPagoInvalidosException(
                    "El número de cuenta debe tener exactamente 10 dígitos: " + numeroCuenta);
        }
        this.numeroCuenta = numeroCuenta;
    }

    public String getBanco() {
        return banco;
    }

    public void setBanco(String banco) {
        if (banco == null || banco.trim().isEmpty()) {
            throw new DatosPagoInvalidosException("El nombre del banco no puede estar vacío");
        }
        this.banco = banco;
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

    @Override
    public void validar() {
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
        System.out.println("🏦 Pago procesado: $" + monto + " - Ref: " + referencia);
    }

    @Override
    public String generarComprobante() {
        if (referencia == null || montoPagado <= 0) {
            throw new PagoRechazadoException(
                    "No se ha procesado ningún pago para generar comprobante");
        }
        return "TRANSFER-" + numeroCuenta + "-" + referencia;
    }
}
