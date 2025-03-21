package visualisation;
import coeur.coreware.*;
import javax.swing.*;

public class Controleur {
    private Interpreteur interpreteur;
    private Thread simulationThread;
    public volatile boolean enExecution;
    public Panneau panneau;
    public ListeProgrammes liste ;
    public Mars mars ;
    //private UniteControlle cu;
     public Controleur( Mars mars ,Panneau panneau,Interpreteur interpreteur) {
        this.mars = mars ;
        this.panneau = panneau;
        this.interpreteur = interpreteur;
        //this.cu = new UniteControlle(this.panneau.getMars().getMemoire(), this.panneau.getMars().getListeProgrammes());
        // Ajouter l'observateur (la vue)
        //ajouterObservateur(panneau);

        // Gérer les événements des boutons
        //panneau.getGenererAButton().addActionListener(e -> genererProgrammes());
        //panneau.getGenererBButton().addActionListener(e -> genererProgrammes());
        this.panneau.getLancerButton().addActionListener(e -> lancerSimulation());
        this.panneau.getArreterButton().addActionListener(e -> arreterSimulation());
        this.panneau.getReinitialiserButton().addActionListener(e -> reinitialiserSimulation());

    }
    public Panneau getPanneau(){
        return this.panneau;
    }
    public synchronized void lancerSimulation() {
     String programmeA = this.panneau.getZoneTexteA().getText();
     String programmeB = this.panneau.getZoneTexteB().getText();
     ProgrammeRedCode progA = interpreteur.textToProgramme(programmeA);
     ProgrammeRedCode progB = interpreteur.textToProgramme(programmeB);
     
     this.mars.getListeProgrammes().ajouterProgramme(progA);  // Utiliser getListeProgrammes() pour accéder à la liste
     this.mars.getListeProgrammes().ajouterProgramme(progB);
     this.mars.getMemoire().remplirMemoire(this.mars.getListeProgrammes());

     if (programmeA.isEmpty() || programmeB.isEmpty()) {
         System.out.println("Erreur : les deux programmes doivent être saisis avant de lancer la simulation.");
         return;
     }

     // Instancier Mars au lieu de ListeProgrammes et UniteControlle
     //Mars this.panneau.getMars() = new Mars(liste);  // Utilisation de Mars pour récupérer la liste et la mémoire

        enExecution = true;
        simulationThread = new Thread(() -> {
            try {
                System.out.println("Lancement de la simulation...");
                while (enExecution && !Thread.currentThread().isInterrupted()) {
                    synchronized (this) {
                        this.mars.getCU().executerCycle(enExecution);
                        Thread.sleep(500);
                    }
                }
            } catch (InterruptedException e) {
                System.out.println("Simulation interrompue.");
                Thread.currentThread().interrupt();  // Restauration de l'état d'interruption
            } finally {
                System.out.println("Simulation terminée proprement.");
                enExecution = false;
            }
        });

        // Démarrer le thread
        simulationThread.start();
    }


   public synchronized void arreterSimulation() {
        enExecution = false;
        this.mars.getCU().executerCycle(enExecution);
        if (simulationThread != null) {
            simulationThread.interrupt();
            try {
                simulationThread.join(); // Attend que le thread se termine proprement
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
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
    }
}
    