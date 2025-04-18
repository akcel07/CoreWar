package model.instruction;

import model.coeur.Memoire;
import model.coeur.ProgrammeRedCode;
import model.adressage.*;

/**
 * Représente l'instruction JMN (Jump if Not Zero) du langage RedCode.
 * 
 * Si le champ B de l'instruction pointée par l'opérande B n’est pas nul,
 * l'exécution saute à l'adresse spécifiée par l'opérande A. Sinon, elle continue normalement.
 * 
 * Le mode immédiat n'est pas autorisé pour l'opérande A.
 */
public class JMN extends Instruction {

    /**
     * Constructeur de l'instruction JMN.
     *
     * @param operandeA Valeur de l'opérande A (adresse cible en cas de saut)
     * @param operandeB Valeur de l'opérande B (instruction à tester)
     * @param modeA Mode d'adressage de l'opérande A
     * @param modeB Mode d'adressage de l'opérande B
     * @param origineProgramme Identifiant du programme d'origine
     */
    public JMN(int operandeA, int operandeB, ModeAdressage modeA, ModeAdressage modeB, int origineProgramme) {
        super(operandeA, operandeB, modeA, modeB, origineProgramme);
        if (modeA instanceof ModeImmediat) {
            setCorrecte(false);
            System.out.println("Le mode IMMEDIAT n'est pas autorisé pour l'opérande B dans JMN.");
        }
    }

    /**
     * Clone l'instruction JMN.
     *
     * @return Une nouvelle instance identique de JMN
     */
    @Override
    public Instruction clone() {
        return new JMN(this.operandeA, this.operandeB, this.modeA.clone(), this.modeB.clone(), this.getOrigineProgramme());
    }

    /**
     * Exécute l'instruction JMN en mémoire.
     * Si le champ B de l'instruction pointée par B n'est pas nul, saute à A.
     * Sinon, passe à l'instruction suivante.
     *
     * @param memoire Mémoire centrale du CoreWar
     * @param adresse Adresse actuelle de l'instruction en cours
     * @param programme Programme RedCode en cours d’exécution
     * @return L'adresse de la prochaine instruction à exécuter
     */
    @Override
    public int execute(Memoire memoire, int adresse, ProgrammeRedCode programme) {
        int adresseB = modeB.adresseCible(memoire, adresse, operandeB);
        Instruction instructionB = memoire.lire(adresseB);

        // Si le champ B de l'instruction pointée n'est PAS zéro
        if (instructionB.getOperandeB() != 0) {
            int adresseA = modeA.adresseCible(memoire, adresse, operandeA);
            return adresseA;
        } else {
            return (adresse + 1) % memoire.getTaille();
        }
    }
}
