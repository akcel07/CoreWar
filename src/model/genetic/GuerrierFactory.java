package model.genetic;

import model.instruction.*;
import model.adressage.*;
import model.coeur.ProgrammeRedCode;
import java.util.*;

public class GuerrierFactory {

    private static final Random random = new Random();

    // Liste complète des instructions possibles
    private static final List<Class<? extends Instruction>> instructionsPossibles = Arrays.asList(
        MOV.class, ADD.class, SUB.class, DAT.class, JMP.class, JMZ.class,
        JMN.class, SPL.class, DJN.class, CMP.class, SLT.class
    );

    // Tous les modes d'adressage disponibles
    private static final List<String> modesIdentifiants = Arrays.asList("#", "$", "@", "<");

    // Génère un ProgrammeRedCode aléatoire
    public static ProgrammeRedCode genererGuerrierAleatoire(int taille, int origineProgramme) {
        ProgrammeRedCode programme = new ProgrammeRedCode("Guerrier_Aleatoire_" + origineProgramme , origineProgramme );

        for (int i = 0; i < taille; i++) {
            programme.ajouterInstruction(genererInstructionAleatoire(origineProgramme));
        }

        return programme;
    }

    // Génère une instruction aléatoire valide
    private static Instruction genererInstructionAleatoire(int origineProgramme) {
        Class<? extends Instruction> instructionClass = instructionsPossibles.get(random.nextInt(instructionsPossibles.size()));

        ModeAdressage modeA = randomMode();
        ModeAdressage modeB = randomMode();
        int operandeA = random.nextInt(200) - 100;
        int operandeB = random.nextInt(200) - 100;

        try {
            return instructionClass
                    .getDeclaredConstructor(int.class, int.class, ModeAdressage.class, ModeAdressage.class, int.class)
                    .newInstance(operandeA, operandeB, modeA, modeB, origineProgramme);
        } catch (Exception e) {
            throw new RuntimeException("Erreur génération instruction : " + instructionClass.getSimpleName() + ": " + e.getMessage());
        }
    }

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

