package model.instruction;

import model.coeur.Memoire;
import model.coeur.ProgrammeRedCode;
import model.adressage.*;

/**
 * Représente l'instruction CMP (compare) du langage RedCode.
 *
 * Cette instruction compare soit une valeur immédiate avec une instruction en mémoire,
 * soit deux instructions entières en mémoire. Si les deux éléments comparés sont égaux,
 * l'instruction suivante est sautée.
 *
 * Le mode immédiat n'est pas autorisé pour l'opérande B.
 */
public class CMP extends Instruction {

    /**
     * Constructeur de l'instruction CMP.
     *
     * @param operandeA Valeur de l'opérande A
     * @param operandeB Valeur de l'opérande B
     * @param modeA Mode d'adressage de l'opérande A
     * @param modeB Mode d'adressage de l'opérande B
     * @param origineProgramme Numéro du programme ayant généré cette instruction
     */
    public CMP(int operandeA, int operandeB, ModeAdressage modeA, ModeAdressage modeB, int origineProgramme) {
        super(operandeA, operandeB, modeA, modeB, origineProgramme);
        if (modeB instanceof ModeImmediat) {
            setCorrecte(false);
            System.out.println("Le mode IMMEDIAT n'est pas autorisé pour l'opérande B dans CMP.");
        }
    }

    /**
     * Clone l'instruction CMP.
     *
     * @return Une nouvelle instance identique à cette instruction
     */
    @Override
    public Instruction clone() {
        return new CMP(this.operandeA, this.operandeB, this.modeA.clone(), this.modeB.clone(), this.getOrigineProgramme());
    }

    /**
     * Exécute l'instruction CMP en mémoire.
     * 
     * Si la condition de comparaison est vraie, saute l'instruction suivante.
     * Sinon, continue l'exécution normalement.
     *
     * @param memoire La mémoire dans laquelle l'instruction est exécutée
     * @param adresse L'adresse actuelle de l'instruction
     * @param programme Le programme RedCode exécutant cette instruction
     * @return L'adresse de la prochaine instruction à exécuter
     */
    @Override
    public int execute(Memoire memoire, int adresse, ProgrammeRedCode programme) {
        boolean sontEgaux;

        if (modeA instanceof ModeImmediat) {
            // Cas 1 : comparaison immédiate avec champ B de l'instruction à l'adresse B
            int adresseB = modeB.adresseCible(memoire, adresse, operandeB);
            Instruction instrB = memoire.lire(adresseB);
            sontEgaux = (this.operandeA == instrB.getOperandeB());
        } else {
            // Cas 2 : comparaison complète entre deux instructions en mémoire
            int adresseA = modeA.adresseCible(memoire, adresse, operandeA);
            int adresseB = modeB.adresseCible(memoire, adresse, operandeB);
            Instruction instrA = memoire.lire(adresseA);
            Instruction instrB = memoire.lire(adresseB);
            sontEgaux = instrA.equals(instrB);
        }

        if (sontEgaux) {
            return (adresse + 2) % memoire.getTaille(); // Saut de l'instruction suivante
        } else {
            return (adresse + 1) % memoire.getTaille(); // Exécution continue
        }
    }
}
