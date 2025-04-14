package coeur.adressage;

import coeur.coreware.*;
import coeur.instruction.*;


public class ModeIndirect implements ModeAdressage {
    public int operande;

    public ModeIndirect(String operande) {
        super();
        this.operande = Integer.parseInt(operande);
    }

  

    public void initialiserOperande(String operande) {
        this.operande = Integer.parseInt(operande);
    }
    @Override
    public int adresseCible(Memoire memoire , int adresse , int operande){
            int cible = adresse+operande;
            Instruction inst = memoire.lire(cible);
            int valeurStocker = inst.getOperandeB();
            return valeurStocker+adresse;
    }

    public ModeAdressage clone() {
        return new ModeIndirect(String.valueOf(this.operande));
    }


    @Override
    public String toString() {
        return "@";
    }

}