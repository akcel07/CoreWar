package coeur.adressage;

import coeur.coreware.*;
import coeur.instruction.*;
//import coreware.Memoire;

public class PreDecrement implements ModeAdressage {
    private int operande;

    public PreDecrement(String operande) {
        super();
        this.operande = Integer.parseInt(operande);
    }

    /*@Override
    public int obtenirAdresseEffective(int adresse, int operande, Memoire memoire) {
        return memoire.lire(this.operande).getOperandeA();  
    }*/

    public void initialiserOperande(String operande) {
        this.operande = Integer.parseInt(operande);
    }
    @Override
    public int adresseCible(Memoire memoire, int adresse, int operande) {
        int cible = (adresse + operande - 1) % memoire.getTaille(); // Modulo pour éviter les débordements
        System.out.println("Adresse cible après pré-décrément : " + cible);

        // Lire l'instruction en mémoire
        Instruction inst = memoire.lire(cible);

        // Récupérer l'opérande de l'instruction ciblée (souvent A)
        return cible; // On retourne l'adresse décrémentée
    }
}