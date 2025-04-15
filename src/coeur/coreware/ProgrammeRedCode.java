
package coeur.coreware;

import java.util.ArrayList;
import coeur.instruction.Instruction;
import java.util.Iterator;

public class ProgrammeRedCode implements Iterable<Instruction> {
    public String nom;
    public int numeroProgramme;
    private final ArrayList<Instruction> programme;
    public FileAttente fileAttente ;

    public ProgrammeRedCode(String nom, int numeroProgramme) {
        this.nom =nom;
        this.programme = new ArrayList<>();
        this.fileAttente =new FileAttente();
        this.numeroProgramme = numeroProgramme;
    }
    public ProgrammeRedCode(int numeroProgramme) {
        this.programme = new ArrayList<>();
        this.fileAttente =new FileAttente();
        this.numeroProgramme = numeroProgramme;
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


    // Affichage des programme pour le débogage
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("ProgrammeRedCode:\n");
        for (Instruction instruction : programme) {
            sb.append(instruction.getClass().getSimpleName()).append(" - ")
              .append("Opérande A: ").append(instruction.getOperandeA())
              .append(" (").append(instruction.getModeA()).append(")");

            if (instruction.hasSecondOperand()) { // Vérifie si l'instruction a été instanciée avec 2 opérandes
                sb.append(", Opérande B: ").append(instruction.getOperandeB())
                  .append(" (").append(instruction.getModeB()).append(")");
            }

            sb.append("\n");
        }
        return sb.toString();
    }

} 