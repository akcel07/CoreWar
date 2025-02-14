package instruction;

public class Sub extends Instruction {
    public Sub(int operandeA, int operandeB, ModeAdressage modeA, ModeAdressage modeB) {
        super(operandeA, operandeB, modeA, modeB);
    }

    public void executer(Mars mars, int adresse) {
        int cible = modeB.obtenirAdresseEffective(adresse + operandeB, mars.getMemoire());
        mars.getMemoire().ecrire(cible, new MOV(operandeA - operandeB, 0, modeA, modeB));
    }
}
