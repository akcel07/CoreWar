package coeur.instruction;

import coeur.coreware.*;
import coeur.instruction.*;
import coeur.adressage.*;

public class DAT extends Instruction {
    private boolean parDefaut; // Indicateur pour différencier les DAT initiaux

    public DAT(int operandeA, ModeAdressage modeA) {
        super(operandeA, modeA);
        this.parDefaut = false; // Par défaut, un DAT appartient à un programme
    }

    // Constructeur spécial pour la mémoire initiale
    public DAT(int operandeA, ModeAdressage modeA, boolean parDefaut) {
        super(operandeA, modeA);
        this.parDefaut = parDefaut;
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
    public int execute(Memoire memoire, int adresse , ProgrammeRedCode programme){
        Instruction inst = memoire.lire(adresse);
        return -1;
    }
}
