public class Executeur {
    private Mars mars;

    public Executeur(Mars mars) {
        this.mars = mars;
    }

    public void executerProgramme(ProgrammeRedCode programme) {
        int adresse = 0;
        for (Instruction instruction : programme.getInstructions()) {
            instruction.executer(mars, adresse);
            adresse++;
        }
    }
}