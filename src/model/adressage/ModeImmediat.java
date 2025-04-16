package model.adressage;

import model.coeur.Memoire;



public class ModeImmediat implements ModeAdressage {
    private int operande;

    public ModeImmediat(int operand) {
        this.operande=operand;
    }

    @Override
    public int adresseCible(Memoire memoire , int adresse , int operande){
        return this.operande ;
    }

    @Override
    public ModeAdressage clone() {
        return new ModeImmediat(this.operande);
    }

    @Override
    public String toString() {
        return "#";
    }


}
