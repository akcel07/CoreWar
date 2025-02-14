package instruction;
class Add extends Instruction {
    public Add(int operandeA, int operandeB, ModeAdressage modeA, ModeAdressage modeB) {
        super(operandeA, operandeB, modeA, modeB);
    }
    
    @Override
    public void executer(MARS mars, int adresse) {
        int adresseEffA = modeA.obtenirAdresseEffective(adresse, operandeA, mars);
        int adresseEffB = modeB.obtenirAdresseEffective(adresse, operandeB, mars);
        
        Instruction instrA = mars.getMemoire().lire(adresseEffA);
        Instruction instrB = mars.getMemoire().lire(adresseEffB);
        
        if (instrB instanceof DAT) {
            ((DAT) instrB).setValeur(((DAT) instrB).getValeur() + ((DAT) instrA).getValeur());
        }
    }
}