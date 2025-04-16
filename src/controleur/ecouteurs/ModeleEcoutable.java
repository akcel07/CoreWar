package controleur.ecouteurs;

import java.util.ArrayList;
import java.util.List;

public abstract class ModeleEcoutable {

    // Liste des observateurs pour la mise à jour générale
    private List<Observateur> observateurs = new ArrayList<>();

    // Liste des observateurs pour les instructions (texte)
    private List<ObservateurInstruction> observateursInstruction = new ArrayList<>();

    // Ajout des observateurs graphiques (ex : mémoire)
    public void ajouterObservateur(Observateur observateur) {
        observateurs.add(observateur);
    }

    public void retraitEcouteur(Observateur ob) {
        observateurs.remove(ob);
    }

    // Ajout des observateurs d'instruction (ex : affichage d'instruction)
    public void ajouterObservateurInstruction(ObservateurInstruction obs) {
        observateursInstruction.add(obs);
    }

    public void retirerObservateurInstruction(ObservateurInstruction obs) {
        observateursInstruction.remove(obs);
    }

    // Notification standard (vue mémoire, etc.)
    public void notifierObservateurs() {
        for (Observateur observateur : observateurs) {
            observateur.mettreAJour();
        }
    }

    // Notification spécifique à l'instruction courante
    public void notifierObservateurs(String instruction, int origine) {
        for (ObservateurInstruction obs : observateursInstruction) {
            obs.mettreAJourInstruction(instruction,origine);
        }
    }
}
