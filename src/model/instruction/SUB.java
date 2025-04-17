package model.instruction;

import model.coeur.Memoire;
import model.coeur.ProgrammeRedCode;
import model.adressage.*;



public class SUB extends Instruction{
        public SUB(int operandeA, int operandeB, ModeAdressage modeA, ModeAdressage modeB, int origineProgramme) {
        super(operandeA, operandeB, modeA, modeB, origineProgramme);
        if(modeB instanceof ModeImmediat){
            setCorrecte(false);
            System.out.println("Le mode IMMEDIAT n'est pas autorisé pour l'opérande B dans SUB.");
        }
    }
    
    @Override
public Instruction clone() {
    return new SUB(this.operandeA, this.operandeB, this.modeA.clone(), this.modeB.clone(), origineProgramme);
}


@Override
public int execute(Memoire memoire, int adresse, ProgrammeRedCode programme) {
    int adresseCibleA = modeA.adresseCible(memoire, adresse, operandeA);
    int adresseCibleB = modeB.adresseCible(memoire, adresse, operandeB);

    Instruction cible = memoire.lire(adresseCibleB);

    if (modeA instanceof ModeImmediat) {
        // Cas 1 : A immédiat → B.B - A
        int nouveauB = cible.getOperandeB() - operandeA;
        cible.setOperandeB(nouveauB);
    } else {
        // Cas 2 : B = B - A (champ A et B)
        Instruction source = memoire.lire(adresseCibleA);
        int nouveauA = cible.getOperandeA() - source.getOperandeA();
        int nouveauB = cible.getOperandeB() - source.getOperandeB();
        cible.setOperandeA(nouveauA);
        cible.setOperandeB(nouveauB);
    }

    // Met à jour l'origine et la coloration si DAT
    if (cible instanceof DAT && ((DAT) cible).getOrigineProgramme()==0) {
        cible.setOrigineProgramme(this.origineProgramme);
        }
       

    memoire.ecrire(adresseCibleB, cible);

    return adresse + 1;
}

}
