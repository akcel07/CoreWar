package coeur.instruction;

import coeur.coreware.*;
import coeur.adressage.*;

public class CMP extends Instruction {
    public CMP(int operandeA, int operandeB, ModeAdressage modeA, ModeAdressage modeB, int origineProgramme) {
        super(operandeA, operandeB, modeA, modeB, origineProgramme);
    }
    @Override
    public Instruction clone() {
        return new CMP(this.operandeA, this.operandeB, this.modeA, this.modeB, this.getOrigineProgramme());
    }

    @Override
    public int execute(Memoire memoire, int adresse, ProgrammeRedCode programme) {
        int adresseCible1 = modeA.adresseCible(memoire, adresse, operandeA);
        int adresseCible2 = modeB.adresseCible(memoire, adresse, operandeB);

        int valeur1 = memoire.lire(adresseCible1).getOperandeA();
        int valeur2 = memoire.lire(adresseCible2).getOperandeA();

        if (valeur1 == valeur2) {
            return adresse + 2;
        } else {
            return adresse + 1;
        }
    }
}