package instruction;

public class Jmp extends Instruction {
    public Jmp(int operandeA, int operandeB, ModeAdressage modeA, ModeAdressage modeB) {
        super(operandeA, operandeB, modeA, modeB);
    }

    public void executer(MARS mars, int adresse) {
        int cible = modeA.obtenirAdresseEffective(adresse + operandeA, mars.getMemoire());
        // Logique de saut
    }
}
