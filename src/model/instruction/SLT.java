package model.instruction;

import model.coeur.Memoire;
import model.coeur.ProgrammeRedCode;
import model.adressage.*;

/**
 * Représente l'instruction SLT (Skip if Less Than) du langage RedCode.
 *
 * Cette instruction compare la valeur de l'opérande A à celle de l'opérande B.
 * Si A est strictement inférieur à B, l'instruction suivante est sautée.
 *
 * Le mode IMMEDIAT est interdit pour l'opérande B.
 */
public class SLT extends Instruction {

    /**
     * Constructeur de l'instruction SLT.
     *
     * @param operandeA Valeur de l'opérande A
     * @param operandeB Valeur de l'opérande B
     * @param modeA Mode d'adressage de l'opérande A
     * @param modeB Mode d'adressage de l'opérande B
     * @param origineProgramme Numéro du programme ayant généré cette instruction
     */
    public SLT(int operandeA, int operandeB, ModeAdressage modeA, ModeAdressage modeB, int origineProgramme) {
        super(operandeA, operandeB, modeA, modeB, origineProgramme);
        if (modeB instanceof ModeImmediat) {
            setCorrecte(false);
            System.out.println("Le mode IMMEDIAT n'est pas autorisé pour l'opérande B dans SLT.");
        }
    }

    /**
     * Clone l'instruction SLT.
     *
     * @return Une nouvelle instance identique de cette instruction
     */
    @Override
    public Instruction clone() {
        return new SLT(this.operandeA, this.operandeB, this.modeA.clone(), this.modeB.clone(), getOrigineProgramme());
    }

    /**
     * Exécute l'instruction SLT.
     * Si la valeur de A est strictement inférieure à celle de B, saute l'instruction suivante.
     * Sinon, continue l'exécution normalement.
     *
     * @param memoire Mémoire centrale du système
     * @param adresse Adresse actuelle de l'instruction
     * @param programme Programme exécutant cette instruction
     * @return Adresse de la prochaine instruction à exécuter
     */
    @Override
    public int execute(Memoire memoire, int adresse, ProgrammeRedCode programme) {
        int valeurA, valeurB;

        // Récupération de la valeur de A
        if (modeA instanceof ModeImmediat) {
            valeurA = operandeA;
        } else {
            int adresseA = modeA.adresseCible(memoire, adresse, operandeA);
            valeurA = memoire.lire(adresseA).getOperandeB();
        }

        // Récupération de la valeur de B
        int adresseB = modeB.adresseCible(memoire, adresse, operandeB);
        valeurB = memoire.lire(adresseB).getOperandeB();

        if (valeurA < valeurB) {
            return (adresse + 2) % memoire.getTaille(); // Sauter l'instruction suivante
        } else {
            return (adresse + 1) % memoire.getTaille(); // Continuer normalement
        }
    }
}
