package model.coeur;

import java.util.ArrayList;
import java.util.Iterator;
import model.instruction.Instruction;

public class ProgrammeRedCode implements Iterable<Instruction> {
    public String nom;
    public int numeroProgramme;
    private final ArrayList<Instruction> programme;
    public FileAttente fileAttente ;
    public boolean estValide ;

    public ProgrammeRedCode(String nom, int numeroProgramme) {
        this.nom =nom;
        this.programme = new ArrayList<>();
        this.fileAttente =new FileAttente();
        this.numeroProgramme = numeroProgramme;
        this.estValide=false;
    }


    //Getter
    public ArrayList<Instruction> getProgramme(){
        return this.programme;
    }

    public String getNom(){
        return this.nom;
    }

    public void setNom(String nom){
        this.nom=nom;
    }

    public boolean getEstValide (){
        return this.estValide;
    }

    public void setEstValid(boolean estValide){
        this.estValide=estValide;
    }
    //Iterateur pour gérer la liste
    @Override
    public Iterator<Instruction> iterator() {
        return programme.iterator();  // Retourne un Iterator sur la liste
    }


    // Ajouter une instruction individuellement
    public void ajouterInstruction(Instruction instruction) {
        if (instruction == null) {
            throw new IllegalArgumentException("L'instruction ne peut pas être nulle.");
        }
        this.programme.add(instruction);
    }
    
    public int getSizeOfProgramme(){
        return this.programme.size();
    }

    public void estValide() {
    for (Instruction instruction : programme) {
        if (!instruction.getCorrecte()) {
            this.setEstValid(false);
        }
        else {
            setEstValid(true);
        }
    }
    
}


    // Affichage des programme pour le débogage
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("ProgrammeRedCode:\n");
        for (Instruction instruction : programme) {
            sb.append(instruction.toString()).append("\n");
        }
        return sb.toString();
    }
    
    
    public ProgrammeRedCode copier() {
        ProgrammeRedCode copie = new ProgrammeRedCode(this.nom, this.numeroProgramme);
        for (Instruction i : this.programme) {
            copie.ajouterInstruction(i.clone());
        }
        copie.fileAttente = this.fileAttente.clone(); // si FileAttente supporte le clonage
        return copie;
    }
    


} 

