package coreware;
import instruction.*;
import java.util.*;
import adressage.*;

public class Executeur {
    private final Mars mars;
    private final Queue<Processus> fileDeProcessus;
    private static final int MAX_CYCLES = 100000; // Limite pour éviter les boucles infinies
    private int cyclesEffectues = 0;

    public Executeur(Mars mars) {
        this.mars = mars;
        this.fileDeProcessus = new LinkedList<>();
    }

    // Initialiser les processus pour un programme donné
    public void initialiserProcessus(ProgrammeRedCode programme) {
          
        int adresseInitiale = placerProgrammeEnMemoire(programme);
        
        fileDeProcessus.add(new Processus(adresseInitiale));
        
    }

    // Exécute un cycle d'instructions en alternant entre les processus
    public boolean executerCycle() {
        if (fileDeProcessus.isEmpty() || cyclesEffectues >= MAX_CYCLES) {
            return true; // Fin du jeu si plus de processus ou trop de cycles
        }

        cyclesEffectues++; // Incrémentation du compteur de cycles

        // Récupérer et traiter le processus actuel
        Processus processusActuel = fileDeProcessus.poll();
        if (processusActuel == null) return false;

        int adresse = processusActuel.getProchaineAdresse();
        Instruction instruction = mars.getMemoire().lire(adresse);

        // Exécuter l'instruction si elle est valide
        if (instruction != null) {
            instruction.executer(mars, adresse);

            if (! instruction.executer(mars, adresse)) {
                return false; 
                }
            // Avancer le processus et le réinsérer s'il est toujours actif
            processusActuel.avancer(adresse);
            if (!processusActuel.estTermine()) {
                fileDeProcessus.add(processusActuel);
            }
        }

        return false;
    }

    // Place un programme en mémoire et retourne l'adresse de départ
    private int placerProgrammeEnMemoire(ProgrammeRedCode programme) {
        int adresseDepart;
        do {
            adresseDepart = new Random().nextInt(8000);
            
        } while (zoneMemoireOccupee(adresseDepart, programme.getInstructions().size()));
        System.out.println("l'adresse de départ est :" +adresseDepart);

        int index = 0;
        for (Instruction instruction : programme.getInstructions()) {
            mars.getMemoire().ecrire(adresseDepart + index, instruction);
            index++;
        }
        return adresseDepart;
    }

   private boolean zoneMemoireOccupee(int adresse, int taille) {
    for (int i = 0; i < taille; i++) {
        Instruction instruction = mars.getMemoire().lire(adresse + i);
        // Vérifie si l'instruction n'est pas un DAT 0 "par défaut"
        if (!(instruction instanceof DAT && ((DAT) instruction).estParDefaut())) {
            return true; // Zone occupée
        }
    }
    return false;
}

    // Termine le processus en cours
    public void terminerProcessusCourant() {
        if (!fileDeProcessus.isEmpty()) {
            fileDeProcessus.poll(); // Retirer le processus en cours
        }
    }

    // Change l'adresse d'exécution d'un processus
    public void sauterA(int adresse) {
        if (!fileDeProcessus.isEmpty()) {
            Processus processusActuel = fileDeProcessus.poll();
            processusActuel.setAdresseExecution(adresse);
            fileDeProcessus.add(processusActuel);
        }
    }

    // Retourne le nombre de processus actifs
    public int getNombreProcessusActifs() {
        return fileDeProcessus.size();
    }
}
