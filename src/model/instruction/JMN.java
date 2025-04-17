package model.instruction;

import model.coeur.Memoire;
import model.coeur.ProgrammeRedCode;
import model.adressage.*;

public class JMN extends Instruction {
    public JMN(int operandeA, int operandeB, ModeAdressage modeA, ModeAdressage modeB, int origineProgramme) {
        super(operandeA, operandeB, modeA, modeB, origineProgramme);
        if(modeA instanceof ModeImmediat){
            setCorrecte(false);
            System.out.println("Le mode IMMEDIAT n'est pas autorisé pour l'opérande B dans JMN.");
        }
    }
    @Override
    public Instruction clone() {
        return new JMN(this.operandeA, this.operandeB, this.modeA.clone(), this.modeB.clone(), this.getOrigineProgramme());
    }

    @Override
    public int execute(Memoire memoire, int adresse, ProgrammeRedCode programme) {
        int adresseB = modeB.adresseCible(memoire, adresse, operandeB);
        Instruction instructionB = memoire.lire(adresseB);

        // Si le champ B de l'instruction pointée n'est PAS zéro
        if (instructionB.getOperandeB() != 0) {
            int adresseA = modeA.adresseCible(memoire, adresse, operandeA);
            return adresseA;
        } else {
            return (adresse + 1) % memoire.getTaille();
        }
    }
}