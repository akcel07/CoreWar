package visualisation;
import coeur.coreware.*;

public class Demo {
    public static void main(String[] args) {
        System.out.println("Démarrage du programme...");

        // Créer la liste des programmes et la mémoire
        Interpreteur interpreteur = new Interpreteur(1);
        // Créer le panneau (interface graphique)
        Mars mars = new Mars();
        Panneau panneau = new Panneau(mars);
 
        
        // Créer le contrôleur et l'associer à la mémoire et à la vue
        Controleur controleur = new Controleur(mars ,panneau,interpreteur);
        
        // Créer et afficher la fenêtre principale avec le panneau
        FenetrePrincipale fenetre = new FenetrePrincipale(panneau);
        

        fenetre.setVisible(true);
    }
        
}
