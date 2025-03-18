package visualisation;

import java.util.ArrayList;
import java.util.List;

public abstract class ModeleEcoutable {

    private int compteurNotifications = 0;
    private List<Observateur> observateurs = new ArrayList<>();

    public void ajouterObservateur(Observateur observateur) {
        observateurs.add(observateur);  // Ajouter l'observateur à la liste
    }

    public void retraitEcouteur(Observateur ob) {
        observateurs.remove(ob);
    }

    

    // Notifier tous les observateurs
    public void notifierObservateurs() {
        compteurNotifications++;
        System.out.println("Observateur notifié ! Compteur: " + compteurNotifications);
        for (Observateur observateur : observateurs) {
            observateur.mettreAJour();  // Appeler la méthode mettreAJour() de chaque observateur
        }
    }
}
