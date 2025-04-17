package model.instruction;

import model.coeur.Memoire;
import model.coeur.ProgrammeRedCode;
import model.adressage.*;

public class DAT extends Instruction {


    public DAT(int operandeA, int operandeB, ModeAdressage modeA, ModeAdressage modeB, int origineProgramme) {
        super(operandeA, operandeB, modeA, modeB, origineProgramme);
        if(modeA instanceof ModeDirect || modeA instanceof ModeIndirect || modeB instanceof ModeDirect || modeB instanceof ModeIndirect){
            setCorrecte(false);
            System.out.println("Les modes DIRECT et INDIRECT ne sont pas autorisés pour l'opérande A et l'opérande B dans l'instruction DAT.");
        }
        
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