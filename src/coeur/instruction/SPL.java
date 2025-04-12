package coeur.instruction;

import coeur.coreware.*;
import coeur.adressage.*;

public class SPL extends Instruction {
    private int spawnTarget;
    public SPL(int operandeA, int operandeB, ModeAdressage modeA, ModeAdressage modeB, int origineProgramme) {
        super(operandeA, operandeB, modeA, modeB, origineProgramme);
    }

    @Override
    public Instruction clone() {
        return new SPL(this.operandeA, this.operandeB, this.modeA.clone(), this.modeB.clone(), this.origineProgramme);
    }
    @Override
    public int execute(Memoire memoire, int adresse, ProgrammeRedCode programme) {
        int adresseCible1 = modeA.adresseCible(memoire, adresse, operandeA);
        this.spawnTarget = adresseCible1;
        return -8001;
    }

    public int getSpawnTarget() {
        return spawnTarget;
    }
}

