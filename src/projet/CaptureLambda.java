package projet;

import java.util.function.IntUnaryOperator;

public class CaptureLambda {
	public static void main(String[] args) {
		
		final int multiplicateur=5;
		
		
		IntUnaryOperator multiplier=n -> n * multiplicateur;
		
		
		System.out.println("10 * 4 = " + multiplier.applyAsInt(10));
		
		
		//multiplicateur = 10;// Erreur de compilation

	}

}
