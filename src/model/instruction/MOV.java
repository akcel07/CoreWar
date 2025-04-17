package model.instruction;

import model.coeur.Memoire;
import model.coeur.ProgrammeRedCode;
import model.adressage.*;

public class MOV extends Instruction {
    public MOV(int operandeA, int operandeB, ModeAdressage modeA, ModeAdressage modeB, int origineProgramme) {
        super(operandeA, operandeB, modeA, modeB, origineProgramme);
        if(modeB instanceof ModeImmediat){
            setCorrecte(false);
            System.out.println("Le mode IMMEDIAT n'est pas autorisé pour l'opérande B dans MOV.");
        }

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
     
        instB.setOperandeB(operandeA);
        instB.setOrigineProgramme(this.origineProgramme);
        memoire.ecrire(adresseDepot, instB);
    } else {
        Instruction instructionACopier = memoire.lire(adresseCible1).clone();

        // 🔒 Protection : on ne change pas l'origine sauf si DAT par défaut
        if (instructionACopier instanceof DAT && ((DAT) instructionACopier).getOrigineProgramme()==0) {
            instructionACopier.setOrigineProgramme(this.origineProgramme);

        }

        memoire.ecrire(adresseDepot, instructionACopier);
    }

    return adresse + 1;
}


}
