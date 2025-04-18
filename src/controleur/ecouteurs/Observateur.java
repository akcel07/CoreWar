package controleur.ecouteurs;

/**
 * Interface pour les observateurs généraux dans le patron de conception Observateur.
 * 
 * Les classes implémentant cette interface doivent réagir aux notifications
 * émises par des instances de {@link ModeleEcoutable}, en mettant à jour leur état ou leur affichage.
 */
public interface Observateur {

    /**
     * Méthode appelée lorsqu'un changement a lieu dans le modèle observé.
     * 
     * Les implémentations typiques déclenchent une mise à jour visuelle ou logique.
     */
    void mettreAJour();
}
