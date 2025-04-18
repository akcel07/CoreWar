package model.adressage;

import model.coeur.Memoire;

/**
 * Implémentation du mode d'adressage immédiat dans le langage RedCode.
 * 
 * En mode immédiat, l'opérande est interprété comme une valeur constante
 * et non comme une adresse. Il est utilisé directement.
 */
public class ModeImmediat implements ModeAdressage {

    private int operande;

    /**
     * Constructeur du mode immédiat.
     *
     * @param operand Valeur immédiate à utiliser
     */
    public ModeImmediat(int operand) {
        this.operande = operand;
    }

    /**
     * Retourne la valeur immédiate telle quelle, sans calcul d'adresse.
     *
     * @param memoire Mémoire (ignorée ici)
     * @param adresse Adresse de l'instruction (ignorée ici)
     * @param operande Operande transmis (ignoré ici)
     * @return La valeur immédiate stockée dans cet objet
     */
    @Override
    public int adresseCible(Memoire memoire, int adresse, int operande) {
        return this.operande;
    }

    /**
     * Clone ce mode d'adressage immédiat.
     *
     * @return Une nouvelle instance identique de ModeImmediat
     */
    @Override
    public ModeAdressage clone() {
        return new ModeImmediat(this.operande);
    }

    /**
     * Représente le mode immédiat sous forme textuelle.
     *
     * @return Le caractère '#' indiquant le mode immédiat
     */
    @Override
    public String toString() {
        return "#";
    }
}
