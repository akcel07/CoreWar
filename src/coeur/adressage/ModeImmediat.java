package coeur.adressage;

import coeur.coreware.*;
import coeur.instruction.*;
//import coreware.Memoire;

public class ModeImmediat implements ModeAdressage {
    private int operand;

    public ModeImmediat(int operand) {
        this.operand=operand;
    }

    @Override
    public int adresseCible(Memoire memoire , int adresse , int operande){
        return operande ;
    }


}
