package model.instruction;

import model.coeur.Memoire;
import model.coeur.ProgrammeRedCode;
import model.adressage.*;

/**
 * Représente l'instruction JMZ (Jump if Zero) du langage RedCode.
 *
 * Cette instruction saute vers l'adresse A si le champ B de l'instruction
 * pointée par B est égal à 0. Sinon, elle continue à l'instruction suivante.
 *
 * Le mode IMMEDIAT est interdit pour l'opérande A.
 */
public class JMZ extends Instruction {

    /**
     * Constructeur de l'instruction JMZ.
     *
     * @param operandeA Valeur de l'opérande A (adresse de saut)
     * @param operandeB Valeur de l'opérande B (instruction à tester)
     * @param modeA Mode d'adressage de l'opérande A
     * @param modeB Mode d'adressage de l'opérande B
     * @param origineProgramme Numéro du programme d'origine
     */
    public JMZ(int operandeA, int operandeB, ModeAdressage modeA, ModeAdressage modeB, int origineProgramme) {
        super(operandeA, operandeB, modeA, modeB, origineProgramme);
        if (modeA instanceof ModeImmediat) {
            setCorrecte(false);
            System.out.println("Le mode IMMEDIAT n'est pas autorisé pour l'opérande B dans JMZ.");
        }
    }

    /**
     * Clone l'instruction JMZ.
     *
     * @return Une nouvelle instance identique de cette instruction
     */
    @Override
    public Instruction clone() {
        return new JMZ(this.operandeA, this.operandeB, this.modeA.clone(), this.modeB.clone(), this.getOrigineProgramme());
    }

    /**
     * Exécute l'instruction JMZ.
     * Si le champ B de l'instruction ciblée par B vaut 0, saute à A.
     * Sinon, continue l'exécution normale.
     *
     * @param memoire Mémoire centrale
     * @param adresse Adresse actuelle de l'instruction
     * @param programme Programme RedCode en cours
     * @return Adresse de la prochaine instruction à exécuter
     */
    @Override
    public int execute(Memoire memoire, int adresse, ProgrammeRedCode programme) {
        // On récupère l’adresse réelle pointée par l’opérande B
        int adresseB = modeB.adresseCible(memoire, adresse, operandeB);
        Instruction instructionB = memoire.lire(adresseB);

        // Si le champ B de l’instruction trouvée vaut 0
        if (instructionB.getOperandeB() == 0) {
            // On saute à l’adresse pointée par l’opérande A
            int adresseA = modeA.adresseCible(memoire, adresse, operandeA);
            return adresseA;
        } else {
            // Sinon, on continue l’exécution normale
            return (adresse + 1) % memoire.getTaille();
        }
    }
}
