package adressage;
import coreware.*;
import instruction.*;


public class ModeDirect implements ModeAdressage {
    private int operande;

    public ModeDirect(int operande) {
        this.operande = operande;
    }

    /*@Override
    public int obtenirAdresseEffective(int adresse, int operande) {
        return this.operande;
    }*/


    @Override
    public int adresseCible(Memoire memoire , int adresse , int operande){
        return adresse+operande ;
    }
}
