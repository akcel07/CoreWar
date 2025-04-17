package model.instruction;

import model.coeur.Memoire;
import model.coeur.ProgrammeRedCode;
import model.adressage.*;


import java.awt.Color;

public abstract class Instruction {
    protected int operandeA;
    protected int operandeB;
    protected ModeAdressage modeA;
    protected ModeAdressage modeB;
    protected int origineProgramme; // 1 ou 2 selon le programme
    public boolean correcte;
   

    // Constructeur pour les instructions avec 2 opérandes
    public Instruction(int operandeA, int operandeB, ModeAdressage modeA, ModeAdressage modeB, int origineProgramme) {
        this.operandeA = operandeA;
        this.operandeB = operandeB;
        this.modeA = modeA;
        this.modeB = modeB;
        this.origineProgramme = origineProgramme;
        this.correcte=true;
    }




    // Getters
    public int getOperandeA() {
        return this.operandeA;
    }

    public ModeAdressage getModeA(){
        return this.modeA;
    }

    public ModeAdressage getModeB(){
        return this.modeB;
    }

    public int getOperandeB() {
        return this.operandeB;
    }

    public boolean getCorrecte() {
        return this.correcte;
    }
    public void setCorrecte(boolean correcte) {
        this.correcte=correcte;
    }

    public void setOrigineProgramme(int origineProgramme) {
        this.origineProgramme = origineProgramme;
    }
    public int getOrigineProgramme(){
        return this.origineProgramme;
    }



    public int execute(Memoire memoire, int adresse, ProgrammeRedCode programme) {
        return 10;
    }

    public void setOperandeB(int valeur) {
        this.operandeB = valeur;
    }
    public void setOperandeA(int valeur) {
        this.operandeA = valeur;
    }
    public abstract Instruction clone();

    @Override
    public String toString() {
        return this.getClass().getSimpleName().toUpperCase()
            + " " + modeA + getOperandeA() + "  " + modeB + getOperandeB();
    }

    
}