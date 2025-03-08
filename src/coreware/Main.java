package coreware;

import java.util.Scanner;
import java.util.ArrayList;
import instruction.*;
import adressage.*;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Bienvenue dans CoreWar !");
        
        // Demande à l'utilisateur d'entrer les instructions pour chaque programme
        System.out.println("Veuillez entrer le premier programme RedCode (une instruction par ligne, ligne vide pour terminer) :");
        ProgrammeRedCode programme1 = saisirProgramme(scanner);

        System.out.println("Veuillez entrer le deuxième programme RedCode (une instruction par ligne, ligne vide pour terminer) :");
        ProgrammeRedCode programme2 = saisirProgramme(scanner);

        // Initialisation du jeu
        Mars mars = new Mars();
        Executeur executeur = new Executeur(mars);

        executeur.initialiserProcessus(programme1);
        executeur.initialiserProcessus(programme2);
        System.out.println("fin de chargement");
        mars.getMemoire().afficherMemoire();

        // Exécution de la partie
        while (!executeur.executerCycle()) {}

        // Vérification du vainqueur
        String resultat = determineVainqueur(executeur);
        System.out.println("Résultat de la partie : " + resultat);
    }

     private static ProgrammeRedCode saisirProgramme(Scanner scanner) {
        ProgrammeRedCode programme = new ProgrammeRedCode();
        while (true) {
            System.out.print("> ");
            String ligne = scanner.nextLine().trim();
            if (ligne.isEmpty()) break;

            Instruction instruction = Instruction.creer(ligne);
            if (instruction != null) {
                programme.ajouterInstruction(instruction);
            } else {
                System.out.println("Instruction invalide, veuillez réessayer.");
            }
        }
        return programme;
    }

 
    private static String determineVainqueur(Executeur executeur) {
        if (executeur.getNombreProcessusActifs() == 0) {
            return "Match nul ! Aucun processus actif.";
        } else if (executeur.getNombreProcessusActifs() == 1) {
            return "Le vainqueur est le programme restant en exécution !";
        } else {
            return "Erreur dans la détermination du vainqueur.";
        }
    }
}
