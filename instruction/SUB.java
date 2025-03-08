package instruction;

import coreware.*;
import adressage.*;

public class SUB extends Instruction {
    public SUB(int operandeA, int operandeB, ModeAdressage modeA, ModeAdressage modeB) {
        super(operandeA, operandeB, modeA, modeB);
    }

    @Override
    public boolean executer(Mars mars, int adresse) {
        // Calcul des adresses effectives
        int adresseEffA = modeA.obtenirAdresseEffective(adresse, operandeA, mars.getMemoire());
        int adresseEffB = modeB.obtenirAdresseEffective(adresse, operandeB, mars.getMemoire());

        // Lecture des instructions aux adresses calculées
        Instruction instrA = mars.getMemoire().lire(adresseEffA);
        Instruction instrB = mars.getMemoire().lire(adresseEffB);
        
        // Vérification et exécution de la soustraction
        if (instrA instanceof DAT && instrB instanceof DAT) {
            int valeurA = instrA.getOperandeA(); // Utilisation de getOperandeA()
            int valeurB = instrB.getOperandeB(); // Utilisation de getOperandeB()
            int resultat = valeurB - valeurA;
            ((DAT) instrB).setValeur(resultat);
        } else {
            throw new IllegalArgumentException("SUB doit opérer sur des instructions de type DAT.");
        }
        return true;
    }
}
