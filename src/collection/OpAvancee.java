package collection;
import java.util.*;
import java.util.stream.*;

public class OpAvancee {
	
	public static void main(String[] args) {
        List<Etudiant> etudiants = Arrays.asList(
             new Etudiant("Amine", 12.5, Arrays.asList("Maths")),
             new Etudiant("Bakar", 8.0, Arrays.asList("Sport")),
             new Etudiant("Umar", 16.5, Arrays.asList("Java", "Maths"))
        );

        
        Map<String, List<Etudiant>> parMention = etudiants.stream()
            .collect(Collectors.groupingBy(e -> {
                if (e.getMoyenne() >= 16) return "TB";
                else if (e.getMoyenne() >= 14) return "B";
                else if (e.getMoyenne() >= 12) return "AB";
                else if (e.getMoyenne() >= 10) return "Passable";
                else return "Non validé";
            }));
        
        System.out.println("Groupes : " + parMention);

       
        DoubleSummaryStatistics stats = etudiants.stream()
            .collect(Collectors.summarizingDouble(Etudiant::getMoyenne));
        
        System.out.println("Max: " + stats.getMax() + ", Moyenne: " + stats.getAverage());

       
        List<String> toutesLesMatieres = etudiants.stream()
            .flatMap(e -> e.getMatieres().stream()) 
            .distinct() 
            .collect(Collectors.toList());

        System.out.println("Toutes les matières : " + toutesLesMatieres);
    }
}
