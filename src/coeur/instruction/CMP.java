package coeur.instruction;

import coeur.coreware.*;
import coeur.instruction.*;
import coeur.adressage.*;

public class CMP extends Instruction {
    public CMP(int operandeA, int operandeB, ModeAdressage modeA,  ModeAdressage modeB) {
        super(operandeA,operandeB, modeA,  modeB);
    }
    @Override
    public int execute(Memoire memoire, int adresse, ProgrammeRedCode programme) {
        int adresseCible1 = super.modeA.adresseCible(memoire, adresse, operandeA);
        int adresseCible2 = super.modeB.adresseCible(memoire, adresse, operandeB);

        int valeur1 = memoire.lire(adresseCible1).getOperandeA();
        int valeur2 = memoire.lire(adresseCible2).getOperandeA();

        
        if (valeur1==valeur2) {
            return adresse+2;
        } else {
            return adresse+1 ;  
        }
    }
    
}
