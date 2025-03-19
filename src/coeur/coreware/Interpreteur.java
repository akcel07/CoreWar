package coeur.coreware;

import coeur.adressage.*;
import coeur.instruction.*;
import java.util.*;

public class Interpreteur {
    private ListeProgrammes listeProgrammes;

    public Interpreteur(ListeProgrammes listeProgrammes) {
        this.listeProgrammes = listeProgrammes;
    }

    public Instruction creer(String ligne) {
        String[] parties = ligne.split("\\s+");

        if (parties.length < 1 || parties.length > 3) {
            throw new IllegalArgumentException("Nombre incorrect d'opérandes pour l'instruction : " + ligne);
        }

        String opcode = parties[0].toUpperCase();
        String[] operandes = Arrays.copyOfRange(parties, 1, parties.length);

        try {
            System.out.println("OpCode : " + opcode);
            System.out.println("Opérandes : " + Arrays.toString(operandes));

            Class<?> classe = Class.forName("coeur.instruction." + opcode);  // Ajout du bon package
            System.out.println("Classe chargée : " + classe.getName());

            Instruction instruction;

            if (operandes.length == 1) {
                ModeAdressage modeA = analyserMode(operandes[0]);
                int valeurA = extraireValeur(operandes[0]);

                if (opcode.equals("DAT") && !(modeA instanceof ModeDirect)) {
                    throw new IllegalArgumentException("DAT ne peut être utilisé qu'avec le mode direct.");
                }

                instruction = (Instruction) classe.getDeclaredConstructor(int.class, ModeAdressage.class)
                        .newInstance(valeurA, modeA);
            } else if (operandes.length == 2) {
                ModeAdressage modeA = analyserMode(operandes[0]);
                ModeAdressage modeB = analyserMode(operandes[1]);

                int valeurA = extraireValeur(operandes[0]);
                int valeurB = extraireValeur(operandes[1]);

                instruction = (Instruction) classe.getDeclaredConstructor(int.class, int.class, ModeAdressage.class, ModeAdressage.class)
                        .newInstance(valeurA, valeurB, modeA, modeB);
            } else {
                throw new IllegalArgumentException("Format d'instruction invalide : " + ligne);
            }

            return instruction;
        } catch (ClassNotFoundException e) {
            System.out.println("Erreur : L'instruction '" + opcode + "' n'existe pas.");
        } catch (NumberFormatException e) {
            System.out.println("Erreur : Opérande invalide dans '" + ligne + "'.");
        } catch (Exception e) {
            System.out.println("Erreur lors de la création de l'instruction : " + ligne);
        }

        return null;
    }

    /**
     * Analyse un opérande pour déterminer son mode d'adressage.
     */
    private static ModeAdressage analyserMode(String operande) {
    if (operande.isEmpty() || operande.matches("[#@<]")) {
        throw new IllegalArgumentException("Opérande invalide : " + operande);
    }

    if (operande.startsWith("#")) {
        return new ModeImmediat(extraireValeur(operande));  // Mode immédiat prend un int
    } else if (operande.startsWith("@")) {
        return new ModeIndirect(operande.substring(1));  // Mode indirect prend une String
    } else if (operande.startsWith("<")) {
        return new PreDecrement(operande.substring(1));  // PreDecrement prend une String
    } else {
        return new ModeDirect(extraireValeur(operande));  // Mode direct prend un int
    }
}
    /**
     * Extrait la valeur numérique d'un opérande en ignorant les symboles.
     */
    private static int extraireValeur(String operande) {
        String valeurStr = operande.replaceAll("[^\\d-]", ""); // Supprime tout sauf les chiffres et le '-'
        return valeurStr.isEmpty() ? 0 : Integer.parseInt(valeurStr);
    }

    /**
     * Convertit un texte en programme RedCode.
     */
    public ProgrammeRedCode textToProgramme(String text) {
        ProgrammeRedCode programme = new ProgrammeRedCode();

        for (String ligne : text.split("\n")) {
            ligne = ligne.trim();
            if (ligne.isEmpty()) continue;

            Instruction instruction = this.creer(ligne);
            if (instruction != null) {
                programme.ajouterInstruction(instruction);
            } else {
                System.out.println("Instruction invalide : " + ligne);
            }
        }

        return programme;
    }

    /**
     * Demande à l'utilisateur d'entrer un programme RedCode via la console.
     */
    public ProgrammeRedCode saisirProgramme() {
        Scanner scanner= new Scanner(System.in);
        ProgrammeRedCode programme = new ProgrammeRedCode();

        while (true) {
            System.out.print("> ");
            String ligne = scanner.nextLine().trim();
            if (ligne.isEmpty()) break;

            Instruction instruction = this.creer(ligne);
            if (instruction != null) {
                programme.ajouterInstruction(instruction);
            } else {
                System.out.println("Instruction invalide, veuillez réessayer.");
            }
        }
        return programme;
    }

}
