package coeur.coreware;
import coeur.adressage.*;
import coeur.instruction.*;
import visualisation.*;

import java.util.*;
import java.awt.Color;





public class Memoire extends ModeleEcoutable  {
    private static final int TAILLE_MEMOIRE = 40;
    public Instruction[] cellules;

    public Memoire() {
        this.cellules = new Instruction[TAILLE_MEMOIRE];
        initialiserMemoire();
    }


    public void initialiserMemoire() {
        for (int i = 0; i < TAILLE_MEMOIRE; i++) {
            cellules[i] = new DAT(0, 0,new ModeDirect(0), new ModeDirect(0), true, 1);
        }
        notifierObservateurs(); // On notifie une seule fois à la fin
    }



    // Écriture en mémoire
    public void ecrire(int adresse, Instruction instruction) {
        int adr = normaliserAdresse(adresse);
        cellules[adr] = instruction;
        notifierObservateurs();
    }
//////////////////////////////////////////////////////////
    // Lecture sécurisée en mémoire
    public Instruction lire(int adresse) {
        int adr = normaliserAdresse(adresse);
        return cellules[adr];
    }

    // Normalisation d'adresse avec vérification
    public int normaliserAdresse(int adresse) {
        if (adresse < 0) {
            adresse = TAILLE_MEMOIRE + (adresse % TAILLE_MEMOIRE);
        }
        return adresse % TAILLE_MEMOIRE;
    }
       // Place un programme en mémoire et retourne l'adresse de départ
       public int placerProgrammeEnMemoire(ProgrammeRedCode programme) {
        int tailleProgramme = programme.getSizeOfProgramme();
        int maxEssais = TAILLE_MEMOIRE / 2; // Évite les boucles inutiles
        Random random = new Random();
        HashSet<Integer> positionsTestees = new HashSet<>(); // Pour éviter les doublons
    
        int essais = 0;
        while (essais < maxEssais) {
            int adresseDepart = random.nextInt(TAILLE_MEMOIRE);
            
            // Vérifie si cette adresse a déjà été testée
            if (positionsTestees.contains(adresseDepart)) continue;
            positionsTestees.add(adresseDepart);
    
            if (!zoneMemoireOccupee(adresseDepart, tailleProgramme)) {
                int index = 0;
                Iterator<Instruction> it = programme.iterator();
                while (it.hasNext()) {
                    this.ecrire(adresseDepart + index, it.next());
                    index++;
                }
                return adresseDepart;
            }
            essais++;
        }
    
        throw new RuntimeException("Pas d’espace libre pour placer le programme !");
    }
    
    private boolean zoneMemoireOccupee(int adresse, int taille) {
        for (int i = 0; i < taille; i++) {
            Instruction instruction = this.lire((adresse + i) % TAILLE_MEMOIRE); // Wrap-around
            if (!(instruction instanceof DAT && ((DAT) instruction).estParDefaut())) {
                return true;
            }
        }
        return false;
    }
    
    // Remplir la mémoire avec les programmes
    public void remplirMemoire(ListeProgrammes liste) {
        Iterator<ProgrammeRedCode> iterator = liste.iterator();
        int numProgramme = 1; // 1 pour le premier programme, 2 pour le second
    
        while (iterator.hasNext()) {
            ProgrammeRedCode programme = iterator.next();
            int pointeur = this.placerProgrammeEnMemoire(programme);
            Color color = (numProgramme == 1) ? Color.RED : Color.BLUE;
    
            int index = 0;
            Iterator<Instruction> it = programme.iterator();
            while (it.hasNext()) {
                Instruction inst = it.next();
                inst.setOrigineProgramme(numProgramme);
                this.ecrire(pointeur + index, inst);
                index++;
            }
    
            if (programme.fileAttente.estVide()) {
                programme.fileAttente.ajouter(pointeur);
            }
    
            numProgramme++; // Alterne entre programme 1 et 2
        }
    }
    public void afficherMemoire() {
        for (int i = 0; i < TAILLE_MEMOIRE; i++) {
            Instruction instruction = cellules[i];
            String instructionStr = instruction.getClass().getSimpleName().toUpperCase();
    
            String affA = formatOperande(instruction.getModeA(), instruction.getOperandeA());
            
            if (instruction.hasSecondOperand()) {
                String affB = formatOperande(instruction.getModeB(), instruction.getOperandeB());
                instructionStr += " " + affA + " " + affB;
            } else {
                instructionStr += " " + affA;
            }
    
            System.out.println(i + " : " + instructionStr);
        }
    }
    
    private String formatOperande(ModeAdressage mode, int operande) {
        if (mode instanceof ModeImmediat) return "#" + operande;
        if (mode instanceof ModeIndirect) return "@" + operande;
        if (mode instanceof PreDecrement) return "<" + operande;
        return String.valueOf(operande); // direct ou autre
    }

    public int getTaille() {
        return Memoire.TAILLE_MEMOIRE;  // Retourne la taille de la mémoire
    }
}
