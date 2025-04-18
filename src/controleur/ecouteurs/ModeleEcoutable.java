package controleur.ecouteurs;

import java.util.ArrayList;
import java.util.List;

/**
 * Classe abstraite fournissant un mécanisme d'observation (patron Observateur).
 *
 * Elle permet aux objets d'ajouter et de notifier des observateurs,
 * que ce soit pour les changements d'état généraux ou spécifiques à une instruction.
 */
public abstract class ModeleEcoutable {

    // Liste des observateurs pour la mise à jour générale
    private List<Observateur> observateurs = new ArrayList<>();

    // Liste des observateurs pour les instructions (texte)
    private List<ObservateurInstruction> observateursInstruction = new ArrayList<>();

    /**
     * Ajoute un observateur général (ex. vue mémoire).
     *
     * @param observateur L'observateur à enregistrer
     */
    public void ajouterObservateur(Observateur observateur) {
        observateurs.add(observateur);
    }

    /**
     * Retire un observateur général.
     *
     * @param ob L'observateur à supprimer
     */
    public void retraitEcouteur(Observateur ob) {
        observateurs.remove(ob);
    }

    /**
     * Ajoute un observateur spécifique aux instructions (ex. affichage instruction courante).
     *
     * @param obs Observateur à notifier lors de l’exécution d’une instruction
     */
    public void ajouterObservateurInstruction(ObservateurInstruction obs) {
        observateursInstruction.add(obs);
    }

    /**
     * Retire un observateur d’instruction.
     *
     * @param obs Observateur à retirer
     */
    public void retirerObservateurInstruction(ObservateurInstruction obs) {
        observateursInstruction.remove(obs);
    }

    /**
     * Notifie tous les observateurs généraux d’un changement d’état.
     * Par exemple : mise à jour de la mémoire.
     */
    public void notifierObservateurs() {
        for (Observateur observateur : observateurs) {
            observateur.mettreAJour();
        }
    }

    /**
     * Notifie les observateurs d’instruction du contenu de l'instruction courante.
     *
     * @param instruction Représentation texte de l’instruction
     * @param origine Identifiant du programme exécutant cette instruction
     */
    public void notifierObservateurs(String instruction, int origine) {
        for (ObservateurInstruction obs : observateursInstruction) {
            obs.mettreAJourInstruction(instruction, origine);
        }
    }
}
