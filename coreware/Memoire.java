package coreware;
import instruction.*;
import adressage.*;



public class Memoire {
    private static final int TAILLE_MEMOIRE = 8000;
    private final Instruction[] cellules;

    public Memoire() {
        this.cellules = new Instruction[TAILLE_MEMOIRE];
        initialiserMemoire();
    }

    // Initialise la mémoire avec des instructions DAT par défaut
    private void initialiserMemoire() {
        for (int i = 0; i < TAILLE_MEMOIRE; i++) {
            cellules[i] = new DAT(0,new ModeDirect("0")); // Par défaut, toutes les cellules contiennent des données neutres
        }
    }

    // Écriture sécurisée en mémoire
    public void ecrire(int adresse, Instruction instruction) {
        int adr = normaliserAdresse(adresse);
        cellules[adr] = instruction;
    }

    // Lecture sécurisée en mémoire
    public Instruction lire(int adresse) {
        int adr = normaliserAdresse(adresse);
        return cellules[adr];
    }

    // Normalisation d'adresse avec vérification
    private int normaliserAdresse(int adresse) {
        if (adresse < 0) {
            adresse = TAILLE_MEMOIRE + (adresse % TAILLE_MEMOIRE);
        }
        return adresse % TAILLE_MEMOIRE;
    }
    public void afficherMemoire() {
    for (int i = 0; i < getTaille(); i++) {
        System.out.println(i + " : " + cellules[i].getClass().getSimpleName());
    }
    
}
    public int getTaille() {
        return this.TAILLE_MEMOIRE;  // Retourne la taille de la mémoire
    }
}