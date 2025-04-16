package vue;

import javax.swing.*;
import java.awt.*;
import model.coeur.*;
import model.instruction.*;
import controleur.ecouteurs.*;

public class Panneau extends JPanel implements Observateur, ObservateurInstruction {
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
    private JPanel panelGrilleContainer; // Ajouté ici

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
        programmeA = new JTextArea(20, 20);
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
        programmeB = new JTextArea(20, 20);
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

        // Conteneur de la grille + instruction
        panelGrilleContainer = new JPanel(new BorderLayout());
        panelGrilleContainer.add(scrollPane, BorderLayout.CENTER);
        panelGrilleContainer.add(panelInstruction, BorderLayout.SOUTH);

        // Contrôles (bas)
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
        sliderCycles = new JSlider(JSlider.HORIZONTAL, 1, 100, 10);
        sliderCycles.setPreferredSize(new Dimension(200, 50));
        sliderCycles.setMajorTickSpacing(20);
        sliderCycles.setMinorTickSpacing(5);
        sliderCycles.setPaintTicks(true);
        sliderCycles.setPaintLabels(true);
        cyclesPanel.add(labelCycles);
        cyclesPanel.add(sliderCycles);
        panelControle.add(cyclesPanel, BorderLayout.WEST);

        // Placement des panneaux
        this.add(panelProgrammeA, BorderLayout.WEST);
        this.add(panelProgrammeB, BorderLayout.EAST);
        this.add(panelGrilleContainer, BorderLayout.CENTER);
        this.add(panelControle, BorderLayout.SOUTH);
    }

    public Mars getMars() {
        return this.mars;
    }

    public JTextArea getZoneTexteA() {
        return programmeA;
    }

    public JTextArea getZoneTexteB() {
        return programmeB;
    }

    public JButton getLancerButton() {
        return lancer;
    }

    public JButton getArreterButton() {
        return arreter;
    }

    public JButton getReinitialiserButton() {
        return reinitialiser;
    }

    public int getVitesse() {
        return sliderVitesse.getValue();
    }

    public int getNombreCycles() {
        return sliderCycles.getValue();
    }

    public void setVitesseLabel(String text) {
        labelVitesse.setText(text);
    }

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
