

package instruction;
public class Move extends Instruction {
    public Move(int operandeA, int operandeB, ModeAdressage modeA, ModeAdressage modeB) {
        super(operandeA, operandeB, modeA, modeB);
    }
    
    @Override
    public void executer(MARS mars, int adresse) {
        int adresseEffA = modeA.obtenirAdresseEffective(adresse, operandeA, mars);
        int adresseEffB = modeB.obtenirAdresseEffective(adresse, operandeB, mars);
        
        mars.getMemoire().ecrire(adresseEffB, mars.getMemoire().lire(adresseEffA));
    }
}