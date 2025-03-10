package coreware;
import instruction.*;
import adressage.ModeDirect;



public class Memoire {
    private static final int TAILLE_MEMOIRE = 8000;
    private final Instruction[] cellules;

    public Memoire() {
        this.cellules = new Instruction[TAILLE_MEMOIRE];
        initialiserMemoire();
    }

    // Initialise la mémoire avec des instructions DAT par défaut
    private void initialiserMemoire() {
        Instruction init = new DAT(0 , new ModeDirect("0")); 
        for (int i = 0; i < TAILLE_MEMOIRE; i++) {
            cellules[i] = init; // Par défaut, toutes les cellules contiennent des données neutres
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
        for (int i = 0; i < TAILLE_MEMOIRE; i++) {
            Instruction instruction = cellules[i];
            if (instruction == null) {
                System.out.println(i + " : null"); // Afficher "null" pour les cases non initialisées
            } else {
                String instructionStr = instruction.getClass().getSimpleName();
                if (instruction instanceof DAT) {
                    instructionStr += " " + instruction.getOperandeA();
                } else {
                    instructionStr += " " + instruction.getOperandeA() + " " + instruction.getOperandeB();
                }
                System.out.println(i + " : " + instructionStr);
            }
        }
    }

    public int getTaille() {
        return Memoire.TAILLE_MEMOIRE;  // Retourne la taille de la mémoire
    }
}
