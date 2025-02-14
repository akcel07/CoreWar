package coreware;
public abstract class Instruction {
    protected int operandeA;
    protected int operandeB;
    protected ModeAdressage modeA;
    protected ModeAdressage modeB;

    public Instruction(int operandeA, int operandeB, ModeAdressage modeA, ModeAdressage modeB) {
        this.operandeA = operandeA;
        this.operandeB = operandeB;
        this.modeA = modeA;
        this.modeB = modeB;
    }

    public abstract void executer(MARS mars, int adresse);
}