import vue.*;
import model.coeur.*;
import controleur.*;

/**
 * Classe de démonstration pour lancer l'application CoreWar avec interface graphique.
 *
 * Cette classe initialise :
 * 
 *     le modèle (mémoire, programmes, interpréteur)
 *     la vue (panneau graphique et fenêtre)
 *     le contrôleur (liaison entre modèle et vue)
 * Ensuite, elle affiche la fenêtre principale.
 */
public class Demo {

    /**
     * Point d'entrée principal du programme graphique.
     *
     * @param args Les arguments de la ligne de commande (non utilisés ici)
     */
    public static void main(String[] args) {
        System.out.println("Démarrage du programme...");

        // Créer la liste des programmes et la mémoire
        Interpreteur interpreteur = new Interpreteur();

        // Créer le cœur de la machine CoreWar
        Mars mars = new Mars();

        // Créer l'interface graphique
        Panneau panneau = new Panneau(mars);

        // Lier le contrôleur avec le modèle et la vue
        new Controleur(mars, panneau, interpreteur);

        // Créer et afficher la fenêtre principale
        FenetrePrincipale fenetre = new FenetrePrincipale(panneau);
        fenetre.setVisible(true);
    }
}
