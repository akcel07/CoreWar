package coeur.instruction;

import coeur.coreware.*;
import coeur.adressage.*;

public class SPL extends Instruction {
    public SPL(int operandeA, ModeAdressage modeA, int origineProgramme) {
        super(operandeA, modeA, origineProgramme);
    }
    @Override
    public Instruction clone() {
        return new SPL(this.operandeA, this.modeA, this.getOrigineProgramme());
    }
    @Override
    public int execute(Memoire memoire, int adresse, ProgrammeRedCode programme) {
        int adresseCible1 = modeA.adresseCible(memoire, adresse, operandeA);

        if (programme.fileAttente.taille() < 1000) {  // Supposons une limite de 1000
            programme.fileAttente.ajouter(adresseCible1);
        } else {
            System.out.println("Impossible d'ajouter un processus, la file d'attente est pleine.");
        }
        return adresse + 1;
    }
}