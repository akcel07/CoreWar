package coeur.instruction;

import coeur.coreware.*;
import coeur.adressage.*;

public class JMP extends Instruction {
    public JMP(int operandeA, ModeAdressage modeA, int origineProgramme) {
        super(operandeA, modeA, origineProgramme);
    }
    @Override
    public Instruction clone() {
        return new JMP(this.operandeA, this.modeA, this.getOrigineProgramme());
    }
    @Override
    public int execute(Memoire memoire, int adresse, ProgrammeRedCode programme) {
        int adresseSuivante = modeA.adresseCible(memoire, adresse, operandeA);
        return adresseSuivante;
    }
}