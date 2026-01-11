package collection;

import java.util.*;


public class Etudiant {
    private String nom;
    private double moyenne;
    private List<String> matieres; 

    public Etudiant(String nom, double moyenne, List<String> matieres) {
        this.nom = nom;
        this.moyenne = moyenne;
        this.matieres = matieres;
    }

    public String getNom() { return nom; }
    public double getMoyenne() { return moyenne; }
    public List<String> getMatieres() { return matieres; }

    @Override
    public String toString() { return nom + " (" + moyenne + ")"; }
}