package coeur.instruction;

import coeur.coreware.*;
import coeur.instruction.*;
import coeur.adressage.*;
public class MOV extends Instruction {
    public MOV(int operandeA, int operandeB, ModeAdressage modeA, ModeAdressage modeB) {
        super(operandeA, operandeB, modeA, modeB);
    }
    
@Override
    public int execute (Memoire memoire, int adresse , ProgrammeRedCode programme ){
        int adresseCible1 =super.modeA.adresseCible(memoire,adresse,operandeA);
        int adresseDepot =super.modeB.adresseCible(memoire,adresse,operandeB);

        if (super.modeA instanceof ModeImmediat) {
            Instruction instructionACopier = new DAT(operandeA, new ModeDirect(operandeA), true);
            memoire.ecrire(adresseDepot, instructionACopier);
        }else {
            Instruction instructionACopier = memoire.lire(adresseCible1);
            memoire.ecrire(adresseDepot , instructionACopier);
        }
        
        

        
        return adresse + 1;
    }
}
