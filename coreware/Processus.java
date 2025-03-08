package coreware;
import instruction.*;
import adressage.*;

import java.util.LinkedList;
import java.util.Queue;

public class Processus {
    private int adresseExecution;
    private Queue<Integer> historiqueExecution;

    public Processus(int adresseInitiale) {
        this.adresseExecution = adresseInitiale;
        this.historiqueExecution = new LinkedList<>();
    }


    public void setAdresseExecution(int nouvelleAdresse) {
        this.historiqueExecution.add(this.adresseExecution);
        this.adresseExecution = nouvelleAdresse;
    }

    public Queue<Integer> getHistoriqueExecution() {
        return historiqueExecution;
    }

    public void executerInstruction(Mars mars) {
        Instruction instruction = mars.getMemoire().lire(adresseExecution);
        if (instruction != null) {
            instruction.executer(mars, adresseExecution);
        }
    }
    public int getProchaineAdresse() {
        return adresseExecution;
    }

    public void avancer(int adresse) {
        setAdresseExecution(adresse);
    }

    public boolean estTermine() {
        return historiqueExecution.size() > 1000; // Exemple : Un processus est terminé s'il a trop d'instructions exécutées
    }


    
}