package coeur.coreware;

import coeur.adressage.*;
import coeur.instruction.*;

import java.util.ArrayList;


public class Main {
    public static void main(String[] args) {
        ListeProgrammes listeProgrammes = new ListeProgrammes();
        Interpreteur inter = new Interpreteur(listeProgrammes);
        inter.boiteDeDialoge();

        // Initialisation du jeu
        Mars mars = new Mars(listeProgrammes);
        mars.getMemoire().afficherMemoire();
    }

}
