package coeur.coreware;

import coeur.adressage.*;
import coeur.instruction.*;
import java.util.*;

public class Interpreteur {

    private int origineProgramme; // 1 ou 2, selon le programme en cours

    public Interpreteur(int origineProgramme) {
        this.origineProgramme = origineProgramme;
    }


    public Instruction creer(String ligne) {
        if (ligne == null || ligne.trim().isEmpty()) {
            throw new IllegalArgumentException("La ligne ne peut pas être vide.");
        }

        String[] parties = ligne.trim().split("\\s+");

        if (parties.length < 1 || parties.length > 3) {
            throw new IllegalArgumentException("Nombre incorrect d'opérandes pour l'instruction : " + ligne);
        }

        String opcode = parties[0].toUpperCase();
        String[] operandes = Arrays.copyOfRange(parties, 1, parties.length);
        System.out.println("OpCode : " + opcode);
        System.out.println("Opérandes : " + Arrays.toString(operandes));

        try {
            // Charger la classe correspondant à l'opcode
            Class<?> classe = Class.forName("coeur.instruction." + opcode);
            System.out.println("Classe chargée : " + classe.getName());

            // Créer l'instruction en fonction du nombre d'opérandes
            Instruction instruction;
            if (operandes.length == 1) {
                ModeAdressage modeA = analyserMode(operandes[0]);
                int valeurA = extraireValeur(operandes[0]);

                instruction = (Instruction) classe.getDeclaredConstructor(int.class, ModeAdressage.class, int.class)
                        .newInstance(valeurA, modeA, origineProgramme);
            } else if (operandes.length == 2) {
                ModeAdressage modeA = analyserMode(operandes[0]);
                ModeAdressage modeB = analyserMode(operandes[1]);

                int valeurA = extraireValeur(operandes[0]);
                int valeurB = extraireValeur(operandes[1]);

                instruction = (Instruction) classe.getDeclaredConstructor(int.class, int.class, ModeAdressage.class, ModeAdressage.class, int.class)
                        .newInstance(valeurA, valeurB, modeA, modeB, origineProgramme);
            } else {
                throw new IllegalArgumentException("Format d'instruction invalide : " + ligne);
            }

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
     *
     * @param operande L'opérande à analyser.
     * @return Le mode d'adressage correspondant.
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
     *
     * @param operande L'opérande à analyser.
     * @return La valeur numérique extraite.
     */
    private static int extraireValeur(String operande) {
        String valeurStr = operande.replaceAll("[^\\d-]", ""); // Supprime tout sauf les chiffres et le '-'
        return valeurStr.isEmpty() ? 0 : Integer.parseInt(valeurStr);
    }

    /**
     * Convertit un texte en programme RedCode.
     *
     * @param text Le texte contenant les instructions RedCode.
     * @return Le programme RedCode créé.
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
                System.err.println("Instruction invalide : " + ligne);
            }
        }

        return programme;
    }

    /**
     * Demande à l'utilisateur d'entrer un programme RedCode via la console.
     *
     * @return Le programme RedCode créé.
     */
    public ProgrammeRedCode saisirProgramme() {
        Scanner scanner = new Scanner(System.in);
        ProgrammeRedCode programme = new ProgrammeRedCode();

        System.out.println("Entrez votre programme RedCode (laissez une ligne vide pour terminer) :");
        while (true) {
            System.out.print("> ");
            String ligne = scanner.nextLine().trim();
            if (ligne.isEmpty()) break;

            Instruction instruction = this.creer(ligne);
            if (instruction != null) {
                programme.ajouterInstruction(instruction);
            } else {
                System.err.println("Instruction invalide, veuillez réessayer.");
            }
        }

        return programme;
    }
}