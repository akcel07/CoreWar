package model.instruction;

import model.coeur.Memoire;
import model.coeur.ProgrammeRedCode;
import model.adressage.*;

public class ADD extends Instruction {
    public ADD(int operandeA, int operandeB, ModeAdressage modeA, ModeAdressage modeB, int origineProgramme) {
        super(operandeA, operandeB, modeA, modeB, origineProgramme);
        if(modeB instanceof ModeImmediat){
            setCorrecte(false);
            System.out.println("Le mode IMMEDIAT n'est pas autorisé pour l'opérande B dans ADD.");
        }
    }
    @Override
    public Instruction clone() {
        return new ADD(this.operandeA, this.operandeB, this.modeA.clone(), this.modeB.clone(), getOrigineProgramme());
    }



    
@Override
public int execute(Memoire memoire, int adresse, ProgrammeRedCode programme) {
 int adresseCibleA = modeA.adresseCible(memoire, adresse, operandeA);
 int adresseCibleB = modeB.adresseCible(memoire, adresse, operandeB);

 Instruction cible = memoire.lire(adresseCibleB);

 if (modeA instanceof ModeImmediat) {
 // Cas immédiat : ajouter la valeur immédiate à operandeB
 int nouveauB = cible.getOperandeB() + operandeA;
 cible.setOperandeB(nouveauB);
 } else {
 // Cas normal : Ajouter les deux opérandes de l'instruction source à la cible
 Instruction source = memoire.lire(adresseCibleA);
 int nouveauA = cible.getOperandeA() + source.getOperandeA();
 int nouveauB = cible.getOperandeB() + source.getOperandeB();
 cible.setOperandeA(nouveauA);
 cible.setOperandeB(nouveauB);
 }

 // \uD83D\uDD12 Corrigé : on ne change l'origine QUE si c'est un DAT par défaut
 if (cible instanceof DAT && ((DAT) cible).getOrigineProgramme()==0) {
 cible.setOrigineProgramme(this.origineProgramme);
 }

 // On repose l'instruction modifiée en mémoire sans toucher à l'origine autrement
 memoire.ecrire(adresseCibleB, cible);

 return adresse + 1;
}


}