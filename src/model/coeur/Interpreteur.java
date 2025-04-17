package model.coeur;

import model.adressage.*;
import model.instruction.Instruction;
import java.util.*;

public class Interpreteur {

    //private int origineProgramme; // 1 ou 2, selon le programme en cours

    public Interpreteur() {
        
    }

    public Instruction creer(String ligne , int origineProgramme) {
        if (ligne == null || ligne.trim().isEmpty()) {
            throw new IllegalArgumentException("La ligne ne peut pas être vide.");
        }

        String[] parties = ligne.trim().split("\\s+");

        if (parties.length < 1 || parties.length > 3) {
            throw new IllegalArgumentException("Nombre incorrect d'opérandes pour l'instruction : " + ligne);
        }

        String opcode = parties[0].toUpperCase();
        String[] operandes = Arrays.copyOfRange(parties, 1, parties.length);

        //  compléter automatiquement un opérande manquant
        if (operandes.length == 1) {
            operandes = new String[] { operandes[0], "0" };
        }

        System.out.println("OpCode : " + opcode);
        System.out.println("Opérandes : " + Arrays.toString(operandes));

        try {
            // Chargement dynamique de la classe de l'instruction
            Class<?> classe = Class.forName("model.instruction." + opcode);
            System.out.println("Classe chargée : " + classe.getName());

            //  on suppose toujours 2 opérandes
            ModeAdressage modeA = analyserMode(operandes[0]);
            ModeAdressage modeB = analyserMode(operandes[1]);

            int valeurA = extraireValeur(operandes[0]);
            int valeurB = extraireValeur(operandes[1]);

            //  appel au constructeur à 5 arguments (toujours 2 opérandes)
            Instruction instruction = (Instruction) classe.getDeclaredConstructor(
                int.class, int.class, ModeAdressage.class, ModeAdressage.class, int.class
            ).newInstance(valeurA, valeurB, modeA, modeB, origineProgramme);

            return instruction;

        } catch (ClassNotFoundException e) {
            System.err.println("Erreur : L'instruction '" + opcode + "' n'existe pas.");
        } catch (NumberFormatException e) {
            System.err.println("Erreur : Opérande invalide dans '" + ligne + "'.");
        } catch (Exception e) {
            System.err.println("Erreur lors de la création de l'instruction : " + ligne);
            e.printStackTrace();
        }

        return null;
    }

    /**
     * Analyse un opérande pour déterminer son mode d'adressage.
     */
    private static ModeAdressage analyserMode(String operande) {
        if (operande == null || operande.isEmpty()) {
            throw new IllegalArgumentException("Opérande invalide : " + operande);
        }

        if (operande.startsWith("#")) {
            return new ModeImmediat(extraireValeur(operande));
        } else if (operande.startsWith("@")) {
            return new ModeIndirect(operande.substring(1));
        } else if (operande.startsWith("<")) {
            return new PreDecrement(operande.substring(1));
        } else {
            return new ModeDirect(extraireValeur(operande));
        }
    }

    /**
     * Extrait la valeur numérique d'un opérande en ignorant les symboles.
     */
    private static int extraireValeur(String operande) {
        String valeurStr = operande.replaceAll("[^\\d-]", ""); // Garde les chiffres et le "-"
        return valeurStr.isEmpty() ? 0 : Integer.parseInt(valeurStr);
    }

    /**
     * Convertit un texte en programme RedCode.
     */
    
    public ProgrammeRedCode textToProgramme(String text,String nom , int numeroProgramme) {
        ProgrammeRedCode programme = new ProgrammeRedCode(nom,numeroProgramme);

        for (String ligne : text.split("\\n")) {
            ligne = ligne.trim();
            if (ligne.isEmpty()) continue;

            Instruction instruction = this.creer(ligne,numeroProgramme);
            if (instruction != null) {
                programme.ajouterInstruction(instruction);
            } else {
                System.err.println("Instruction invalide : " + ligne);
            }
        }

        return programme;
    }

    /**
     * Saisie interactive d'un programme via la console.
     */
    public ProgrammeRedCode saisirProgramme(int numeroProgramme) {
        ProgrammeRedCode programme = new ProgrammeRedCode("prog_" + numeroProgramme, numeroProgramme);
    
        System.out.println("Entrez votre programme RedCode (laissez une ligne vide pour terminer) :");
    
        try (Scanner scanner = new Scanner(System.in)) {
            while (true) {
                System.out.print("> ");
                String ligne = scanner.nextLine().trim();
                if (ligne.isEmpty()) break;
    
                Instruction instruction = this.creer(ligne, numeroProgramme);
                if (instruction != null) {
                    programme.ajouterInstruction(instruction);
                } else {
                    System.err.println("Instruction invalide, veuillez réessayer.");
                }
            }
        }
    
        return programme;
    }
    
}
