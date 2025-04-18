package model.instruction;

import model.coeur.Memoire;
import model.coeur.ProgrammeRedCode;
import model.adressage.*;

/**
 * Représente l'instruction DJN (Decrement and Jump if Not zero) du langage RedCode.
 * 
 * Cette instruction décrémente la valeur de l'opérande B (ou son champ B si indirect),
 * puis effectue un saut vers l'adresse A si le résultat est différent de zéro.
 * 
 * Le mode IMMEDIAT est interdit pour l'opérande A.
 */
public class DJN extends Instruction {

    /**
     * Constructeur de l'instruction DJN.
     *
     * @param operandeA Valeur de l'opérande A (cible du saut)
     * @param operandeB Valeur de l'opérande B (valeur à décrémenter)
     * @param modeA Mode d'adressage de l'opérande A
     * @param modeB Mode d'adressage de l'opérande B
     * @param origineProgramme Numéro du programme qui a généré l'instruction
     */
    public DJN(int operandeA, int operandeB, ModeAdressage modeA, ModeAdressage modeB, int origineProgramme) {
        super(operandeA, operandeB, modeA, modeB, origineProgramme);
        if (modeA instanceof ModeImmediat) {
            setCorrecte(false);
            System.out.println("Le mode IMMEDIAT n'est pas autorisé pour l'opérande B dans DJN.");
        }
    }

    /**
     * Clone l'instruction DJN.
     *
     * @return Une nouvelle instance identique de cette instruction
     */
    @Override
    public Instruction clone() {
        return new DJN(this.operandeA, this.operandeB, this.modeA.clone(), this.modeB.clone(), getOrigineProgramme());
    }

    /**
     * Exécute l'instruction DJN en mémoire.
     * Décrémente l'opérande B ou son champ B, et saute vers A si le résultat est non nul.
     *
     * @param memoire Mémoire du système
     * @param adresse Adresse actuelle de l'instruction
     * @param programme Programme exécutant cette instruction
     * @return Adresse de la prochaine instruction à exécuter
     */
    @Override
    public int execute(Memoire memoire, int adresse, ProgrammeRedCode programme) {
        int valeur;

        if (modeB instanceof ModeImmediat) {
            this.operandeB--;  // décrémentation locale
            valeur = this.operandeB;
        } else {
            int adresseB = modeB.adresseCible(memoire, adresse, operandeB);
            Instruction instrB = memoire.lire(adresseB);

            // Décrémenter son champ B
            int nouveauB = instrB.getOperandeB() - 1;
            instrB.setOperandeB(nouveauB);

            // Mise à jour de l’origine
            instrB.setOrigineProgramme(this.origineProgramme);

            memoire.ecrire(adresseB, instrB);
            valeur = nouveauB;
        }

        if (valeur != 0) {
            int adresseA = modeA.adresseCible(memoire, adresse, operandeA);
            return adresseA; // saut vers A
        } else {
            return (adresse + 1) % memoire.getTaille(); // exécution normale
        }
    }
}
