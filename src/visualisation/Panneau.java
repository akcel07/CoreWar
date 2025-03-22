package visualisation;

import javax.swing.*;
import java.awt.*;
import java.util.Arrays;
import coeur.coreware.*;
import coeur.instruction.*;

public class Panneau extends JPanel implements Observateur {
    private JTextArea programmeA;
    private JTextArea programmeB;
    private JPanel grilleMemoire;
    private JTextArea instructionEnCours;
    private JButton lancer;
    private JButton arreter;
    private JButton reinitialiser;
    private JLabel[] casesMemoire;
    private static final int TAILLE_MEMOIRE = 8000;
    private Mars mars;

    public Panneau(Mars mars) {
        this.mars = mars;
        this.mars.getMemoire().ajouterObservateur(this);
        setLayout(new BorderLayout());

        // Panneau pour le programme A (gauche)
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

        // Panneau pour le programme B (droite)
        JPanel panelProgrammeB = new JPanel(new BorderLayout());
        JLabel labelB = new JLabel("Programme B", SwingConstants.CENTER);
        labelB.setOpaque(true);
        labelB.setBackground(Color.BLUE);
        labelB.setForeground(Color.WHITE);
        labelB.setFont(new Font("Arial", Font.BOLD, 16)); // Augmenter la taille du texte
        labelB.setPreferredSize(new Dimension(200, 40)); // Augmenter la hauteur
        labelB.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        programmeB = new JTextArea(20, 20);
        panelProgrammeB.add(labelB, BorderLayout.NORTH);
        panelProgrammeB.add(new JScrollPane(programmeB), BorderLayout.CENTER);

        // Panneau pour la grille mémoire (centre)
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

        // Panneau pour l'instruction en cours
        JPanel panelInstruction = new JPanel(new BorderLayout());
        JLabel labelInstruction = new JLabel("Instruction en cours d'exécution", SwingConstants.CENTER);
        instructionEnCours = new JTextArea(1, 50);
        instructionEnCours.setEditable(false);
        instructionEnCours.setBackground(Color.LIGHT_GRAY);
        instructionEnCours.setFont(new Font("Arial", Font.BOLD, 12));
        panelInstruction.setPreferredSize(new Dimension(600, 100));
        panelInstruction.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        panelInstruction.add(labelInstruction, BorderLayout.NORTH);
        panelInstruction.add(new JScrollPane(instructionEnCours), BorderLayout.CENTER);

        // Panneau pour la grille mémoire et l'instruction
        JPanel panelGrilleContainer = new JPanel(new BorderLayout());
        panelGrilleContainer.add(scrollPane, BorderLayout.CENTER);
        panelGrilleContainer.add(panelInstruction, BorderLayout.SOUTH);

        // Panneau de contrôle (bas)
        JPanel panelControle = new JPanel();
        lancer = new JButton("Lancer");
        arreter = new JButton("Pause");
        reinitialiser = new JButton("Réinitialiser");
        panelControle.setPreferredSize(new Dimension(300, 50));

        // Couleurs des boutons
        lancer.setBackground(new Color(0, 100, 0)); 
        lancer.setForeground(Color.WHITE);
        arreter.setBackground(Color.RED);
        arreter.setForeground(Color.WHITE);
        reinitialiser.setBackground(Color.BLUE);
        reinitialiser.setForeground(Color.WHITE);

        // Ajouter les boutons au panneau de contrôle
        panelControle.add(lancer);
        panelControle.add(arreter);
        panelControle.add(reinitialiser);


        // Ajouter les panneaux au panneau principal
        this.add(panelProgrammeA, BorderLayout.WEST);
        add(panelProgrammeB, BorderLayout.EAST);
        add(panelGrilleContainer, BorderLayout.CENTER);
        add(panelControle, BorderLayout.SOUTH);
    }

    public Mars getMars() {
        return this.mars;
    }

    public void mettreAJourInstruction(String instruction) {
        instructionEnCours.setText(instruction);
    }

    // Obtenir les boutons et zones de texte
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

    @Override
    public void mettreAJour() {
        Memoire memoire = mars.getMemoire();
        for (int i = 0; i < TAILLE_MEMOIRE; i++) {
            Instruction inst = memoire.lire(i);
            if (inst instanceof DAT && ((DAT) inst).estParDefaut()) {
                casesMemoire[i].setBackground(Color.GRAY);
                casesMemoire[i].setToolTipText("Adresse: " + i + " | Contenu: Vide");
            } else {
                casesMemoire[i].setBackground(inst.getCouleur());
                casesMemoire[i].setToolTipText("Adresse: " + i + " | Instruction: " + inst.getClass().getSimpleName());
            }
        }
        repaint();
    }
}
