package model.coeur;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Mars mars = new Mars();
        Interpreteur inter = new Interpreteur();

        System.out.println("Bienvenue dans CoreWar !");
        int numeroProgramme = 1;

        try (Scanner scanner = new Scanner(System.in)) {
            while (true) {
                System.out.println("Veuillez entrer le programme RedCode numéro " + numeroProgramme + " (une instruction par ligne, ligne vide pour terminer) :");

                // Lire tout le programme en texte brut
                StringBuilder programmeTexte = new StringBuilder();
                while (true) {
                    String ligne = scanner.nextLine().trim();
                    if (ligne.isEmpty()) break;
                    programmeTexte.append(ligne).append("\n");
                }

                String nomProgramme = "Programme_" + numeroProgramme;
                ProgrammeRedCode programme = inter.textToProgramme(programmeTexte.toString(), nomProgramme, numeroProgramme);

                // Affichage du programme saisi
                System.out.println("Le programme " + numeroProgramme + " : \n" + programme);

                mars.getListeProgrammes().ajouterProgramme(programme);
                numeroProgramme++;

                System.out.println("Voulez-vous rentrer un autre programme ? (Tapez 'non' pour arrêter, sinon 'oui')");
                System.out.print("> ");
                String reponse = scanner.nextLine().trim().toLowerCase();

                if (reponse.equals("non")) break;
            }
        } // Le scanner est fermé automatiquement ici

        mars.getMemoire().remplirMemoire(mars.getListeProgrammes());

        while (!mars.getCU().getJeuTerminer()) {
            mars.getCU().executerCycle(10);
        }

        if(mars.getCU().getProgrammeVainqueur() != null){
        System.out.println("Le programme vainqueur est : " + mars.getCU().getProgrammeVainqueur().getNom());
        }
    }
}

