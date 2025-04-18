package controleur.ecouteurs;

/**
 * Interface pour les observateurs spécialisés dans les instructions RedCode.
 *
 * Elle est utilisée pour recevoir des notifications contenant une instruction exécutée
 * ainsi que l'identifiant du programme qui l’a exécutée.
 */
public interface ObservateurInstruction {

    /**
     * Méthode appelée lorsqu'une instruction est exécutée.
     *
     * @param instruction Chaîne représentant l'instruction exécutée
     * @param origine Identifiant du programme (1 ou 2 généralement)
     */
    void mettreAJourInstruction(String instruction, int origine);
}
