package model.instruction;

import model.coeur.Memoire;
import model.coeur.ProgrammeRedCode;
import model.adressage.*;

/**
 * Représente l'instruction DAT (data) du langage RedCode.
 * 
 * Cette instruction provoque la terminaison immédiate du processus en cours.
 * Elle est utilisée pour représenter des données ou des zones de mémoire mortes.
 * 
 * Les modes DIRECT et INDIRECT sont interdits pour les deux opérandes.
 */
public class DAT extends Instruction {

    /**
     * Constructeur de l'instruction DAT.
     *
     * @param operandeA Valeur de l'opérande A (souvent utilisé pour stocker une valeur)
     * @param operandeB Valeur de l'opérande B
     * @param modeA Mode d'adressage de l'opérande A
     * @param modeB Mode d'adressage de l'opérande B
     * @param origineProgramme Numéro du programme qui déclare cette instruction
     */
    public DAT(int operandeA, int operandeB, ModeAdressage modeA, ModeAdressage modeB, int origineProgramme) {
        super(operandeA, operandeB, modeA, modeB, origineProgramme);
        if (modeA instanceof ModeDirect || modeA instanceof ModeIndirect || modeB instanceof ModeDirect || modeB instanceof ModeIndirect) {
            setCorrecte(false);
            System.out.println("Les modes DIRECT et INDIRECT ne sont pas autorisés pour l'opérande A et l'opérande B dans l'instruction DAT.");
        }
    }

    /**
     * Clone l'instruction DAT.
     *
     * @return Une nouvelle instance identique de DAT
     */
    @Override
    public Instruction clone() {
        return new DAT(this.operandeA, this.operandeB, this.modeA.clone(), this.modeB.clone(), this.origineProgramme);
    }

    /**
     * Retourne la valeur contenue dans l'opérande A (souvent utilisé comme donnée).
     *
     * @return Valeur de l'opérande A
     */
    public int getValeur() {
        return operandeA;
    }

    /**
     * Définit une nouvelle valeur pour l'opérande A.
     *
     * @param valeur Valeur à stocker
     */
    public void setValeur(int valeur) {
        this.operandeA = valeur;
    }

    /**
     * Exécute l'instruction DAT. Elle termine immédiatement le processus.
     *
     * @param memoire Mémoire dans laquelle l'instruction est exécutée
     * @param adresse Adresse de l'instruction
     * @param programme Programme RedCode en cours d'exécution
     * @return Toujours TERMINER pour signaler la fin du processus
     */
    @Override
    
    public int execute(Memoire memoire, int adresse, ProgrammeRedCode programme) {
        return Instruction.TERMINER;
    }

}
