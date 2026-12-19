package NUEVACLASE;



public class TransferenciaBancaria extends MetodoPago {
    private static final double COMISION_FIJA = 1.50;

    public TransferenciaBancaria(String titular, double saldo) {
        super(titular, saldo);
    }

    @Override
    public boolean procesarPago(double monto) {
        if (monto <= 0.0) {
            System.out.println("[" + idAuditoria + "] Transferencia rechazada: el monto debe ser mayor a 0.00 USD.");
            return false;
        }

        double costoTotal = monto + COMISION_FIJA;
        if (saldoDisponible < costoTotal) {
            System.out.printf("[%s] Transferencia cancelada: fondos insuficientes (Requerido: %.2f USD, Saldo: %.2f USD).%n",
                    idAuditoria, costoTotal, saldoDisponible);
            return false;
        }

        saldoDisponible -= costoTotal;
        System.out.printf("[%s] Comprobante Transferencia (%s) - Nominal: %.2f USD + Comisión: %.2f USD = %.2f USD | Saldo: %.2f USD%n",
                idAuditoria, titular, monto, COMISION_FIJA, costoTotal, saldoDisponible);
        return true;
    }
}