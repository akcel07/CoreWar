package coreware;

public class Main {
    public static void main(String[] args) {
        MARS mars = new Mars();
        ProgrammeRedCode programme = new ProgrammeRedCode();
        
        List<Instruction> instructions = new ArrayList<>();
        instructions.add(new Move(0, 1, new ModeDirect(), new ModeDirect()));
        instructions.add(new Add(1, 2, new ModeDirect(), new ModeDirect()));
        instructions.add(new Jmp(2, 0, new ModeDirect(), new ModeDirect()));
        programme.charger(instructions);
        
        mars.chargerProgramme(programme);
        mars.executer();
    }
}
