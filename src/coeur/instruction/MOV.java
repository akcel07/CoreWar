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

        ///System.out.println("adresseCible1 :" +adresseCible1);
        //System.out.println("adresseDepot :" +adresseDepot);

        if (modeA instanceof ModeImmediat) {
            Instruction instB = memoire.lire(adresseDepot);
            if (instB instanceof DAT) {
                ((DAT) instB).setParDefaut(false); // sinon affiché gris !
            }
            instB.setOperandeB(operandeA);
            instB.setOrigineProgramme(this.origineProgramme); 
            memoire.ecrire(adresseDepot, instB);
        } else {
            Instruction instructionACopier = memoire.lire(adresseCible1).clone();
            instructionACopier.setOrigineProgramme(this.origineProgramme);
            memoire.ecrire(adresseDepot, instructionACopier);
           
            
        }

        return adresse + 1;
    }

}
