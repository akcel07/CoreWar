package coeur.instruction;

import coeur.coreware.*;
import coeur.adressage.*;

public class MOV extends Instruction {
    public MOV(int operandeA, int operandeB, ModeAdressage modeA, ModeAdressage modeB, int origineProgramme) {
        super(operandeA, operandeB, modeA, modeB, origineProgramme);
    }
    @Override
public Instruction clone() {
    return new MOV(this.operandeA, this.operandeB, this.modeA.clone(), this.modeB.clone(), this.origineProgramme);
}


@Override
public int execute(Memoire memoire, int adresse, ProgrammeRedCode programme) {
    int adresseCible1 = modeA.adresseCible(memoire, adresse, this.operandeA);
    int adresseDepot = modeB.adresseCible(memoire, adresse, this.operandeB);

    if (modeA instanceof ModeImmediat) {
        Instruction instB = memoire.lire(adresseDepot);
        if (instB instanceof DAT) {
            ((DAT) instB).setParDefaut(false); // enlever le gris
        }
        instB.setOperandeB(operandeA);
        instB.setOrigineProgramme(this.origineProgramme);
        memoire.ecrire(adresseDepot, instB);
    } else {
        Instruction instructionACopier = memoire.lire(adresseCible1).clone();

        // 🔒 Protection : on ne change pas l'origine sauf si DAT par défaut
        if (instructionACopier instanceof DAT && ((DAT) instructionACopier).estParDefaut()) {
            instructionACopier.setOrigineProgramme(this.origineProgramme);
            ((DAT) instructionACopier).setParDefaut(false); // enlever le gris aussi
        }

        memoire.ecrire(adresseDepot, instructionACopier);
    }

    return adresse + 1;
}


}
