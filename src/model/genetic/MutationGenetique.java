package model.genetic;

import model.coeur.*;
import model.instruction.*;
import model.adressage.*;
import java.util.*;

/**
 * Cette classe permet d'appliquer des mutations génétiques à des programmes
 * RedCode dans le cadre d'un algorithme évolutionnaire.
 */
public class MutationGenetique {

    private static final Random random = new Random();

    /** 
     * Taux de mutation : proportion des instructions susceptibles d’être modifiées
     * (exemple : 0.2 signifie qu’environ 20% des instructions seront mutées).
     */
    private static final double TAUX_MUTATION = 0.2;

    /**
     * Applique des mutations à une liste de programmes enfants.
     * Chaque programme est muté indépendamment selon le taux défini.
     *
     * @param enfants Liste des programmes à muter
     */
    public static void muterListe(ListeProgrammes enfants) {
        for (ProgrammeRedCode enfant : enfants) {
            muterProgramme(enfant);
        }
    }

    /**
     * Applique des mutations sur les instructions d'un programme donné.
     * Une instruction peut être remplacée par une nouvelle générée aléatoirement.
     *
     * @param programme Le programme RedCode à muter
     */
    public static void muterProgramme(ProgrammeRedCode programme) {
        for (int i = 0; i < programme.getSizeOfProgramme(); i++) {
            if (random.nextDouble() < TAUX_MUTATION) {
                // Muter une instruction aléatoirement
                Instruction ancienne = programme.getInstruction(i);
                Instruction nouvelle = GuerrierFactory.genererInstructionAleatoire(ancienne.getOrigineProgramme());
                programme.setInstruction(i, nouvelle);
            }
        }
    }
}
