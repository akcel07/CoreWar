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
        int cible = adresse + operande;
    
        Instruction inst = memoire.lire(cible);
        if (inst == null) {
            throw new IllegalArgumentException("Aucune instruction à l'adresse " + cible);
        }
    
        // Décrément local du champ B (sans modifier l'instruction en mémoire)
        int valeurDecremente = inst.getOperandeB() - 1;
    
        return cible + valeurDecremente;
    }
    }