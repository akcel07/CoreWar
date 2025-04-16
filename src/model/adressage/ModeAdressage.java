package model.adressage;

import model.coeur.Memoire;


public interface  ModeAdressage {

    public int adresseCible(Memoire memoire ,int adresse, int operande );

    ModeAdressage clone(); 


    @Override
    public abstract String toString();


}
