package coeur.instruction;

import coeur.coreware.*;
import coeur.instruction.*;
import coeur.adressage.*;
public class SPL extends Instruction{
        public SPL(int operandeA,  ModeAdressage modeA) {
        super(operandeA, modeA);
    }
    
    

    @Override
    public int execute (Memoire memoire, int adresse , ProgrammeRedCode programme){
        int adresseCible1 =super.modeA.adresseCible(memoire,adresse,operandeA);

        programme.fileAttente.ajouter(adresseCible1);

        return adresse + 1;
    }
}

