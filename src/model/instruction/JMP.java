package model.instruction;

import model.coeur.Memoire;
import model.coeur.ProgrammeRedCode;
import model.adressage.*;

/**
 * Représente l'instruction JMP (Jump) du langage RedCode.
 * 
 * Cette instruction provoque un saut inconditionnel vers l'adresse spécifiée par l'opérande A.
 * 
 * Le mode immédiat est interdit pour l'opérande A.
 */
public class JMP extends Instruction {

    /**
     * Constructeur de l'instruction JMP.
     *
     * @param operandeA Valeur de l'opérande A (adresse de saut)
     * @param operandeB Valeur de l'opérande B (ignorée)
     * @param modeA Mode d'adressage de l'opérande A
     * @param modeB Mode d'adressage de l'opérande B
     * @param origineProgramme Identifiant du programme d'origine
     */
    public JMP(int operandeA, int operandeB, ModeAdressage modeA, ModeAdressage modeB, int origineProgramme) {
        super(operandeA, operandeB, modeA, modeB, origineProgramme);
        if (modeA instanceof ModeImmediat) {
            setCorrecte(false);
            System.out.println("Le mode IMMEDIAT n'est pas autorisé pour l'opérande B dans JMP.");
        }
    }

    /**
     * Clone l'instruction JMP.
     *
     * @return Une nouvelle instance identique de cette instruction
     */
    @Override
    public Instruction clone() {
        return new JMP(this.operandeA, this.operandeB, this.modeA.clone(), this.modeB.clone(), super.origineProgramme);
    }

    /**
     * Exécute l'instruction JMP.
     * Effectue un saut vers l'adresse spécifiée par l'opérande A.
     *
     * @param memoire Mémoire du système
     * @param adresse Adresse actuelle de l'instruction
     * @param programme Programme exécutant cette instruction
     * @return L'adresse de saut définie par l'opérande A
     */
    @Override
    public int execute(Memoire memoire, int adresse, ProgrammeRedCode programme) {
        int adresseSuivante = modeA.adresseCible(memoire, adresse, operandeA);
        memoire.lire(adresseSuivante).setOrigineProgramme(super.origineProgramme);
        return adresseSuivante;
    }
}
