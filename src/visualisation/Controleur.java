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

        ProgrammeRedCode progA = interpreteur.textToProgramme(programmeA);
        ProgrammeRedCode progB = interpreteur.textToProgramme(programmeB);

        listeProgrammes.ajouterProgramme(progA);
        listeProgrammes.ajouterProgramme(progB);

        enExecution = true;
        simulationThread = new Thread(() -> {
            try {
                System.out.println("Lancement de la simulation...");
                UniteControlle uniteControlle = new UniteControlle(memoire, listeProgrammes);
                while (enExecution) {
                    uniteControlle.executerCycle(listeProgrammes);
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
