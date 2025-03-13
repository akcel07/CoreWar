package instruction;

import coreware.*;
import adressage.*;

public class MOV extends Instruction {
    public MOV(int operandeA, int operandeB, ModeAdressage modeA, ModeAdressage modeB) {
        super(operandeA, operandeB, modeA, modeB);
    }
    
    @Override
    public int execute(Memoire memoire, int adresse){
        return 50;
    }
    /*@Override
    public boolean executer(Mars mars, int adresse) {
        int adresseEffA = modeA.obtenirAdresseEffective(adresse, operandeA, mars.getMemoire());
        int adresseEffB = modeB.obtenirAdresseEffective(adresse, operandeB, mars.getMemoire());

        if (adresseEffA < 0 || adresseEffB < 0 || adresseEffA >= mars.getMemoire().getTaille() || adresseEffB >= mars.getMemoire().getTaille()) {
            throw new IllegalArgumentException("Adresse invalide pour MOV.");
        }

        mars.getMemoire().ecrire(adresseEffB, mars.getMemoire().lire(adresseEffA));
        return true;
    }*/
}
