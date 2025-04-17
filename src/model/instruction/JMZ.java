package model.instruction;

import model.coeur.Memoire;
import model.coeur.ProgrammeRedCode;
import model.adressage.*;

public class JMZ extends Instruction {
    public JMZ(int operandeA, int operandeB, ModeAdressage modeA, ModeAdressage modeB, int origineProgramme) {
        super(operandeA, operandeB, modeA, modeB, origineProgramme);
                if(modeA instanceof ModeImmediat){
            setCorrecte(false);
            System.out.println("Le mode IMMEDIAT n'est pas autorisé pour l'opérande B dans JMZ.");
        }
    }
    @Override
    public Instruction clone() {
        return new JMZ(this.operandeA, this.operandeB, this.modeA.clone(), this.modeB.clone(), this.getOrigineProgramme());
    }
    @Override
    public int execute(Memoire memoire, int adresse, ProgrammeRedCode programme) {
        // On récupère l’adresse réelle pointée par l’opérande B
        int adresseB = modeB.adresseCible(memoire, adresse, operandeB);
        Instruction instructionB = memoire.lire(adresseB);

        // Si le champ B de l’instruction trouvée vaut 0
        if (instructionB.getOperandeB() == 0) {
            // On saute à l’adresse pointée par l’opérande A
            int adresseA = modeA.adresseCible(memoire, adresse, operandeA);
            return adresseA;
        } else {
            // Sinon, on continue l’exécution normale
            return (adresse + 1) % memoire.getTaille();
        }
    }
}