package NUEVACLASE;

	public class TarjetaCredito extends TransferenciaBancaria implements Reembolsable {
	    private double limiteCredito;

	    public TarjetaCredito(String titular, double saldo, double limite) {
	        super(titular, saldo);
	        this.limiteCredito = limite;
	    }

	    @Override
	    public boolean procesarPago(double monto) {
	        if (monto <= 0.0) {
	            System.out.println("[" + idAuditoria + "] Tarjeta rechazada: el monto debe ser mayor a 0.00 USD.");
	            return false;
	        }

	        double capacidadTotal = saldoDisponible + limiteCredito;
	        if (monto > capacidadTotal) {
	            System.out.printf("[%s] Tarjeta rechazada: límite superado (Disponible: %.2f, Límite: %.2f).%n",
	                    idAuditoria, saldoDisponible, limiteCredito);
	            return false;
	        }

	        saldoDisponible -= monto;
	        System.out.printf("[%s] Comprobante TC (%s) - Cargo aprobado: %.2f USD | Saldo restante: %.2f USD%n",
	                idAuditoria, titular, monto, saldoDisponible);
	        return true;
	    }

	    @Override
	    public boolean reembolsar(double monto) {
	        if (monto <= 0.0) {
	            System.out.println("[" + idAuditoria + "] Reembolso rechazado: el monto debe ser positivo.");
	            return false;
	        }

	        saldoDisponible += monto;
	        System.out.printf("[%s] Comprobante de reintegro TC (%s): +%.2f USD | Saldo actualizado: %.2f USD%n",
	                idAuditoria, titular, monto, saldoDisponible);
	        return true;
	    }

	    public double getLimiteCredito() {
	        return limiteCredito;
	    }
	}


