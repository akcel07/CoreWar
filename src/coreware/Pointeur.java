package coreware ;

public class Pointeur {
    int adresse ;

    public Pointeur (int adresse){
        this.adresse=adresse;
    }

    public int getPointeur(){
        return this.adresse;
    }

    public void setPointeur(int adresse ){
        this.adresse = adresse;
    }

    public int incrementer (){
        return this.adresse++;
    }
    public int decrimenter (){
        return this.adresse--;
    }

    public int sauter(int saut){
        return this.adresse+saut;
    }
}