package model.instruction;

import model.coeur.Memoire;
import model.coeur.ProgrammeRedCode;
import model.adressage.*;

public class DAT extends Instruction {


    public DAT(int operandeA, int operandeB, ModeAdressage modeA, ModeAdressage modeB, int origineProgramme) {
        super(operandeA, operandeB, modeA, modeB, origineProgramme);
        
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


    @Override
    public int execute(Memoire memoire, int adresse, ProgrammeRedCode programme) {
        return -8000;
    }
}