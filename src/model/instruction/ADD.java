package model.instruction;

import model.coeur.Memoire;
import model.coeur.ProgrammeRedCode;
import model.adressage.*;

/**
 * Représente l'instruction ADD du langage RedCode.
 * 
 * L'instruction ADD ajoute les opérandes de l'instruction source à ceux de l'instruction cible.
 * Le mode immédiat est interdit pour l'opérande B.
 */
public class ADD extends Instruction {

    /**
     * Constructeur de l'instruction ADD.
     * 
     * @param operandeA Valeur de l'opérande A
     * @param operandeB Valeur de l'opérande B
     * @param modeA Mode d'adressage pour l'opérande A
     * @param modeB Mode d'adressage pour l'opérande B
     * @param origineProgramme Numéro du programme qui crée l'instruction
     */
    public ADD(int operandeA, int operandeB, ModeAdressage modeA, ModeAdressage modeB, int origineProgramme) {
        super(operandeA, operandeB, modeA, modeB, origineProgramme);
        if (modeB instanceof ModeImmediat) {
            setCorrecte(false);
            System.out.println("Le mode IMMEDIAT n'est pas autorisé pour l'opérande B dans ADD.");
        }
    }

    /**
     * Clone l'instruction ADD.
     * 
     * @return Une nouvelle instance identique à cette instruction
     */
    @Override
    public Instruction clone() {
        return new ADD(this.operandeA, this.operandeB, this.modeA.clone(), this.modeB.clone(), getOrigineProgramme());
    }

    /**
     * Exécute l'instruction ADD en mémoire.
     * 
     * @param memoire Mémoire du système
     * @param adresse Adresse actuelle de l'instruction
     * @param programme Programme exécutant l'instruction
     * @return L'adresse de la prochaine instruction à exécuter
     */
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

        // Ne change l'origine que si c'est un DAT par défaut
        if (cible instanceof DAT && ((DAT) cible).getOrigineProgramme() == 0) {
            cible.setOrigineProgramme(this.origineProgramme);
        }

        memoire.ecrire(adresseCibleB, cible);
        return adresse + 1;
    }
}
