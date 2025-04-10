package coeur.instruction;

import coeur.coreware.*;

import coeur.adressage.*;

public class DAT extends Instruction {
    private boolean parDefaut; // Indicateur pour différencier les DAT initiaux

    public DAT(int operandeA, ModeAdressage modeA, int origineProgramme) {
        super(operandeA, modeA, origineProgramme);
        this.parDefaut = false; // Par défaut, un DAT appartient à un programme
    }

    // Constructeur spécial pour la mémoire initiale
    public DAT(int operandeA, ModeAdressage modeA, boolean parDefaut, int origineProgramme) {
        super(operandeA, modeA, origineProgramme);
        this.parDefaut = parDefaut;
    }
    @Override
public Instruction clone() {
    return new DAT(this.operandeA, this.modeA, this.estParDefaut(), this.origineProgramme);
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

    @Override
    public int execute(Memoire memoire, int adresse, ProgrammeRedCode programme) {
        return -8000;
    }
}