package instruction;

import coreware.*;
import adressage.*;

public class DAT extends Instruction {
    public DAT(int operandeA, ModeAdressage modeA) {
        super(operandeA, modeA);
    }


    @Override
    public boolean executer(Mars mars, int adresse) {
        mars.getExecuteur().terminerProcessusCourant();
        return true;
    }

    public int getValeur() {
        return operandeA;
    }

    public void setValeur(int valeur) {
        this.operandeA = valeur;
    }
}
