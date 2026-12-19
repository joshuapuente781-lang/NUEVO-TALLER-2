package NUEVACLASE;

public interface Reembolsable {
	
	    int DIAS_POLITICA_REEMBOLSO = 20;

	    boolean reembolsar(double monto);

	    default void mostrarPoliticaReembolso() {
	        System.out.println("Política estándar de reembolso: hasta " + DIAS_POLITICA_REEMBOLSO + " días calendario.");
	    }
	}


