package collection;

import java.util.*;
import java.util.stream.*;


public class ManipCollections {
	    public static void main(String[] args) {
	        List<Etudiant> etudiants = Arrays.asList(
	            new Etudiant("Amine", 12.5, Arrays.asList("Maths", "Java")),
	            new Etudiant("Abbas", 9.0, Arrays.asList("HTML", "CSS")),
	            new Etudiant("Hadiza", 15.0, Arrays.asList("Java", "SQL")),
	            new Etudiant("Usman", 10.5, Arrays.asList("Reseau"))
	        );

	      
	        List<String> resultats = etudiants.stream()
	            .filter(e -> e.getMoyenne() > 10) 
	            .sorted(Comparator.comparingDouble(Etudiant::getMoyenne).reversed()) 
	            .map(e -> e.getNom().toUpperCase()) 
	            .collect(Collectors.toList());

	        System.out.println("Noms filtrés et triés : " + resultats);


	        double moyenneGenerale = etudiants.stream()
	            .mapToDouble(Etudiant::getMoyenne)
	            .average()
	            .orElse(0.0); 

	        System.out.println("Moyenne générale de la classe : " + moyenneGenerale);
	    }
	

}
