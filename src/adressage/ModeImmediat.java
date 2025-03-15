package adressage;
import coreware.*;
import instruction.*;
//import coreware.Memoire;

public class ModeImmediat implements ModeAdressage {
    private int operande;

     public ModeImmediat(int operande) {
        super();
        this.operande = operande;
    }

    @Override
    public int adresseCible(Memoire memoire , int adresse , int operande){
        return operande ;
    }


}
