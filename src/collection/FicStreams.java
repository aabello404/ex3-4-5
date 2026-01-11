package collection;
import java.util.*;
import java.util.stream.*;
import java.io.IOException;
import java.nio.file.*;
import java.nio.file.Files;
public class FicStreams {

	public static void main(String[] args) {

		String fileName = "texte.txt"; 

        try (Stream<String> lines = Files.lines(Paths.get(fileName))) {
            
            
            List<String> mots = lines
                .flatMap(line -> Arrays.stream(line.split("\\s+"))) 
                .collect(Collectors.toList());

            
            long nombreMots = mots.size();

            
            String motLePlusLong = mots.stream()
                .max(Comparator.comparingInt(String::length))
                .orElse("");

            
            List<String> voyelles = mots.stream()
                .filter(w -> w.matches("^[AEIOUaeiou].*")) 
                .collect(Collectors.toList());

            System.out.println("Total mots : " + nombreMots);
            System.out.println("Mot le plus long : " + motLePlusLong);
            System.out.println("Mots commençant par voyelle : " + voyelles);

        } catch (IOException e) {
            e.printStackTrace();
        }

	}

}
