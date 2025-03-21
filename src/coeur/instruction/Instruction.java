package coeur.instruction;
import coeur.adressage.*;
import coeur.coreware.*;
import coeur.instruction.*;

import java.awt.Color;

public abstract class Instruction {
    protected int operandeA;
    protected int operandeB;
    protected ModeAdressage modeA;
    protected ModeAdressage modeB;
    private int origineProgramme; // 1 ou 2 selon le programme
    private Color couleur; // Couleur associée à l'instruction
    private boolean hasTwoOperands; // Pour l'affichage CMD

    // Constructeur pour les instructions avec 2 opérandes
    public Instruction(int operandeA, int operandeB, ModeAdressage modeA, ModeAdressage modeB) {
        this.operandeA = operandeA;
        this.operandeB = operandeB;
        this.modeA = modeA;
        this.modeB = modeB;
        this.origineProgramme = origineProgramme;
        this.couleur = (origineProgramme == 1) ? Color.RED : Color.BLUE; // Définir la couleur
        this.hasTwoOperands = true;
    }

    // Constructeur pour les instructions avec 1 seul opérande
    public Instruction(int operandeA, ModeAdressage modeA) {
        this.operandeA = operandeA;
        this.modeA = modeA;
        this.origineProgramme = origineProgramme;
        this.couleur = (origineProgramme == 1) ? Color.RED : Color.BLUE; // Définir la couleur
        this.hasTwoOperands = false;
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

    public Color getCouleur() {
        return couleur;
    }

    public boolean hasSecondOperand() {
        return hasTwoOperands;
    }

    public void setOrigineProgramme(int origineProgramme) {
        this.origineProgramme = origineProgramme;
        this.couleur = (origineProgramme == 1) ? Color.RED : Color.BLUE; // Mettre à jour la couleur si besoin
    }

    public void setCouleur(Color couleur) {
        this.couleur = couleur;
    }



    public int execute (Memoire memoire,int adresse ,ProgrammeRedCode programme){
        return 10;
    }


    // Méthode pour savoir quel constructeur a été utilisé
    //Pour l'affichage sur le CMD 
    


}