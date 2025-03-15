package coreware;

import adressage.*;
import instruction.*;
import java.util.*;
import java.util.Scanner;


public class Interpreteur {
    public ListeProgrammes listeProgrammes;
    public Interpreteur(ListeProgrammes listeProgrammes){
        this.listeProgrammes = listeProgrammes;
        this.boiteDeDialoge();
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

            Class<?> classe = Class.forName("instruction." + opcode);
            System.out.println("Classe chargée : " + classe.getName());

            Instruction instruction;

            if (operandes.length == 1) {
                ModeAdressage modeA = analyserMode(operandes[0]);
                if (opcode.equals("DAT") && !(modeA instanceof ModeDirect)) {
                    throw new IllegalArgumentException("Format d'instruction invalide : " + ligne);
                }
                else{
                instruction = (Instruction) classe.getDeclaredConstructor(int.class, ModeAdressage.class)
                        .newInstance(Integer.parseInt(operandes[0].replaceAll("[^\\d-]", "")), modeA);
                     }   
            } else if (operandes.length == 2) {
                ModeAdressage modeA = analyserMode(operandes[0]);
                ModeAdressage modeB = analyserMode(operandes[1]);

                int valeurA = Integer.parseInt(operandes[0].replaceAll("[^\\d-]", ""));
                int valeurB = Integer.parseInt(operandes[1].replaceAll("[^\\d-]", ""));

                instruction = (Instruction) classe.getDeclaredConstructor(int.class, int.class, ModeAdressage.class, ModeAdressage.class)
                        .newInstance(valeurA, valeurB, modeA, modeB);

                  
            } else {
                throw new IllegalArgumentException("Format d'instruction invalide : " + ligne);
            }

            return instruction;
        } catch (Exception e) {
            System.out.println("Erreur lors de la création de l'instruction : " + ligne);
            e.printStackTrace();
            return null;
        }
    }

    private static ModeAdressage analyserMode(String operande) {
        if (operande.isEmpty()) {
            throw new IllegalArgumentException("Opérande vide pour le mode immédiat.");
        }
        if (operande.startsWith("#")) {
            int valeur =Integer.parseInt(operande.replaceAll("[^\\d-]", ""));
            return new ModeImmediat(valeur);
        } else if (operande.startsWith("@")) {
            int valeur =Integer.parseInt(operande.replaceAll("[^\\d-]", ""));
            return new ModeIndirect(operande.substring(1));
        } else if (operande.startsWith("<")){
             int valeur =Integer.parseInt(operande.replaceAll("[^\\d-]", ""));
            return new PreDecrement(operande.substring(1));
        } else{
            int valeur =Integer.parseInt(operande.replaceAll("[^\\d-]", ""));
            return new ModeDirect(valeur);
        }

    }

    public ProgrammeRedCode saisirProgramme(Scanner scanner) {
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
        public void boiteDeDialoge(){
            Scanner scanner = new Scanner(System.in);
        System.out.println("Bienvenue dans CoreWar !");
        boolean finDeSaisie = false;
        int numeroProgramme = 1;
        while(finDeSaisie == false){
            // Demande à l'utilisateur d'entrer les instructions pour chaque programme
            System.out.println("Veuillez entrer le programme RedCode numero "+numeroProgramme+"  (une instruction par ligne, ligne vide pour terminer) :");
            ProgrammeRedCode programme = saisirProgramme(scanner);
            //Pour l'affichage sur le CMD 
            System.out.println("le programme "+numeroProgramme+" : \n"+programme);

        
            this.listeProgrammes.ajouterProgramme(programme);
            numeroProgramme ++;
            System.out.println("Vous voulez  rentrer un autre Programme ? \n Taper Nonpour arreter sinon oui ");
            System.out.print(">");
            String ligne = scanner.nextLine();
            if(ligne.equals("Non")){
                finDeSaisie = true;
            }
        }
        }
}