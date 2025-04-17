package model.adressage;

import model.coeur.Memoire;



public class ModeDirect implements ModeAdressage {
    private int operande;




    public ModeDirect(int operande) {
        this.operande = operande;
    }



    @Override
    public int adresseCible(Memoire memoire , int adresse , int operande){
        return adresse+operande ;
    }


    @Override
    public ModeAdressage clone() {
        return new ModeDirect(this.operande);
    }


    @Override
    public String toString() {
        return "";
    }

}
