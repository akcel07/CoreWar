package model.instruction;

import model.coeur.Memoire;
import model.coeur.ProgrammeRedCode;
import model.adressage.*;

/**
 * Représente l'instruction SUB (Subtract) du langage RedCode.
 * 
 * Cette instruction soustrait soit une valeur immédiate, soit les champs A et B
 * d'une instruction source à ceux d'une instruction cible.
 *
 * Le mode IMMEDIAT n'est pas autorisé pour l'opérande B.
 */
public class SUB extends Instruction {

    /**
     * Constructeur de l'instruction SUB.
     *
     * @param operandeA Valeur de l'opérande A (valeur à soustraire)
     * @param operandeB Valeur de l'opérande B (cible de la soustraction)
     * @param modeA Mode d'adressage pour l'opérande A
     * @param modeB Mode d'adressage pour l'opérande B
     * @param origineProgramme Numéro du programme d'origine
     */
    public SUB(int operandeA, int operandeB, ModeAdressage modeA, ModeAdressage modeB, int origineProgramme) {
        super(operandeA, operandeB, modeA, modeB, origineProgramme);
        if (modeB instanceof ModeImmediat) {
            setCorrecte(false);
            System.out.println("Le mode IMMEDIAT n'est pas autorisé pour l'opérande B dans SUB.");
        }
    }

    /**
     * Clone l'instruction SUB.
     *
     * @return Une nouvelle instance identique de SUB
     */
    @Override
    public Instruction clone() {
        return new SUB(this.operandeA, this.operandeB, this.modeA.clone(), this.modeB.clone(), origineProgramme);
    }

    /**
     * Exécute l'instruction SUB en mémoire.
     * Réalise une soustraction entre A et B selon les modes d'adressage.
     *
     * @param memoire Mémoire du système
     * @param adresse Adresse de l'instruction en cours d'exécution
     * @param programme Programme RedCode en cours
     * @return L'adresse de la prochaine instruction à exécuter
     */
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
        if (cible instanceof DAT && ((DAT) cible).getOrigineProgramme() == 0) {
            cible.setOrigineProgramme(this.origineProgramme);
        }

        memoire.ecrire(adresseCibleB, cible);

        return adresse + 1;
    }
}
