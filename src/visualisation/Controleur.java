package visualisation;
import coeur.coreware.*;
import javax.swing.*;

public class Controleur {
    private Memoire memoire;
    private Interpreteur interpreteur;
    private ListeProgrammes listeProgrammes;
    private Thread simulationThread;
    private volatile boolean enExecution;
    public Panneau panneau;
     public Controleur(Panneau panneau, Memoire memoire) {
        this.panneau = panneau;
        this.memoire = memoire;
        this.listeProgrammes = new ListeProgrammes();
        this.interpreteur = new Interpreteur(listeProgrammes);
        
        // Ajouter l'observateur (la vue)
        //this.memoire.ajouterObservateur(panneau);

        // Gérer les événements des boutons
        //panneau.getGenererAButton().addActionListener(e -> genererProgrammes());
        //panneau.getGenererBButton().addActionListener(e -> genererProgrammes());
        panneau.getLancerButton().addActionListener(e -> lancerSimulation());
        panneau.getArreterButton().addActionListener(e -> arreterSimulation());
        panneau.getReinitialiserButton().addActionListener(e -> reinitialiserSimulation());

    }

   public void lancerSimulation() {
    String programmeA = panneau.getZoneTexteA().getText();
    String programmeB = panneau.getZoneTexteB().getText();
    if (enExecution) {
        System.out.println("La simulation est déjà en cours !");
        return;
    }

    if (programmeA.isEmpty() || programmeB.isEmpty()) {
        System.out.println("Erreur : les deux programmes doivent être saisis avant de lancer la simulation.");
        return;
    }

    // Instancier Mars au lieu de ListeProgrammes et UniteControlle
    Mars mars = new Mars(listeProgrammes);  // Utilisation de Mars pour récupérer la liste et la mémoire
    ProgrammeRedCode progA = interpreteur.textToProgramme(programmeA);
    ProgrammeRedCode progB = interpreteur.textToProgramme(programmeB);

    mars.getListeProgrammes().ajouterProgramme(progA);  // Utiliser getListeProgrammes() pour accéder à la liste
    mars.getListeProgrammes().ajouterProgramme(progB);

    enExecution = true;
    simulationThread = new Thread(() -> {
        try {
            System.out.println("Lancement de la simulation...");
           // System.out.println("Nombre de programmes dans la liste : " + mars.getListeProgrammes().size());
            // Mars s'occupe déjà de l'instanciation de UniteControlle, on peut directement l'utiliser
            while (enExecution) {
                mars.cu.executerCycle(mars.getListeProgrammes());  // Utilisation de UniteControlle via Mars
                Thread.sleep(500);
                
            }

        } catch (InterruptedException e) {
            System.out.println("Simulation interrompue !");
        } finally {
            enExecution = false;
        }
    });
    simulationThread.start();
}


    public void arreterSimulation() {
        enExecution = false;
        if (simulationThread != null) {
            simulationThread.interrupt();
        }
        System.out.println("Simulation arrêtée !");
    }

    public void reinitialiserSimulation() {
        if (simulationThread != null && simulationThread.isAlive()) {
            enExecution = false;
            simulationThread.interrupt();
            try {
                simulationThread.join();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }

        memoire.initialiserMemoire();
        listeProgrammes.vider();
        System.out.println("Simulation réinitialisée.");
    }
}
