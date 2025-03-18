package coeur.instruction;
import coeur.adressage.*;
import coeur.coreware.*;
import coeur.instruction.*;

public abstract class Instruction {
    protected int operandeA;
    protected int operandeB ;
    protected ModeAdressage modeA;
    protected ModeAdressage modeB;
    private int origineProgramme; // 1 ou 2 selon le programme
    //Pour l'affichage sur le CMD 
    private boolean hasTwoOperands;

    public Instruction(int operandeA, int operandeB, ModeAdressage modeA, ModeAdressage modeB) {
        this.operandeA = operandeA;
        this.operandeB = operandeB;
        this.modeA = modeA;
        this.modeB = modeB;
        //Pour l'affichage sur le CMD 
        hasTwoOperands = true;
    }

    public Instruction(int operandeA, ModeAdressage modeA) {
        this.operandeA = operandeA;
        this.modeA = modeA;
        hasTwoOperands = false;
    }
    
    // Getters
    public int getOperandeA() {
        return operandeA;
    }

    public ModeAdressage getModeA(){
        return this.modeA;
    }

    public ModeAdressage getModeB(){
        return this.modeB;
    }
    public int getOperandeB() {
        return operandeB;
    }

    public int execute (Memoire memoire,int adresse ,ProgrammeRedCode programme){
        return 10;
    }


    // Méthode pour savoir quel constructeur a été utilisé
    //Pour l'affichage sur le CMD 
    public boolean hasSecondOperand() {
        return hasTwoOperands;
    }

    public int getOrigineProgramme() {
    return origineProgramme;
    }       

    public void setOrigineProgramme(int origineProgramme) {
        this.origineProgramme = origineProgramme;
    }
}


