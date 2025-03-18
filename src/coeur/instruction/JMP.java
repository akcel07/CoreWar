package coeur.instruction;

import coeur.coreware.*;
import coeur.instruction.*;
import coeur.adressage.*;
public class JMP extends Instruction {
    public JMP(int operandeA, ModeAdressage modeA) {
        super(operandeA, modeA);
    }
    
    @Override
    public int execute(Memoire memoire, int adresse , ProgrammeRedCode programme){
        int adresseSuivante = super.modeA.adresseCible(memoire , adresse , operandeA);
        return adresseSuivante;
    }

}
