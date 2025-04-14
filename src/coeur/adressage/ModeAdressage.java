package coeur.adressage;

import coeur.coreware.*;


public interface  ModeAdressage {

    public int adresseCible(Memoire memoire ,int adresse, int operande );

    ModeAdressage clone(); 


    @Override
    public abstract String toString();


}
