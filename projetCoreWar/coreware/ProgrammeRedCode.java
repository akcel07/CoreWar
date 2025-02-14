package coreware;
public class ProgrammeRedCode {
    private List<Instruction> instructions;

    public ProgrammeRedCode() {
        this.instructions = new ArrayList<>();
    }

    public void charger(List<Instruction> instructions) {
        this.instructions = instructions;
    }

    public List<Instruction> getInstructions() {
        return instructions;
    }
}
