package coeur.instruction;

import coeur.coreware.*;
import coeur.adressage.*;

public class ADD extends Instruction {
    public ADD(int operandeA, int operandeB, ModeAdressage modeA, ModeAdressage modeB, int origineProgramme) {
        super(operandeA, operandeB, modeA, modeB, origineProgramme);
    }
    @Override
    public Instruction clone() {
        return new ADD(this.operandeA, this.operandeB, this.modeA, this.modeB, this.getOrigineProgramme());
    }

    @Override
    public int execute(Memoire memoire, int adresse, ProgrammeRedCode programme) {
        int adresseCible1 = modeA.adresseCible(memoire, adresse, operandeA);
        int adresseCible2 = modeB.adresseCible(memoire, adresse, operandeB);

        //System.out.println("adresse 1 :" + adresseCible1);
        //System.out.println("adresse 2:" + adresseCible2);
        Instruction instB = memoire.lire(adresseCible2);
        if (modeA instanceof ModeImmediat) {
            // Cas 1 : A est immédiat → on ajoute A à B.B
            int nouveauOperandeB = instB.getOperandeB() + operandeA;
            instB.setOperandeB(nouveauOperandeB);
        } else {
            // Cas 2 : A est une instruction → additionner les champs A et B
            Instruction instA = memoire.lire(adresseCible1);


            //int nouveauA = instB.getOperandeA() + instA.getOperandeA();
            int nouveauB = instB.getOperandeB() + instA.getOperandeB();
            

            //instB.setOperandeA(nouveauA);
            instB.setOperandeB(nouveauB);
        }

        memoire.ecrire(adresseCible2, instB);

     


        return adresse + 1;
    }
}