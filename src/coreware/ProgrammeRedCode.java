
package coreware;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import instruction.Instruction;



public class ProgrammeRedCode {
    private final List<Instruction> instructions;

    public ProgrammeRedCode() {
        this.instructions = new ArrayList<>();
    }

    // Charger une liste complète d'instructions
    public void charger(List<Instruction> instructions) {
        if (instructions == null || instructions.isEmpty()) {
            throw new IllegalArgumentException("La liste d'instructions ne peut pas être vide.");
        }
        this.instructions.clear();
        this.instructions.addAll(instructions);
    }

    // Ajouter une instruction individuellement
    public void ajouterInstruction(Instruction instruction) {
        if (instruction == null) {
            throw new IllegalArgumentException("L'instruction ne peut pas être nulle.");
        }
        this.instructions.add(instruction);
    }

    // Récupérer les instructions sous forme de liste non modifiable
    public List<Instruction> getInstructions() {
        return Collections.unmodifiableList(instructions);
    }

    // Affichage des instructions pour le débogage
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("ProgrammeRedCode:\n");
        for (Instruction instruction : instructions) {
            sb.append(instruction.getClass().getSimpleName()).append("\n");
        }
        return sb.toString();
    }
} 