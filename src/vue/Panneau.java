package vue;

import javax.swing.*;
import java.awt.*;
import model.coeur.*;
import model.instruction.*;
import controleur.ecouteurs.*;

/**
 * Classe représentant le panneau principal de l'interface utilisateur.
 * 
 * Ce panneau contient :
 * - Deux zones de texte pour les programmes A et B
 * - Une grille graphique représentant la mémoire
 * - L'affichage des instructions en cours
 * - Des contrôles utilisateur (lancer, pause, réinitialiser)
 * - Des curseurs pour la vitesse et le nombre de cycles
 *
 * Ce composant implémente les interfaces {@code Observateur} et {@code ObservateurInstruction}
 * pour se mettre à jour lorsque la mémoire ou les instructions évoluent.
 */
public class Panneau extends JPanel implements Observateur, ObservateurInstruction {

    // === Composants UI ===
    private JTextArea programmeA;
    private JTextArea programmeB;
    private JPanel grilleMemoire;
    private JLabel instructionA;
    private JLabel instructionB;
    private JButton lancer;
    private JButton arreter;
    private JButton reinitialiser;
    private JLabel[] casesMemoire;
    private static final int TAILLE_MEMOIRE = 8000;
    private Mars mars;
    private JSlider sliderVitesse;
    private JLabel labelVitesse;
    private JSlider sliderCycles;
    private JLabel labelCycles;
    private JPanel panelGrilleContainer;





    /**
     * Constructeur du panneau principal.
     * Initialise tous les composants Swing (zones de texte, mémoire, boutons, sliders, etc.)
     *
     * @param mars l’instance du modèle Mars à observer
     */
    public Panneau(Mars mars) {
        this.mars = mars;
        this.mars.getMemoire().ajouterObservateur(this);
        this.mars.getCU().ajouterObservateurInstruction(this);
        setLayout(new BorderLayout());

        // Panneau pour le programme A
        JPanel panelProgrammeA = new JPanel(new BorderLayout());
        JLabel labelA = new JLabel("Programme A", SwingConstants.CENTER);
        labelA.setOpaque(true);
        labelA.setBackground(Color.RED);
        labelA.setForeground(Color.WHITE);
        labelA.setFont(new Font("Arial", Font.BOLD, 16));
        labelA.setPreferredSize(new Dimension(200, 40));
        labelA.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        programmeA = new JTextArea(16, 16);
        programmeA.setFont(new Font("Courier New", Font.PLAIN, 16));
        panelProgrammeA.add(labelA, BorderLayout.NORTH);
        panelProgrammeA.add(new JScrollPane(programmeA), BorderLayout.CENTER);

        // Panneau pour le programme B
        JPanel panelProgrammeB = new JPanel(new BorderLayout());
        JLabel labelB = new JLabel("Programme B", SwingConstants.CENTER);
        labelB.setOpaque(true);
        labelB.setBackground(Color.BLUE);
        labelB.setForeground(Color.WHITE);
        labelB.setFont(new Font("Arial", Font.BOLD, 16));
        labelB.setPreferredSize(new Dimension(200, 40));
        labelB.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        programmeB = new JTextArea(16, 16);
        programmeB.setFont(new Font("Courier New", Font.PLAIN, 16));
        panelProgrammeB.add(labelB, BorderLayout.NORTH);
        panelProgrammeB.add(new JScrollPane(programmeB), BorderLayout.CENTER);

        // Grille mémoire
        grilleMemoire = new JPanel(new GridLayout(80, 100, 1, 1));
        casesMemoire = new JLabel[TAILLE_MEMOIRE];
        for (int i = 0; i < TAILLE_MEMOIRE; i++) {
            casesMemoire[i] = new JLabel();
            casesMemoire[i].setOpaque(true);
            casesMemoire[i].setBackground(Color.GRAY);
            casesMemoire[i].setPreferredSize(new Dimension(5, 5));
            casesMemoire[i].setToolTipText("Adresse: " + i + " | Contenu: Vide");
            grilleMemoire.add(casesMemoire[i]);
        }
        JScrollPane scrollPane = new JScrollPane(grilleMemoire, JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED, JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
        scrollPane.setPreferredSize(new Dimension(600, 500));

        // Instructions en cours
        JPanel panelInstruction = new JPanel(new BorderLayout());
        JLabel labelInstruction = new JLabel("Instructions en cours d'exécution", SwingConstants.CENTER);
        labelInstruction.setFont(new Font("Arial", Font.BOLD, 14));
        panelInstruction.add(labelInstruction, BorderLayout.NORTH);

        instructionA = new JLabel("Aucune instruction A", SwingConstants.CENTER);
        instructionA.setFont(new Font("Courier New", Font.BOLD, 20));
        instructionA.setOpaque(true);
        instructionA.setBackground(Color.LIGHT_GRAY);
        instructionA.setForeground(Color.BLACK);

        instructionB = new JLabel("Aucune instruction B", SwingConstants.CENTER);
        instructionB.setFont(new Font("Courier New", Font.BOLD, 20));
        instructionB.setOpaque(true);
        instructionB.setBackground(Color.LIGHT_GRAY);
        instructionB.setForeground(Color.BLACK);

        JPanel instructionSplitPanel = new JPanel(new GridLayout(1, 2));
        instructionSplitPanel.add(instructionA);
        instructionSplitPanel.add(instructionB);

        panelInstruction.add(instructionSplitPanel, BorderLayout.CENTER);
        panelInstruction.setPreferredSize(new Dimension(600, 100));
        panelInstruction.setBorder(BorderFactory.createLineBorder(Color.BLACK));

        panelGrilleContainer = new JPanel(new BorderLayout());
        panelGrilleContainer.add(scrollPane, BorderLayout.CENTER);
        panelGrilleContainer.add(panelInstruction, BorderLayout.SOUTH);

        // Contrôles
        JPanel panelControle = new JPanel();
        panelControle.setPreferredSize(new Dimension(300, 75));

        lancer = new JButton("Lancer");
        arreter = new JButton("Pause");
        reinitialiser = new JButton("Réinitialiser");

        lancer.setBackground(new Color(0, 100, 0));
        lancer.setForeground(Color.WHITE);
        arreter.setBackground(Color.RED);
        arreter.setForeground(Color.WHITE);
        reinitialiser.setBackground(Color.BLUE);
        reinitialiser.setForeground(Color.WHITE);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        buttonPanel.add(lancer);
        buttonPanel.add(arreter);
        buttonPanel.add(reinitialiser);
        panelControle.add(buttonPanel, BorderLayout.CENTER);

        // Vitesse
        JPanel vitessePanel = new JPanel();
        vitessePanel.setLayout(new BoxLayout(vitessePanel, BoxLayout.X_AXIS));
        labelVitesse = new JLabel("Vitesse", SwingConstants.CENTER);
        sliderVitesse = new JSlider(JSlider.HORIZONTAL, 1, 1000, 100);
        sliderVitesse.setPreferredSize(new Dimension(200, 50));
        sliderVitesse.setMajorTickSpacing(200);
        sliderVitesse.setMinorTickSpacing(50);
        sliderVitesse.setPaintTicks(true);
        sliderVitesse.setPaintLabels(true);
        vitessePanel.add(labelVitesse);
        vitessePanel.add(sliderVitesse);
        panelControle.add(vitessePanel, BorderLayout.EAST);

        // Cycles
        JPanel cyclesPanel = new JPanel();
        cyclesPanel.setLayout(new BoxLayout(cyclesPanel, BoxLayout.X_AXIS));
        labelCycles = new JLabel("Cycles", SwingConstants.CENTER);
        sliderCycles = new JSlider(JSlider.HORIZONTAL, 1, 1000, 10);
        sliderCycles.setPreferredSize(new Dimension(200, 50));
        sliderCycles.setMajorTickSpacing(200);
        sliderCycles.setMinorTickSpacing(50);
        sliderCycles.setPaintTicks(true);
        sliderCycles.setPaintLabels(true);
        cyclesPanel.add(labelCycles);
        cyclesPanel.add(sliderCycles);
        panelControle.add(cyclesPanel, BorderLayout.WEST);

        this.add(panelProgrammeA, BorderLayout.WEST);
        this.add(panelProgrammeB, BorderLayout.EAST);
        this.add(panelGrilleContainer, BorderLayout.CENTER);
        this.add(panelControle, BorderLayout.SOUTH);
    }

    /**
     * Retourne l’objet {@code Mars} associé à ce panneau.
     * @return le modèle Mars
     */
    public Mars getMars() {
        return this.mars;
    }

    /**
     * Retourne la zone de texte pour le programme A.
     * @return la JTextArea de saisie du programme A
     */
    public JTextArea getZoneTexteA() {
        return programmeA;
    }

    /**
     * Retourne la zone de texte pour le programme B.
     * @return la JTextArea de saisie du programme B
     */
    public JTextArea getZoneTexteB() {
        return programmeB;
    }

    /**
     * Bouton de lancement de la simulation.
     * @return le bouton "Lancer"
     */
    public JButton getLancerButton() {
        return lancer;
    }

    /**
     * Bouton pour arrêter ou mettre en pause la simulation.
     * @return le bouton "Pause"
     */
    public JButton getArreterButton() {
        return arreter;
    }

    /**
     * Bouton de réinitialisation de la simulation.
     * @return le bouton "Réinitialiser"
     */
    public JButton getReinitialiserButton() {
        return reinitialiser;
    }

    /**
 * Retourne la vitesse de simulation calculée à partir du curseur utilisateur.
 * 
 * Le curseur va de 1 (gauche, vitesse lente) à 1000 (droite, vitesse rapide),
 * mais pour le `Thread.sleep()` de la simulation, on inverse la valeur :
 * - Curseur à 1   → pause de 1000 ms (très lent)
 * - Curseur à 1000 → pause de 1 ms   (très rapide)
 * 
 * @return le délai en millisecondes que le thread doit attendre (vitesse inversée)
 */

    public int getVitesse() {
        return 1001 - sliderVitesse.getValue(); // Inversion ici
    }
    /**
     * Retourne le nombre de cycles à exécuter par tick.
     * @return le nombre de cycles par tour
     */
    public int getNombreCycles() {
        return sliderCycles.getValue();
    }

    /**
     * Met à jour le texte du label de vitesse.
     * @param text texte à afficher
     */
    public void setVitesseLabel(String text) {
        labelVitesse.setText(text);
    }

    /**
     * Méthode appelée lorsqu'une mise à jour de la mémoire est détectée.
     * Elle parcourt les cellules et met à jour leur couleur et infobulle
     * en fonction de l'origine de l'instruction.
     */
    @Override
    public void mettreAJour() {
        Memoire memoire = mars.getMemoire();
        for (int i = 0; i < TAILLE_MEMOIRE; i++) {
            Instruction inst = memoire.lire(i);
            if (inst instanceof DAT && ((DAT) inst).getOrigineProgramme() == 0) {
                casesMemoire[i].setBackground(Color.GRAY);
                casesMemoire[i].setToolTipText("Adresse: " + i + " | Contenu: Vide" );
            } else {
                if (inst.getOrigineProgramme() == 1) {
                    casesMemoire[i].setBackground(Color.RED);
                    casesMemoire[i].setToolTipText("Adresse: " + i + " | Instruction: " + inst.toString() );
                } else if (inst.getOrigineProgramme() == 2) {
                    casesMemoire[i].setBackground(Color.BLUE);
                    casesMemoire[i].setToolTipText("Adresse: " + i + " | Instruction: " + inst.toString() );
                }
            }
        }
        repaint();
    }

    /**
     * Met à jour l'affichage de l'instruction en cours pour le programme A ou B.
     * 
     * @param instruction l’instruction exécutée sous forme de texte
     * @param origine 1 pour le programme A, 2 pour le programme B
     */
    @Override
    public void mettreAJourInstruction(String instruction, int origine) {
        if (origine == 1) {
            instructionA.setText(instruction);
            instructionA.setBackground(Color.RED);
            instructionA.setForeground(Color.WHITE);
        } else if (origine == 2) {
            instructionB.setText(instruction);
            instructionB.setBackground(Color.BLUE);
            instructionB.setForeground(Color.WHITE);
        } else {
            instructionA.setText("Aucune instruction A");
            instructionA.setBackground(Color.LIGHT_GRAY);
            instructionA.setForeground(Color.BLACK);

            instructionB.setText("Aucune instruction B");
            instructionB.setBackground(Color.LIGHT_GRAY);
            instructionB.setForeground(Color.BLACK);
        }
    }
}
