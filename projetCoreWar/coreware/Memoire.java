package coreware;
public class Memoire {
    private Instruction[] cellules;

    public Memoire() {
        this.cellules = new Instruction[8000]; // Taille par défaut de la mémoire
    }

    public void ecrire(int adresse, Instruction instruction) {
        cellules[adresse % cellules.length] = instruction;
    }

    public Instruction lire(int adresse) {
        return cellules[adresse % cellules.length];
    }
}