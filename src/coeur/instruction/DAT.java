package coeur.instruction;

import coeur.coreware.*;

import coeur.adressage.*;

public class DAT extends Instruction {
    private boolean parDefaut; // Indique si l'instruction est une cellule vide initiale

    public DAT(int operandeA, int operandeB, ModeAdressage modeA, ModeAdressage modeB, int origineProgramme) {
        super(operandeA, operandeB, modeA, modeB, origineProgramme);
        this.parDefaut = false;
    }

    // Constructeur pour initialiser une case mémoire "vide"
    public DAT(int operandeA, int operandeB, ModeAdressage modeA, ModeAdressage modeB, boolean parDefaut,int origineProgramme) {
        super(operandeA, operandeB, modeA, modeB, origineProgramme);
        this.parDefaut = parDefaut;
    }

    @Override
    public Instruction clone() {
        return new DAT(this.operandeA, this.operandeB, this.modeA.clone(), this.modeB.clone(), this.origineProgramme);
    }

    public int getValeur() {
        return operandeA;
    }

    public void setValeur(int valeur) {
        this.operandeA = valeur;
    }

    public boolean estParDefaut() {
        return parDefaut;
    }

    public void setParDefaut(boolean parDefaut) {
        this.parDefaut = parDefaut;
    }


    @Override
    public int execute(Memoire memoire, int adresse, ProgrammeRedCode programme) {
        return -8000;
    }
}