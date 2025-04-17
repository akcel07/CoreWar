package model.instruction;

import model.coeur.Memoire;
import model.coeur.ProgrammeRedCode;
import model.adressage.*;

public class DJN extends Instruction {
    public DJN(int operandeA, int operandeB, ModeAdressage modeA, ModeAdressage modeB, int origineProgramme) {
        super(operandeA, operandeB, modeA, modeB, origineProgramme);
        if(modeA instanceof ModeImmediat){
            setCorrecte(false);
            System.out.println("Le mode IMMEDIAT n'est pas autorisé pour l'opérande B dans DJN.");
        }
    }
    @Override
    public Instruction clone() {
        return new DJN(this.operandeA, this.operandeB, this.modeA.clone(), this.modeB.clone(), getOrigineProgramme());
    }

    @Override
    public int execute(Memoire memoire, int adresse, ProgrammeRedCode programme) {
        int valeur;

        if (modeB instanceof ModeImmediat) {
            this.operandeB--;  // décrémentation locale
            valeur = this.operandeB;
        } else {
            int adresseB = modeB.adresseCible(memoire, adresse, operandeB);
            Instruction instrB = memoire.lire(adresseB);

            // Décrémenter son champ B
            int nouveauB = instrB.getOperandeB() - 1;
            instrB.setOperandeB(nouveauB);

            // Mise à jour de l’origine et affichage couleur
            instrB.setOrigineProgramme(this.origineProgramme);

            memoire.ecrire(adresseB, instrB); // Notifie les observateurs
            valeur = nouveauB;
        }

        if (valeur != 0) {
            int adresseA = modeA.adresseCible(memoire, adresse, operandeA);
            return adresseA; // saut vers A
        } else {
            return (adresse + 1) % memoire.getTaille(); // continue
        }
    }

}
