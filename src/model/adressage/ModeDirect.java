package model.adressage;

import model.coeur.Memoire;

/**
 * Implémentation du mode d'adressage direct dans le langage RedCode.
 * 
 * En mode direct, l'opérande est ajouté à l'adresse de l'instruction pour 
 * obtenir l'adresse cible dans la mémoire.
 */
public class ModeDirect implements ModeAdressage {

    private int operande;

    /**
     * Constructeur du mode d'adressage direct.
     *
     * @param operande Valeur de l'opérande utilisé pour le calcul de l'adresse
     */
    public ModeDirect(int operande) {
        this.operande = operande;
    }

    /**
     * Calcule l'adresse cible en mode direct.
     * L'adresse cible est simplement : adresse + opérande.
     *
     * @param memoire Mémoire dans laquelle se fait l'adressage
     * @param adresse Adresse de base (adresse de l'instruction)
     * @param operande Valeur de l'opérande à ajouter
     * @return Adresse cible résultante
     */
    @Override
    public int adresseCible(Memoire memoire, int adresse, int operande) {
        return adresse + operande;
    }

    /**
     * Clone ce mode d'adressage direct.
     *
     * @return Une nouvelle instance de ModeDirect avec le même opérande
     */
    @Override
    public ModeAdressage clone() {
        return new ModeDirect(this.operande);
    }

    /**
     * Représente le mode d'adressage sous forme de chaîne.
     * Pour le mode direct, il n'y a pas de symbole spécifique.
     *
     * @return Une chaîne vide
     */
    @Override
    public String toString() {
        return "";
    }
}
