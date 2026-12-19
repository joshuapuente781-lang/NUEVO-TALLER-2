package NUEVACLASE;

public class Main {
    public static void main(String[] args) {
        MetodoPago[] metodos = new MetodoPago[2];
        metodos[0] = new TarjetaCredito("Ana Pérez", 100.00, 300.00);
        metodos[1] = new TransferenciaBancaria("Carlos Ruiz", 120.00);

        System.out.println("\n--- Cobros en USD (Polimorfismo) ---");
        for (int i = 0; i < metodos.length; i++) {
            metodos[i].procesarPago(50.00);
        }

        System.out.println("\n--- Cobro multimoneda (Sobrecarga) ---");
        metodos[0].procesarPago(20.00, "EUR");

        System.out.println("\n--- Inspección de reembolsabilidad ---");
        for (int i = 0; i < metodos.length; i++) {
            MetodoPago actual = metodos[i];
            if (actual instanceof Reembolsable) {
                Reembolsable reembolsable = (Reembolsable) actual;
                reembolsable.mostrarPoliticaReembolso();
                reembolsable.reembolsar(25.00);
            } else {
                System.out.println("[" + actual.getIdAuditoria() + "] " + actual.getTitular()
                        + " no admite reembolsos en esta pasarela.");
            }
        }
    }
}