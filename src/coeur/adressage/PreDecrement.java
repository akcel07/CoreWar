package coeur.adressage;

import coeur.coreware.*;
import coeur.instruction.*;
//import coreware.Memoire;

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
    public int adresseCible(Memoire memoire , int adresse , int operande){
        int cible = adresse+operande-1;
        System.out.println("aloooooooooo");
        if (memoire.lire(cible) instanceof DAT){
            Instruction inst = memoire.lire(cible);
            int valeurStocker = inst.getOperandeA();
            return valeurStocker ;
        }
        else {
                throw new IllegalArgumentException("Format d'instruction invalide : ");
            }
    }
}