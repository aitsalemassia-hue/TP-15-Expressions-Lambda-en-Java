package projet;

import java.util.Arrays;
import java.util.List;
import java.util.function.Function;

public class ReferencesMethodes {
    public static void main(String[] args) {
        List<String> noms = Arrays.asList("Assiya", "Salma", "Radia");
        
        // Référence à une méthode statique
        Function<String, Integer> longueur = String::length;
        System.out.println("Longueur de 'Assiya' : " + longueur.apply("Assiya"));
        
        // Référence à une méthode d'instance
        String exemple = "Salut";
        Function<String, String> upper = String::toUpperCase;
        System.out.println("Uppercase : " + upper.apply("tout le monde"));
        
        // Référence à un constructeur
        Function<String, StringBuilder> stringBuilder = StringBuilder::new;
        System.out.println("SB : " + stringBuilder.apply("Test"));
        
    }
}