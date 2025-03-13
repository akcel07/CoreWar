package instruction;

import coreware.*;
import adressage.*;

public class JMP extends Instruction {
    public JMP(int operandeA, ModeAdressage modeA) {
        super(operandeA, modeA);
    }
    
    @Override
    public int execute(Memoire memoire, int adresse){
        return super.operandeA + adresse;
    }
    /*@Override
    public boolean executer(Mars mars, int adresse) {
        int adresseEffA = modeA.obtenirAdresseEffective(adresse, operandeA, mars.getMemoire());
        
        if (adresseEffA < 0 || adresseEffA >= mars.getMemoire().getTaille()) {
            throw new IllegalArgumentException("Adresse de saut invalide : " + adresseEffA);
        }
        
        mars.getExecuteur().sauterA(adresseEffA);
        return true;
    }*/
}
