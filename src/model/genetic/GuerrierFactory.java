package model.genetic;

import model.instruction.*;
import model.adressage.*;
import model.coeur.ProgrammeRedCode;
import java.util.*;

/**
 * Classe utilitaire permettant de générer aléatoirement des programmes RedCode ("guerriers")
 * pour des tests ou des algorithmes génétiques.
 */
public class GuerrierFactory {

    private static final Random random = new Random();

    /**
     * Liste des instructions RedCode disponibles pour la génération.
     */
    private static final List<Class<? extends Instruction>> instructionsPossibles = Arrays.asList(
        MOV.class, ADD.class, SUB.class, DAT.class, JMP.class, JMZ.class,
        JMN.class, SPL.class, DJN.class, CMP.class, SLT.class
    );

    /**
     * Identifiants de modes d'adressage possibles.
     */
    private static final List<String> modesIdentifiants = Arrays.asList("#", "$", "@", "<");

    /**
     * Génère un programme RedCode (guerrier) aléatoire avec un nombre d'instructions donné.
     *
     * @param taille            Nombre d'instructions dans le programme
     * @param origineProgramme  Numéro identifiant du programme (1, 2, etc.)
     * @return Un ProgrammeRedCode contenant des instructions valides
     */
    public static ProgrammeRedCode genererGuerrierAleatoire(int taille, int origineProgramme) {
        ProgrammeRedCode programme = new ProgrammeRedCode("genetic_" + origineProgramme,origineProgramme);

        for (int i = 0; i < taille; i++) {
            programme.ajouterInstruction(genererInstructionAleatoire(origineProgramme));
        }

        return programme;
    }

    /**
     * Génère une instruction RedCode aléatoire et valide.
     *
     * @param origineProgramme Identifiant du programme source
     * @return Une instruction valide pour CoreWar
     * @throws RuntimeException si aucune instruction valide n'est générée après plusieurs tentatives
     */
    public static Instruction genererInstructionAleatoire(int origineProgramme) {
        Instruction instruction;
        int maxTentatives = 20; // éviter boucle infinie
        int tentatives = 0;
    
        do {
            if (tentatives++ > maxTentatives) {
                throw new RuntimeException("Impossible de générer une instruction valide après " + maxTentatives + " tentatives.");
            }
    
            Class<? extends Instruction> instructionClass = instructionsPossibles.get(random.nextInt(instructionsPossibles.size()));
    
            ModeAdressage modeA = randomMode();
            ModeAdressage modeB = randomMode();
            int operandeA = random.nextInt(200) - 100;
            int operandeB = random.nextInt(200) - 100;
    
            try {
                instruction = instructionClass
                        .getDeclaredConstructor(int.class, int.class, ModeAdressage.class, ModeAdressage.class, int.class)
                        .newInstance(operandeA, operandeB, modeA, modeB, origineProgramme);
            } catch (Exception e) {
                throw new RuntimeException("Erreur génération instruction : " + instructionClass.getSimpleName() + ": " + e.getMessage());
            }
    
        } while (!instruction.getCorrecte());
    
        return instruction;
    }

    /**
     * Génère un mode d'adressage aléatoire parmi les 4 modes (#, $, @, <).
     *
     * @return Un objet ModeAdressage correspondant au choix aléatoire
     */
    private static ModeAdressage randomMode() {
        String id = modesIdentifiants.get(random.nextInt(modesIdentifiants.size()));
        int operande = random.nextInt(200) - 100;

        switch (id) {
            case "#": return new ModeImmediat(operande);
            case "$": return new ModeDirect(operande);
            case "@": return new ModeIndirect(String.valueOf(operande));
            case "<": return new PreDecrement(String.valueOf(operande));
            default: return new ModeDirect(0); // fallback
        }
    }
}
