package adressage;
import coreware.*;
import instruction.*;
//import coreware.Memoire;

public class ModeIndirect implements ModeAdressage {
    private int operande;

    public ModeIndirect(String operande) {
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
        int cible = adresse+operande;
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
