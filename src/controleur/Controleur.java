package controleur;

import model.coeur.Interpreteur;
import model.coeur.ProgrammeRedCode;
import model.coeur.ListeProgrammes;
import model.coeur.Mars;
import vue.Panneau;

import javax.swing.JOptionPane;

public class Controleur {
    private Interpreteur interpreteur;
    private Thread simulationThread;
    public volatile boolean enExecution = false;
    public Panneau panneau;
    public ListeProgrammes liste ;
    public Mars mars ;
    private boolean premierLancement = true; 
    private String gagnant ;

     public Controleur( Mars mars ,Panneau panneau,Interpreteur interpreteur) {
        this.mars = mars ;
        this.panneau = panneau;
        this.interpreteur = interpreteur;
        


        this.panneau.getLancerButton().addActionListener(e-> lancerSimulation());
        this.panneau.getArreterButton().addActionListener(e-> arreterSimulation());
        this.panneau.getReinitialiserButton().addActionListener(e-> reinitialiserSimulation());

    }
    public Panneau getPanneau(){
        return this.panneau;
    }
    public synchronized void lancerSimulation() {
        //if (this.enExecution) return; // Empêcher de relancer si déjà en cours
        
        if (premierLancement) { 
            // Charger les programmes SEULEMENT AU PREMIER LANCEMENT
            String programmeA = this.panneau.getZoneTexteA().getText();
            String programmeB = this.panneau.getZoneTexteB().getText();

            if (programmeA.isEmpty() || programmeB.isEmpty()) {
                System.out.println("Erreur : les deux programmes doivent être saisis avant de lancer la simulation.");
                return;
            }
            String nom1 = "programmeA";
            String nom2 = "programmeB";
            int numeroProgramme1 = 1;
            int numeroProgramme2 = 2;
            ProgrammeRedCode progA = interpreteur.textToProgramme(programmeA , nom1, numeroProgramme1);
            ProgrammeRedCode progB = interpreteur.textToProgramme(programmeB, nom2, numeroProgramme2);
            
            this.mars.getListeProgrammes().ajouterProgramme(progA);
            this.mars.getListeProgrammes().ajouterProgramme(progB);
            this.mars.getMemoire().remplirMemoire(this.mars.getListeProgrammes());

            premierLancement = false; // On ne recharge plus les programmes
        }

        this.enExecution = true;
        simulationThread = new Thread(() -> {
            try {
                System.out.println("Reprise de la simulation...");
                while (this.enExecution) {
                    if(!this.mars.getCU().getJeuTerminer()){
                    // Lire la valeur du curseur pour ajuster la vitesse (en ms)
                    	int vitesse = this.panneau.getVitesse(); // Utiliser la méthode publique
                        int nombreCycles = this.panneau.getNombreCycles();
                        this.mars.getCU().executerCycle(nombreCycles);

                        Thread.sleep(vitesse); // Attendre avant d'exécuter le prochain cycle
                        //System.out.println(this.mars.getCU().getProgrammeVanqueur());
                        //System.out.println("pas d'erreurs ");
                    }else{
                        
                        System.out.println("J'ai passé par la ");
                        if(this.mars.getCU().getProgrammeVainqueur() != null ){
                            this.gagnant = this.mars.getCU().getProgrammeVainqueur().getNom();
                            JOptionPane.showMessageDialog(
                            null,
                            "Le gagnant est : " + gagnant + " 🎉",
                            "Fin du jeu",
                            JOptionPane.INFORMATION_MESSAGE
                        );
                        arreterSimulation();
                        } else{
                            JOptionPane.showMessageDialog(
                            null,
                            "Match null ",
                            "Fin du jeu",
                            JOptionPane.INFORMATION_MESSAGE
                        );
                        arreterSimulation();
                        }
                        
                    }
                }
            } catch (InterruptedException e) {
                System.out.println("Simulation interrompue.");
                Thread.currentThread().interrupt();
            } finally {
                System.out.println("Simulation terminée proprement.");
                enExecution = false;
            }
        });
        simulationThread.start();
    }



   public synchronized void arreterSimulation() {
        this.enExecution = false; // Mettre enExecution à false pour arrêter la boucle
        //System.out.println("apres stop \n"+this.enExecution);
        if (simulationThread != null) {
            simulationThread.interrupt(); // Interrompt proprement le thread
        }
        System.out.println("Simulation arrêtée !");
    }

    public void reinitialiserSimulation() {
        System.out.println("Réinitialisation de la simulation...");
        
        // Arrêter la simulation proprement
        //if (simulationThread != null && simulationThread.isAlive()) {
            this.enExecution = false;
            simulationThread.interrupt();
            try {
                simulationThread.join();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        //}

        // Réinitialisation complète
        this.mars.getMemoire().initialiserMemoire();
        this.mars.getListeProgrammes().vider();
        this.mars.getCU().setJeuTerminer(false) ;
        this.mars.getCU().setProgrammeVainqueur(null);
        this.mars.getCU().setNombreCycle(0);
        panneau.mettreAJour();
        panneau.mettreAJourInstruction("",0);

        premierLancement = true; // Permet de recharger les programmes au prochain démarrage

        System.out.println("Simulation réinitialisée !");
    }
}