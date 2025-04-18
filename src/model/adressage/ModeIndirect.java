package model.adressage;

import model.coeur.Memoire;
import model.instruction.Instruction;

/**
 * Implémentation du mode d'adressage indirect dans le langage RedCode.
 *
 * En mode indirect, l'opérande sert à désigner une adresse contenant une instruction
 * dont le champ B contient à son tour le décalage effectif à appliquer.
 */
public class ModeIndirect implements ModeAdressage {

    public int operande;

    /**
     * Constructeur du mode indirect à partir d'une chaîne.
     *
     * @param operande L'opérande à interpréter comme un entier
     */
    public ModeIndirect(String operande) {
        super();
        this.operande = Integer.parseInt(operande);
    }

    /**
     * Initialise ou modifie la valeur de l'opérande (utilisé par analyseur).
     *
     * @param operande Nouvelle valeur à affecter (sous forme de chaîne)
     */
    public void initialiserOperande(String operande) {
        this.operande = Integer.parseInt(operande);
    }

    /**
     * Calcule l'adresse cible en mode indirect.
     * L'adresse est déterminée comme : adresse de base + operande,
     * puis on lit le champ B de l'instruction à cette adresse, qu'on ajoute à l'adresse de base.
     *
     * @param memoire Mémoire du système
     * @param adresse Adresse de base de l'instruction
     * @param operande Décalage fourni dans le code source
     * @return Adresse effective ciblée en mémoire
     */
    @Override
    public int adresseCible(Memoire memoire, int adresse, int operande) {
        
        int cible = memoire.normaliserAdresse(adresse + operande);

        Instruction inst = memoire.lire(cible);
        int valeurStocker = inst.getOperandeB();
        return valeurStocker + adresse;
    }

    /**
     * Clone ce mode d'adressage indirect.
     *
     * @return Une nouvelle instance de ModeIndirect avec le même opérande
     */
    @Override
    public ModeAdressage clone() {
        return new ModeIndirect(String.valueOf(this.operande));
    }

    /**
     * Représente le mode indirect sous forme textuelle.
     *
     * @return Le caractère '@'
     */
    @Override
    public String toString() {
        return "@";
    }
}
