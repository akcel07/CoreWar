package model.genetic;

import model.coeur.ProgrammeRedCode;

import java.util.List;

public class TestEvaluation {
    public static void main(String[] args) {
        // Crée une instance de la classe Evaluation
        Evaluation evaluation = new Evaluation();

        // Affiche les programmes génétiques
        System.out.println("=== Programmes Génétiques (aléatoires) ===");
        List<ProgrammeRedCode> genetiques = evaluation.getProgrammesGenetiques();
        for (int i = 0; i < genetiques.size(); i++) {
            System.out.println("\nProgramme Génétique #" + (i + 1) + ":");
            System.out.println(genetiques.get(i));
        }

        // Affiche les programmes de référence
        System.out.println("\n=== Programmes de Référence (fichiers .red) ===");
        List<ProgrammeRedCode> references = evaluation.getProgrammesReferences();
        System.err.println(references.size());
        for (int i = 0; i < references.size(); i++) {
            System.out.println("\nProgramme Référence #" + (i + 1) + ":");
            System.out.println(references.get(i));
        }
    }
}
