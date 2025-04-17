package model.instruction;

import model.coeur.Memoire;
import model.coeur.ProgrammeRedCode;
import model.adressage.*;

public class SPL extends Instruction {
    public SPL(int operandeA, int operandeB, ModeAdressage modeA, ModeAdressage modeB, int origineProgramme) {
        super(operandeA, operandeB, modeA, modeB, origineProgramme);
        if(modeA instanceof ModeImmediat){
            setCorrecte(false);
            System.out.println("Le mode IMMEDIAT n'est pas autorisé pour l'opérande B dans SPL.");
        }
    }

    @Override
    public Instruction clone() {
        return new SPL(this.operandeA, this.operandeB, this.modeA.clone(), this.modeB.clone(), super.origineProgramme);
    }
    @Override
    public int execute(Memoire memoire, int adresse, ProgrammeRedCode programme) {
        int adresseCible1 = modeA.adresseCible(memoire, adresse, operandeA);

        if (programme.fileAttente.taille() < 100000) {  // Supposons une limite de 1000
            programme.fileAttente.ajouter(adresse+1);
        } else {
            System.out.println("Impossible d'ajouter un processus, la file d'attente est pleine.");
        }
        return adresseCible1;
    }
}