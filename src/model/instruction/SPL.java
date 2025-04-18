package model.instruction;

import model.coeur.Memoire;
import model.coeur.ProgrammeRedCode;
import model.adressage.*;

/**
 * Représente l'instruction SPL (Split) du langage RedCode.
 *
 * Cette instruction crée un nouveau processus qui commencera à exécuter
 * l'instruction suivante (adresse + 1), tandis que le processus courant
 * saute à l'adresse A.
 *
 * Le mode IMMEDIAT est interdit pour l'opérande A.
 */
public class SPL extends Instruction {

    /**
     * Constructeur de l'instruction SPL.
     *
     * @param operandeA Valeur de l'opérande A (adresse de saut du processus courant)
     * @param operandeB Valeur de l'opérande B (non utilisé ici)
     * @param modeA Mode d'adressage de l'opérande A
     * @param modeB Mode d'adressage de l'opérande B
     * @param origineProgramme Numéro du programme à l'origine de l'instruction
     */
    public SPL(int operandeA, int operandeB, ModeAdressage modeA, ModeAdressage modeB, int origineProgramme) {
        super(operandeA, operandeB, modeA, modeB, origineProgramme);
        if (modeA instanceof ModeImmediat) {
            setCorrecte(false);
            System.out.println("Le mode IMMEDIAT n'est pas autorisé pour l'opérande B dans SPL.");
        }
    }

    /**
     * Clone l'instruction SPL.
     *
     * @return Une nouvelle instance identique de cette instruction
     */
    @Override
    public Instruction clone() {
        return new SPL(this.operandeA, this.operandeB, this.modeA.clone(), this.modeB.clone(), super.origineProgramme);
    }

    /**
     * Exécute l'instruction SPL.
     * Ajoute un nouveau processus pointant vers l'adresse suivante (adresse + 1),
     * et saute à l'adresse A pour le processus actuel.
     *
     * @param memoire Mémoire du système
     * @param adresse Adresse actuelle de l'instruction
     * @param programme Programme exécutant cette instruction
     * @return Adresse vers laquelle le processus courant doit sauter (adresse A)
     */
    @Override
    public int execute(Memoire memoire, int adresse, ProgrammeRedCode programme) {
        int adresseCible1 = modeA.adresseCible(memoire, adresse, operandeA);

        if (programme.fileAttente.taille() < 100000) {  // Supposons une limite de 1000
            programme.fileAttente.ajouter(adresse + 1);
        } else {
            System.out.println("Impossible d'ajouter un processus, la file d'attente est pleine.");
        }
        return adresseCible1;
    }
}
