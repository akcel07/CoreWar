package model.adressage;

import model.coeur.Memoire;
import model.instruction.Instruction;


public class PreDecrement implements ModeAdressage {
    private int operande;

    public PreDecrement(String operande) {
        super();
        this.operande = Integer.parseInt(operande);
    }

   
    public void initialiserOperande(String operande) {
        this.operande = Integer.parseInt(operande);
    }
   

@Override
public int adresseCible(Memoire memoire, int adresse, int operande) {
    int taille = memoire.getTaille();
    int cible = (adresse + operande + taille) % taille;

    Instruction inst = memoire.lire(cible).clone();

    // Préserver explicitement l'origine du programme original
    int origineOriginale = memoire.lire(adresse).getOrigineProgramme();
    inst.setOrigineProgramme(origineOriginale);

    int valeurDecremente = inst.getOperandeB() - 1;
    inst.setOperandeB(valeurDecremente);
    memoire.ecrire(cible, inst);

    return (adresse + valeurDecremente + taille) % taille;
}


    @Override
    public ModeAdressage clone() {
        return new PreDecrement(String.valueOf(this.operande));
    }



    @Override
    public String toString() {
        return "<";
    }
    
}