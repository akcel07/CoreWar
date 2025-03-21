package coeur.coreware;

import coeur.adressage.*;
import coeur.instruction.*;
import java.util.*;
import java.util.ArrayList;


public class Main {
    public static void main(String[] args) {
        //ListeProgrammes listeProgrammes = new ListeProgrammes();
                // Initialisation du jeu
        Mars mars = new Mars();
        Interpreteur inter = new Interpreteur();
        Scanner scanner = new Scanner(System.in);
        System.out.println("Bienvenue dans CoreWar !");
        int numeroProgramme = 1;

        while (true) {
            System.out.println("Veuillez entrer le programme RedCode numéro " + numeroProgramme + " (une instruction par ligne, ligne vide pour terminer) :");
            
            ProgrammeRedCode programme = inter.saisirProgramme();

            // Affichage du programme saisi
            System.out.println("Le programme " + numeroProgramme + " : \n" + programme);

            mars.getListeProgrammes().ajouterProgramme(programme);
            
            numeroProgramme++;

            System.out.println("Voulez-vous rentrer un autre programme ? (Tapez 'non' pour arrêter, sinon 'oui')");
            System.out.print("> ");
            String ligne = scanner.nextLine().trim().toLowerCase();

            if (ligne.equals("non")) {
                mars.getMemoire().remplirMemoire(mars.getListeProgrammes());
                mars.getCU().executerCycle(true);
                break;
            }
        }


    }

}
