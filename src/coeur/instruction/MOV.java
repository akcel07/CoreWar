package coeur.instruction;

import coeur.coreware.*;
import coeur.adressage.*;

public class MOV extends Instruction {
    public MOV(int operandeA, int operandeB, ModeAdressage modeA, ModeAdressage modeB, int origineProgramme) {
        super(operandeA, operandeB, modeA, modeB, origineProgramme);
    }

    @Override
    public int execute(Memoire memoire, int adresse, ProgrammeRedCode programme) {
        int adresseCible1 = modeA.adresseCible(memoire, adresse, operandeA);
        int adresseDepot = modeB.adresseCible(memoire, adresse, operandeB);

        if (modeA instanceof ModeImmediat) {
            Instruction instructionACopier = new DAT(operandeA, new ModeDirect(operandeA), getOrigineProgramme());
            memoire.ecrire(adresseDepot, instructionACopier);
        } else {
            Instruction instructionACopier = memoire.lire(adresseCible1);
            memoire.ecrire(adresseDepot, instructionACopier);
        }

        return adresse + 1;
    }
}