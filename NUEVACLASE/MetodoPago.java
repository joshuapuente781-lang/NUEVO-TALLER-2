package NUEVACLASE;



public abstract class MetodoPago {
    protected String titular;
    protected double saldoDisponible;
    protected final String idAuditoria;
    public static int totalMetodosCreados;

    static {
        totalMetodosCreados = 0;
        System.out.println("[AUDITORÍA SISTEMA] Módulo de Métodos de Pago inicializado formalmente.");
    }

    {
        String caracteres = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
        String codigo = "";
        for (int i = 0; i < 8; i++) {
            int indice = (int) (Math.random() * caracteres.length());
            codigo = codigo + caracteres.charAt(indice);
        }

        this.idAuditoria = "AUD-" + codigo;
        totalMetodosCreados++;
        System.out.println("[TRAZABILIDAD] Instrumento #" + totalMetodosCreados + " | ID: " + this.idAuditoria);
    }

    public MetodoPago(String titular, double saldoDisponible) {
        this.titular = titular;
        this.saldoDisponible = saldoDisponible;
    }

    public abstract boolean procesarPago(double monto);

    public boolean procesarPago(double monto, String moneda) {
        if (monto <= 0.0) {
            System.out.println("[" + idAuditoria + "] Pago multimoneda rechazado: monto inválido.");
            return false;
        }

        String divisa = (moneda == null) ? "USD" : moneda.trim().toUpperCase();
        double tasa = 1.0;

        if ("EUR".equals(divisa)) {
            tasa = 1.10;
        } else if ("MXN".equals(divisa)) {
            tasa = 0.055;
        } else {
            divisa = "USD";
        }

        double montoConvertidoUsd = monto * tasa;
        System.out.printf("[%s] Conversión %s -> USD | Original: %.2f | Tasa: %.3f | Equivalente USD: %.2f%n",
                idAuditoria, divisa, monto, tasa, montoConvertidoUsd);

        return procesarPago(montoConvertidoUsd);
    }

    public String getTitular() {
        return titular;
    }

    public double getSaldoDisponible() {
        return saldoDisponible;
    }

    public String getIdAuditoria() {
        return idAuditoria;
    }
}