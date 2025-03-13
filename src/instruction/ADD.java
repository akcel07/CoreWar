package instruction;

import coreware.*;
import adressage.*;

public class ADD extends Instruction {
    public ADD(int operandeA, int operandeB, ModeAdressage modeA, ModeAdressage modeB) {
        super(operandeA, operandeB, modeA, modeB);
    }
    

    @Override
    public int execute (Memoire memoire, int adresse ){
        return 10;
    }
   /* @Override
    public boolean executer(Mars mars, int adresse) {
        Memoire memoire = mars.getMemoire();
        int adresseEffA = modeA.obtenirAdresseEffective(adresse, operandeA, memoire);
        int adresseEffB = modeB.obtenirAdresseEffective(adresse, operandeB, memoire);
        
        Instruction instrA = memoire.lire(adresseEffA);
        Instruction instrB = memoire.lire(adresseEffB);
        
        // Vérification si les deux instructions sont bien des instances de DAT
        if (instrA instanceof DAT && instrB instanceof DAT) {
            int nouvelleValeur = ((DAT) instrB).getValeur() + ((DAT) instrA).getValeur();
            ((DAT) instrB).setValeur(nouvelleValeur);
        } else {
            return false; // Les instructions ne sont pas des DAT, donc l'addition échoue
        }
        return true;
    }*/
}
