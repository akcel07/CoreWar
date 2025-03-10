package instruction;

import coreware.*;
import adressage.*;
import java.util.*;

public abstract class Instruction {
    protected int operandeA;
    protected int operandeB;
    protected ModeAdressage modeA;
    protected ModeAdressage modeB;

    public Instruction(int operandeA, int operandeB, ModeAdressage modeA, ModeAdressage modeB) {
        this.operandeA = operandeA;
        this.operandeB = operandeB;
        this.modeA = modeA;
        this.modeB = modeB;
    }

    public Instruction(int operandeA, ModeAdressage modeA) {
        this.operandeA = operandeA;
        this.modeA = modeA;
    }

        // Getters
    public int getOperandeA() {
        return operandeA;
    }

    public ModeAdressage getModeAdressage1(){
        return modeA;
    }

    public int getOperandeB() {
        return operandeB;
    }
    public ModeAdressage getModeAdressage2(){
        return modeB;
    }

        //Setters
    public void setOperandeA(int setOperandeA){
        this.operandeA=setOperandeA;
    }

    public void setOperandeB(int setOperandeB){
        this.operandeB=setOperandeB;
    }

        // Méthode abstraite pour l'exécution de l'instruction
    public abstract boolean executer(Mars mars, int adresse);

    public static Instruction creer(String ligne) {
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
                    int valeurA = Integer.parseInt(operandes[0].replaceAll("[^\\d-]", ""));
                    System.out.println("la valeur est "+valeurA);
                    instruction = (Instruction) classe.getDeclaredConstructor(int.class, ModeAdressage.class)
                            .newInstance(valeurA, modeA);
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
        if (operande.startsWith("#")) {
            return new ModeImmediat();
        } else if (operande.startsWith("@")) {
            return new ModeIndirect(operande.substring(1));
        } else {
            return new ModeDirect(operande);
        }
    }
}

