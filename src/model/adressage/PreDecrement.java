package model.adressage;

import model.coeur.Memoire;
import model.instruction.Instruction;

/**
 * Implémentation du mode d'adressage en pré-décrément dans le langage RedCode.
 *
 * Ce mode diminue d'abord le champ B de l'instruction cible,
 * puis effectue un accès mémoire à l'adresse résultante.
 */
public class PreDecrement implements ModeAdressage {

    private int operande;

    /**
     * Constructeur du mode PreDecrement à partir d'une chaîne.
     *
     * @param operande Valeur de l'opérande sous forme textuelle
     */
    public PreDecrement(String operande) {
        super();
        this.operande = Integer.parseInt(operande);
    }

    /**
     * Permet d'initialiser ou de modifier dynamiquement l'opérande.
     *
     * @param operande Nouvelle valeur de l'opérande
     */
    public void initialiserOperande(String operande) {
        this.operande = Integer.parseInt(operande);
    }

    /**
     * Calcule l'adresse cible en mode pré-décrément.
     * L'instruction à l'adresse (adresse + operande) est clonée,
     * son champ B est décrémenté, puis réécrit en mémoire.
     * L'adresse de retour est alors (adresse + nouveau B).
     *
     * @param memoire Mémoire du système
     * @param adresse Adresse de base de l'instruction
     * @param operande Décalage initial
     * @return Adresse effective à utiliser après pré-décrément
     */
    @Override
    public int adresseCible(Memoire memoire, int adresse, int operande) {
        int taille = memoire.getTaille();
        int cible = (adresse + operande + taille) % taille;

        Instruction inst = memoire.lire(cible).clone();

        // Préserver explicitement l'origine du programme original
        int origineOriginale = memoire.lire(adresse).getOrigineProgramme();
        inst.setOrigineProgramme(origineOriginale);

        int valeurDecremente = inst.getOperandeB() - 1;
        inst.setOperandeB(valeurDecremente);
        memoire.ecrire(cible, inst);

        return (adresse + valeurDecremente + taille) % taille;
    }

    /**
     * Clone le mode d'adressage PreDecrement.
     *
     * @return Une nouvelle instance de PreDecrement avec les mêmes paramètres
     */
    @Override
    public ModeAdressage clone() {
        return new PreDecrement(String.valueOf(this.operande));
    }

    /**
     * Représente ce mode d'adressage sous forme textuelle.
     *
     * @return Le caractère '<' représentant le pré-décrément
     */
    @Override
    public String toString() {
        return "<";
    }
}
