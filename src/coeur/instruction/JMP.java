package coeur.instruction;

import coeur.coreware.*;
import coeur.adressage.*;

public class JMP extends Instruction {
    public JMP(int operandeA, int operandeB, ModeAdressage modeA, ModeAdressage modeB, int origineProgramme) {
        super(operandeA, operandeB, modeA, modeB, origineProgramme);
    }

    @Override
    public Instruction clone() {
        return new JMP(this.operandeA, this.operandeB, this.modeA.clone(), this.modeB.clone(), this.getOrigineProgramme());
    }

    
    @Override
    public int execute(Memoire memoire, int adresse, ProgrammeRedCode programme) {
        int adresseSuivante = modeA.adresseCible(memoire, adresse, operandeA);
        return adresseSuivante;
    }
}