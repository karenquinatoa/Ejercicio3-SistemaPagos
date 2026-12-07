package ejercicio3;

import ejercicio3.excepciones.DatosPagoInvalidosException;
import ejercicio3.excepciones.DevolucionNoPermitidaException;
import ejercicio3.excepciones.PagoException;
import ejercicio3.excepciones.PagoRechazadoException;

public class Main {
    public static void main(String[] args) {
        ProcesadorPagos procesador = new ProcesadorPagos();

        PagoTarjeta tarjeta = new PagoTarjeta("4111222233335678", "123", "12/2028", "Karen Quinatoa");
        PagoPayPal paypal = new PagoPayPal("usuario@email.com", "TOKEN-PP-987");
        PagoTransferencia transferencia = new PagoTransferencia(
                "1234567890", "Banco Pichincha", "Karen Quinatoa");

        System.out.println("=== PROCESAMIENTO DE PAGOS ===");


        System.out.println("--- Pago con Tarjeta de Crédito ---");
        String compTarjeta = procesador.realizarPago(tarjeta, 250.0, "TXN-001", "1234567890");
        System.out.println("Comprobante: " + compTarjeta);
        System.out.println();


        System.out.println("--- Pago con PayPal ---");
        String compPaypal = procesador.realizarPago(paypal, 180.0, "TXN-002", null);
        System.out.println("Comprobante: " + compPaypal);
        System.out.println();


        System.out.println("--- Pago con Transferencia ---");
        String compTransferencia = procesador.realizarPago(
                transferencia, 500.0, "TXN-003", "0987654321");
        System.out.println("Comprobante: " + compTransferencia);
        System.out.println();

        System.out.println("=== PROCESAMIENTO DE DEVOLUCIONES ===");


        System.out.println("--- Devolución Tarjeta ---");
        procesador.realizarDevolucion(tarjeta, 50.0, "Producto defectuoso");
        System.out.println();


        System.out.println("--- Devolución Transferencia ---");
        try {
            procesador.realizarDevolucion(transferencia, 50.0, "Error de compra");
        } catch (DevolucionNoPermitidaException e) {
            System.out.println("✗ " + e.getMessage());
        }
        System.out.println();


        System.out.println("--- Devolución PayPal ---");
        try {
            procesador.realizarDevolucion(paypal, 300.0, "Cambio de opinión");
        } catch (DevolucionNoPermitidaException e) {
            System.out.println("✗ [" + e.getClass().getSimpleName() + "] " + e.getMessage());
        } catch (PagoException e) {
            System.out.println("✗ [" + e.getClass().getSimpleName() + "] " + e.getMessage());
        }
        System.out.println();

        // Totales
        System.out.println("TOTAL PROCESADO: $" + procesador.getTotalProcesado());
        System.out.println("TOTAL DEVUELTO: $" + procesador.getTotalDevuelto());
        System.out.println("NETO: $" + procesador.getNeto());
        System.out.println();

        System.out.println("=== PRUEBAS DE EXCEPCIONES ===");


        try {
            new PagoTarjeta("4111222233335678", "12", "12/2028", "Karen Quinatoa");
        } catch (DatosPagoInvalidosException e) {
            System.out.println("[" + e.getClass().getSimpleName() + "] " + e.getMessage());
        }


        try {
            new PagoTarjeta("4111222233335678", "123", "13/2028", "Karen Quinatoa");
        } catch (DatosPagoInvalidosException e) {
            System.out.println("[" + e.getClass().getSimpleName() + "] " + e.getMessage());
            if (e.getCause() != null) {
                System.out.println("   Causa original: " + e.getCause().getClass().getSimpleName());
            }
        }

        try {
            PagoTarjeta tarjetaExpirada = new PagoTarjeta(
                    "4111222233335678", "123", "01/2020", "Karen Quinatoa");
            procesador.realizarPago(tarjetaExpirada, 100.0, "TXN-004", "1234567890");
        } catch (DatosPagoInvalidosException e) {
            System.out.println("[" + e.getClass().getSimpleName() + "] " + e.getMessage());
        }


        try {
            new PagoPayPal("usuario.email.com", "TOKEN-PP-111");
        } catch (PagoException e) {
            System.out.println("[" + e.getClass().getSimpleName() + "] " + e.getMessage());
        }


        try {
            procesador.realizarPago(transferencia, -20.0, "TXN-005", "0987654321");
        } catch (PagoRechazadoException e) {
            System.out.println("[" + e.getClass().getSimpleName() + "] " + e.getMessage());
        }


        try {
            procesador.realizarPago(tarjeta, 75.0, "TXN-006", "12345");
        } catch (PagoRechazadoException e) {
            System.out.println("[" + e.getClass().getSimpleName() + "] " + e.getMessage());
        }

        System.out.println("TOTAL PROCESADO: $" + procesador.getTotalProcesado());
        System.out.println("Fin del programa");
    }
}
