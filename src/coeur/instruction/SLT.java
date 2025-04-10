package coeur.instruction;

import coeur.coreware.*;
import coeur.adressage.*;

public class SLT extends Instruction {
    public SLT(int operandeA, int operandeB, ModeAdressage modeA, ModeAdressage modeB, int origineProgramme) {
        super(operandeA, operandeB, modeA, modeB, origineProgramme);
    }
    @Override
    public Instruction clone() {
        return new SLT(this.operandeA, this.operandeB, this.modeA, this.modeB, this.getOrigineProgramme());
    }

    @Override
    public int execute(Memoire memoire, int adresse, ProgrammeRedCode programme) {
        int adresseSuivante = modeA.adresseCible(memoire, adresse, operandeA);
        int adresseCible2 = modeB.adresseCible(memoire, adresse, operandeB) - 1;

        Instruction inst1 = memoire.lire(adresseCible2);

        if (inst1 instanceof DAT) {
            if (((DAT) inst1).getValeur() != 0) {
                return adresseSuivante;
            } else {
                return adresse + 1;
            }
        } else {
            throw new IllegalArgumentException("Erreur : SLT attend une instruction DAT à l'adresse " + adresseCible2);
        }
    }
}