package visualisation;
import coeur.coreware.*;

public class Demo {
    public static void main(String[] args) {
        System.out.println("Démarrage du programme...");

        // Créer la liste des programmes et la mémoire
        ListeProgrammes listeProgrammes = new ListeProgrammes();
        Memoire memoire = new Memoire(listeProgrammes);

        // Créer le panneau (interface graphique)
        Panneau panneau = new Panneau(memoire);
        
        // Créer le contrôleur et l'associer à la mémoire et à la vue
        Controleur controleur = new Controleur(panneau, memoire);
        
        // Créer et afficher la fenêtre principale avec le panneau
        FenetrePrincipale fenetre = new FenetrePrincipale(panneau);
        

        fenetre.setVisible(true);
    }
        
}
