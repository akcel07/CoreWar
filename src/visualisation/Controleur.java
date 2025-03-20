package visualisation;
import coeur.coreware.*;
import javax.swing.*;

public class Controleur {
    private Interpreteur interpreteur;
    private Thread simulationThread;
    private volatile boolean enExecution;
    public Panneau panneau;
    public ListeProgrammes liste ;
    public Mars mars;
     public Controleur( Panneau panneau,Interpreteur interpreteur) {
        this.panneau = panneau;
        this.interpreteur = interpreteur;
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
   public void lancerSimulation() {
    String programmeA = this.panneau.getZoneTexteA().getText();
    String programmeB = this.panneau.getZoneTexteB().getText();
    ProgrammeRedCode progA = interpreteur.textToProgramme(programmeA);
    ProgrammeRedCode progB = interpreteur.textToProgramme(programmeB);
    
    this.panneau.getMars().getListeProgrammes().ajouterProgramme(progA);  // Utiliser getListeProgrammes() pour accéder à la liste
    this.panneau.getMars().getListeProgrammes().ajouterProgramme(progB);
    this.panneau.getMars().getMemoire().remplirMemoire(panneau.getMars().getListeProgrammes());
    if (enExecution) {
        System.out.println("La simulation est déjà en cours !");
        return;
    }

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
           // System.out.println("Nombre de programmes dans la liste : " + this.panneau.getMars().getListeProgrammes().size());
            // Mars s'occupe déjà de l'instanciation de UniteControlle, on peut directement l'utiliser
            while (enExecution) {
                this.panneau.getMars().getCU().executerCycle();  // Utilisation de UniteControlle via Mars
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

        this.panneau.getMars().getMemoire().initialiserMemoire();
        this.panneau.getMars().getListeProgrammes().vider();
        System.out.println("Simulation réinitialisée.");
    }
}
