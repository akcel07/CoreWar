package model.instruction;

import model.coeur.Memoire;
import model.coeur.ProgrammeRedCode;
import model.adressage.*;

public class CMP extends Instruction {
    public CMP(int operandeA, int operandeB, ModeAdressage modeA, ModeAdressage modeB, int origineProgramme) {
        super(operandeA, operandeB, modeA, modeB, origineProgramme);
        if(modeB instanceof ModeImmediat){
            setCorrecte(false);
            System.out.println("Le mode IMMEDIAT n'est pas autorisé pour l'opérande B dans CMP.");
        }
    }
    @Override
    public Instruction clone() {
        return new CMP(this.operandeA, this.operandeB, this.modeA.clone(), this.modeB.clone(), this.getOrigineProgramme());
    }

    @Override
    public int execute(Memoire memoire, int adresse, ProgrammeRedCode programme) {
        boolean sontEgaux;

        if (modeA instanceof ModeImmediat) {
            // Cas 1 : comparaison valeur immédiate vs champ B de l'instruction pointée par B
            int adresseB = modeB.adresseCible(memoire, adresse, operandeB);
            Instruction instrB = memoire.lire(adresseB);
            sontEgaux = (this.operandeA == instrB.getOperandeB());
        } else {
            // Cas 2 : comparaison de deux instructions entières
            int adresseA = modeA.adresseCible(memoire, adresse, operandeA);
            int adresseB = modeB.adresseCible(memoire, adresse, operandeB);
            Instruction instrA = memoire.lire(adresseA);
            Instruction instrB = memoire.lire(adresseB);
            sontEgaux = instrA.equals(instrB);
        }

        if (sontEgaux) {
            // Sauter l'instruction suivante
            return (adresse + 2) % memoire.getTaille();
        } else {
            // Continuer normalement
            return (adresse + 1) % memoire.getTaille();
        }
    }
}