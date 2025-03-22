package coeur.instruction;

import coeur.coreware.*;
import coeur.instruction.*;
import coeur.adressage.*;
public class SUB extends Instruction{
        public SUB(int operandeA, int operandeB, ModeAdressage modeA, ModeAdressage modeB, int origineProgramme) {
        super(operandeA, operandeB, modeA, modeB, origineProgramme);
    }
    
    

    @Override
     public int execute (Memoire memoire, int adresse , ProgrammeRedCode programme){
        int adresseCible1 =super.modeA.adresseCible(memoire,adresse,operandeA);
        int adresseCible2 =super.modeB.adresseCible(memoire,adresse,operandeB);

        System.out.println("adresse 1 :"+adresseCible1);
        System.out.println("adresse 2:"+adresseCible2);

        int valeur2 = memoire.lire(adresseCible2).getOperandeA();
        int soustraction ;

        if (super.modeA instanceof ModeImmediat) {
             soustraction = adresseCible1-valeur2;
        }else {
            int valeur1 = memoire.lire(adresseCible1).getOperandeA();
             soustraction = valeur1-valeur2;
        }

        Instruction inst = new DAT(soustraction, new ModeDirect(soustraction),false, getOrigineProgramme());
        memoire.ecrire(adresseCible2 , inst);
        return adresse + 1;
    }
}
