package coeur.coreware;
import coeur.instruction.*;
import coeur.adressage.*;
import java.util.ArrayList;


public class Main {
    public static void main(String[] args) {
        ListeProgrammes listeProgrammes = new ListeProgrammes();
        Interpreteur inter = new Interpreteur(listeProgrammes);
        

        // Initialisation du jeu
        Mars mars = new Mars(listeProgrammes);
        mars.getMemoire().afficherMemoire();
    }

}
