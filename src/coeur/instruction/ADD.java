package coeur.instruction;

import coeur.coreware.*;
import coeur.adressage.*;

public class ADD extends Instruction {
    public ADD(int operandeA, int operandeB, ModeAdressage modeA, ModeAdressage modeB, int origineProgramme) {
        super(operandeA, operandeB, modeA, modeB, origineProgramme);
    }
    @Override
    public Instruction clone() {
        return new ADD(this.operandeA, this.operandeB, this.modeA.clone(), this.modeB.clone(), this.getOrigineProgramme());
    }

    @Override
    public int execute(Memoire memoire, int adresse, ProgrammeRedCode programme) {
        int adresseCibleA = modeA.adresseCible(memoire, adresse, operandeA);
        int adresseCibleB = modeB.adresseCible(memoire, adresse, operandeB);

        Instruction cible = memoire.lire(adresseCibleB);

        if (modeA instanceof ModeImmediat) {
            // Cas 1 : Ajouter valeur immédiate à operandeB
            int nouveauB = cible.getOperandeB() + operandeA;
            cible.setOperandeB(nouveauB);
        } else {
            // Cas 2 : Ajouter A.A et A.B aux deux champs de B
            Instruction source = memoire.lire(adresseCibleA);
            int nouveauA = cible.getOperandeA() + source.getOperandeA();
            int nouveauB = cible.getOperandeB() + source.getOperandeB();
            cible.setOperandeA(nouveauA);
            cible.setOperandeB(nouveauB);
        }

        // Important : reposer l'instruction modifiée dans la mémoire
        cible.setOrigineProgramme(this.origineProgramme); // pour conserver la couleur
        if (cible instanceof DAT) {
            ((DAT) cible).setParDefaut(false); // si c'était un DAT par défaut, le rendre actif
        }

        memoire.ecrire(adresseCibleB, cible);

        return adresse + 1;
    }
}