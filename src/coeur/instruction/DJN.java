package coeur.instruction;

import coeur.coreware.*;
import coeur.adressage.*;

public class DJN extends Instruction {
    public DJN(int operandeA, int operandeB, ModeAdressage modeA, ModeAdressage modeB, int origineProgramme) {
        super(operandeA, operandeB, modeA, modeB, origineProgramme);
    }
    @Override
    public Instruction clone() {
        return new DJN(this.operandeA, this.operandeB, this.modeA, this.modeB, this.getOrigineProgramme());
    }

    @Override
    public int execute(Memoire memoire, int adresse, ProgrammeRedCode programme) {
        int adresseSuivante = super.modeA.adresseCible(memoire, adresse, operandeA);
        int adresseCible2 = super.modeB.adresseCible(memoire, adresse, operandeB) - 1;

        Instruction inst1 = memoire.lire(adresseCible2);

    if (inst1 instanceof DAT) {
            if (((DAT) inst1).getValeur() == 0) {
                return adresseSuivante;
            } else {
                return adresse + 1;  
            }
        } else {
            throw new IllegalArgumentException("Erreur : DJN attend une instruction DAT à l'adresse " + adresseCible2);
        }
    }
}
