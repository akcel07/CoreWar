package model.genetic;

import model.coeur.ProgrammeRedCode;
import model.instruction.Instruction;


public class TestGuerrierFactory {
    public static void main(String[] args) {
        // Génère un guerrier de 10 instructions
        ProgrammeRedCode guerrier = GuerrierFactory.genererGuerrierAleatoire(10, 1);

        // Affichage format Redcode
        System.out.println(";redcode");
        System.out.println(";name " + guerrier.getNom());

        for (Instruction instruction : guerrier) {
            System.out.println(instruction);  // utilise la méthode toString() de Instruction
        }

        System.out.println(";end");
    }
}







