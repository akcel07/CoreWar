package model.instruction;

import model.coeur.Memoire;
import model.coeur.ProgrammeRedCode;
import model.adressage.*;

/**
 * Classe abstraite représentant une instruction RedCode.
 *
 * Chaque instruction possède :
 * 
 *   Deux opérandes (A et B)</li>
 *   Deux modes d'adressage associés (modeA, modeB)</li>
 *   Une origine (numéro du programme l'ayant générée)</li>
 *   Un indicateur de validité (correcte)</li>
 * 
 * 
 * Elle doit être étendue par des classes concrètes (MOV, ADD, etc.).
 */
public abstract class Instruction {
    protected int operandeA;
    protected int operandeB;
    protected ModeAdressage modeA;
    protected ModeAdressage modeB;
    protected int origineProgramme; // 1 ou 2 selon le programme
    public boolean correcte;
    public static final int TERMINER = -999999;

    /**
     * Constructeur pour les instructions avec 2 opérandes.
     *
     * @param operandeA Valeur de l'opérande A
     * @param operandeB Valeur de l'opérande B
     * @param modeA Mode d'adressage pour l'opérande A
     * @param modeB Mode d'adressage pour l'opérande B
     * @param origineProgramme Numéro du programme à l'origine de l'instruction
     */
    public Instruction(int operandeA, int operandeB, ModeAdressage modeA, ModeAdressage modeB, int origineProgramme) {
        this.operandeA = operandeA;
        this.operandeB = operandeB;
        this.modeA = modeA;
        this.modeB = modeB;
        this.origineProgramme = origineProgramme;
        this.correcte = true;
    }

    /**
     * @return Valeur de l'opérande A
     */
    public int getOperandeA() {
        return this.operandeA;
    }

    /**
     * @return Mode d'adressage de l'opérande A
     */
    public ModeAdressage getModeA() {
        return this.modeA;
    }

    /**
     * @return Mode d'adressage de l'opérande B
     */
    public ModeAdressage getModeB() {
        return this.modeB;
    }

    /**
     * @return Valeur de l'opérande B
     */
    public int getOperandeB() {
        return this.operandeB;
    }

    /**
     * @return true si l'instruction est correcte, false sinon
     */
    public boolean getCorrecte() {
        return this.correcte;
    }

    /**
     * Définit si l'instruction est correcte.
     *
     * @param correcte true si l'instruction est correcte
     */
    public void setCorrecte(boolean correcte) {
        this.correcte = correcte;
    }

    /**
     * Définit le programme d'origine de l'instruction.
     *
     * @param origineProgramme Numéro du programme d'origine
     */
    public void setOrigineProgramme(int origineProgramme) {
        this.origineProgramme = origineProgramme;
    }

    /**
     * @return Numéro du programme ayant généré l'instruction
     */
    public int getOrigineProgramme() {
        return this.origineProgramme;
    }

    /**
     * Méthode d'exécution de l'instruction. Doit être redéfinie par les sous-classes.
     *
     * @param memoire Mémoire dans laquelle l'instruction s'exécute
     * @param adresse Adresse actuelle de l'instruction
     * @param programme Programme exécutant cette instruction
     * @return L'adresse de la prochaine instruction, ou -8000 si le programme est terminé
     */
    public int execute(Memoire memoire, int adresse, ProgrammeRedCode programme) {
        return 10;
    }

    /**
     * Définit la valeur de l'opérande B.
     *
     * @param valeur Nouvelle valeur pour B
     */
    public void setOperandeB(int valeur) {
        this.operandeB = valeur;
    }

    /**
     * Définit la valeur de l'opérande A.
     *
     * @param valeur Nouvelle valeur pour A
     */
    public void setOperandeA(int valeur) {
        this.operandeA = valeur;
    }

    /**
     * Clone l'instruction.
     *
     * @return Une copie de l'instruction
     */
    public abstract Instruction clone();

    /**
     * Retourne une représentation textuelle de l'instruction.
     *
     * @return Chaîne représentant l'instruction et ses opérandes
     */
    @Override
    public String toString() {
        return this.getClass().getSimpleName().toUpperCase()
            + "  " + modeA + getOperandeA() + "  " + modeB + getOperandeB();
    }
}
