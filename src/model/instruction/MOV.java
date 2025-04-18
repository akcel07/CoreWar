package model.instruction;

import model.coeur.Memoire;
import model.coeur.ProgrammeRedCode;
import model.adressage.*;

/**
 * Représente l'instruction MOV (Move) du langage RedCode.
 *
 * Cette instruction copie une valeur ou une instruction complète
 * d'une adresse source (A) vers une adresse destination (B).
 *
 * Le mode IMMEDIAT est interdit pour l'opérande B.
 */
public class MOV extends Instruction {

    /**
     * Constructeur de l'instruction MOV.
     *
     * @param operandeA Valeur de l'opérande A (source)
     * @param operandeB Valeur de l'opérande B (destination)
     * @param modeA Mode d'adressage pour l'opérande A
     * @param modeB Mode d'adressage pour l'opérande B
     * @param origineProgramme Numéro du programme à l'origine de l'instruction
     */
    public MOV(int operandeA, int operandeB, ModeAdressage modeA, ModeAdressage modeB, int origineProgramme) {
        super(operandeA, operandeB, modeA, modeB, origineProgramme);
        if (modeB instanceof ModeImmediat) {
            setCorrecte(false);
            System.out.println("Le mode IMMEDIAT n'est pas autorisé pour l'opérande B dans MOV.");
        }
    }

    /**
     * Clone l'instruction MOV.
     *
     * @return Une copie exacte de l'instruction MOV
     */
    @Override
    public Instruction clone() {
        return new MOV(this.operandeA, this.operandeB, this.modeA.clone(), this.modeB.clone(), this.origineProgramme);
    }

    /**
     * Exécute l'instruction MOV.
     * Si le mode A est immédiat, copie uniquement la valeur dans le champ B de la cible.
     * Sinon, copie entièrement l'instruction source vers l'instruction cible.
     *
     * @param memoire Mémoire centrale du système
     * @param adresse Adresse actuelle de l'instruction
     * @param programme Programme exécutant cette instruction
     * @return L'adresse de la prochaine instruction à exécuter
     */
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
            if (instructionACopier instanceof DAT && ((DAT) instructionACopier).getOrigineProgramme() == 0) {
                instructionACopier.setOrigineProgramme(this.origineProgramme);
            }

            memoire.ecrire(adresseDepot, instructionACopier);
        }

        return adresse + 1;
    }
}
