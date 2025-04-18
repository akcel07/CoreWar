package controleur;

import model.coeur.Interpreteur;
import model.coeur.ProgrammeRedCode;
import model.coeur.ListeProgrammes;
import model.coeur.Mars;
import vue.Panneau;

import javax.swing.JOptionPane;

/**
 * Contrôleur principal de l'interface graphique de CoreWar.
 *
 * Il gère les actions utilisateur depuis le panneau :
 * - lancement de la simulation
 * - arrêt de la simulation
 * - réinitialisation
 *
 * Il utilise un thread pour exécuter les cycles de la machine.
 */
public class Controleur {
    private Interpreteur interpreteur;
    private Thread simulationThread;
    public volatile boolean enExecution = false;
    public Panneau panneau;
    public ListeProgrammes liste;
    public Mars mars;
    private boolean premierLancement = true;
    private String gagnant;

    /**
     * Constructeur du contrôleur.
     *
     * @param mars L'environnement de simulation CoreWar
     * @param panneau Le panneau graphique lié à l'interface utilisateur
     * @param interpreteur L'interpréteur de code RedCode
     */
    public Controleur(Mars mars, Panneau panneau, Interpreteur interpreteur) {
        this.mars = mars;
        this.panneau = panneau;
        this.interpreteur = interpreteur;

        this.panneau.getLancerButton().addActionListener(e -> lancerSimulation());
        this.panneau.getArreterButton().addActionListener(e -> arreterSimulation());
        this.panneau.getReinitialiserButton().addActionListener(e -> reinitialiserSimulation());
    }

    /**
     * Accesseur du panneau graphique.
     *
     * @return Le panneau contrôlé par ce contrôleur
     */
    public Panneau getPanneau() {
        return this.panneau;
    }

    /**
     * Lance la simulation CoreWar dans un thread séparé.
     * Si c'est le premier lancement, charge les programmes depuis les zones de texte.
     */
    public synchronized void lancerSimulation() {
        if (premierLancement) {
            String programmeA = this.panneau.getZoneTexteA().getText();
            String programmeB = this.panneau.getZoneTexteB().getText();

            if (programmeA.isEmpty() || programmeB.isEmpty()) {
                System.out.println("Erreur : les deux programmes doivent être saisis avant de lancer la simulation.");
                return;
            }

            ProgrammeRedCode progA = interpreteur.textToProgramme(programmeA, "programmeA", 1);
            ProgrammeRedCode progB = interpreteur.textToProgramme(programmeB, "programmeB", 2);

            this.mars.getListeProgrammes().ajouterProgramme(progA);
            this.mars.getListeProgrammes().ajouterProgramme(progB);
            this.mars.getMemoire().remplirMemoire(this.mars.getListeProgrammes());

            premierLancement = false;
        }

        this.enExecution = true;
        simulationThread = new Thread(() -> {
            try {
                System.out.println("Reprise de la simulation...");
                while (this.enExecution) {
                    if (!this.mars.getCU().getJeuTerminer()) {
                        int vitesse = this.panneau.getVitesse();
                        int nombreCycles = this.panneau.getNombreCycles();
                        this.mars.getCU().executerCycle(nombreCycles);
                        Thread.sleep(vitesse);
                    } else {
                        if (this.mars.getCU().getProgrammeVainqueur() != null) {
                            this.gagnant = this.mars.getCU().getProgrammeVainqueur().getNom();
                            JOptionPane.showMessageDialog(
                                    null,
                                    "Le gagnant est : " + gagnant + " 🎉",
                                    "Fin du jeu",
                                    JOptionPane.INFORMATION_MESSAGE
                            );
                        } else {
                            JOptionPane.showMessageDialog(
                                    null,
                                    "Match nul",
                                    "Fin du jeu",
                                    JOptionPane.INFORMATION_MESSAGE
                            );
                        }
                        arreterSimulation();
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

    /**
     * Arrête la simulation en interrompant le thread.
     */
    public synchronized void arreterSimulation() {
        this.enExecution = false;
        if (simulationThread != null) {
            simulationThread.interrupt();
        }
        System.out.println("Simulation arrêtée !");
    }

    /**
     * Réinitialise complètement la simulation.
     * - Vide la mémoire
     * - Supprime les programmes chargés
     * - Réinitialise les compteurs et la vue
     */
    public void reinitialiserSimulation() {
        System.out.println("Réinitialisation de la simulation...");

        this.enExecution = false;
        simulationThread.interrupt();
        try {
            simulationThread.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        this.mars.getMemoire().initialiserMemoire();
        this.mars.getListeProgrammes().vider();
        this.mars.getCU().setJeuTerminer(false);
        this.mars.getCU().setProgrammeVainqueur(null);
        this.mars.getCU().setNombreCycle(0);
        panneau.mettreAJour();
        panneau.mettreAJourInstruction("", 0);

        premierLancement = true;

        System.out.println("Simulation réinitialisée !");
    }
}
