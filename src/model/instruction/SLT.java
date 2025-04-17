package model.instruction;

import model.coeur.Memoire;
import model.coeur.ProgrammeRedCode;
import model.adressage.*;

public class SLT extends Instruction {
    public SLT(int operandeA, int operandeB, ModeAdressage modeA, ModeAdressage modeB, int origineProgramme) {
        super(operandeA, operandeB, modeA, modeB, origineProgramme);
                if(modeB instanceof ModeImmediat){
            setCorrecte(false);
            System.out.println("Le mode IMMEDIAT n'est pas autorisé pour l'opérande B dans SLT.");
        }
    }
    @Override
    public Instruction clone() {
        return new SLT(this.operandeA, this.operandeB, this.modeA.clone(), this.modeB.clone(), getOrigineProgramme());
    }

    @Override
    public int execute(Memoire memoire, int adresse, ProgrammeRedCode programme) {
        int valeurA, valeurB;

        // Récupération de la valeur de A
        if (modeA instanceof ModeImmediat) {
            valeurA = operandeA;
        } else {
            int adresseA = modeA.adresseCible(memoire, adresse, operandeA);
            valeurA = memoire.lire(adresseA).getOperandeB();
        }

        // Récupération de la valeur de B
        int adresseB = modeB.adresseCible(memoire, adresse, operandeB);
        valeurB = memoire.lire(adresseB).getOperandeB();

        if (valeurA < valeurB) {
            return (adresse + 2) % memoire.getTaille(); // Sauter l'instruction suivante
        } else {
            return (adresse + 1) % memoire.getTaille(); // Continuer normalement
        }
    }
}