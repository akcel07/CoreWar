package coeur.adressage;



import coeur.coreware.*;
import coeur.instruction.*;


public class PreDecrement implements ModeAdressage {
    private int operande;

    public PreDecrement(String operande) {
        super();
        this.operande = Integer.parseInt(operande);
    }

    /*@Override
    public int obtenirAdresseEffective(int adresse, int operande, Memoire memoire) {
        return memoire.lire(this.operande).getOperandeA();  
    }*/

    public void initialiserOperande(String operande) {
        this.operande = Integer.parseInt(operande);
    }
   

    @Override
    public int adresseCible(Memoire memoire, int adresse, int operande) {
        int taille = memoire.getTaille();
        int cible = (adresse + operande + taille) % taille;

        Instruction inst = memoire.lire(cible).clone();

        int valeurDecremente = inst.getOperandeB() - 1;
        inst.setOperandeB(valeurDecremente);
        memoire.ecrire(cible, inst);

        return (cible + valeurDecremente + taille) % taille;
    }





    @Override
    public ModeAdressage clone() {
        return new PreDecrement(String.valueOf(this.operande));
    }
    
}