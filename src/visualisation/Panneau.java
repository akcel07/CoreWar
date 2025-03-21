package visualisation;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.util.Arrays;
import coeur.coreware.*;
import coeur.instruction.*;

public class Panneau extends JPanel implements Observateur {
    private JTextArea programmeA;
    private JTextArea programmeB;
    private JPanel grilleMemoire;
    private JTextArea instructionEnCours;
    private JButton genererA;
    private JButton genererB;
    private JButton lancer;
    private JButton arreter;
    private JButton reinitialiser;
    private JLabel[] casesMemoire;
    private static final int TAILLE_MEMOIRE = 8000;
    private Mars mars;


    public Panneau(Mars mars) {
        this.mars=mars;
        this.mars.getMemoire().ajouterObservateur(this);
        setLayout(new BorderLayout());

        // Panneau pour le programme A (gauche)
        JPanel panelProgrammeA = new JPanel(new BorderLayout());
        genererA = new JButton("Générer A");
        programmeA = new JTextArea(20, 20);
        panelProgrammeA.add(genererA, BorderLayout.NORTH);
        panelProgrammeA.add(new JScrollPane(programmeA), BorderLayout.CENTER);
        panelProgrammeA.add(new JLabel("Programme A", SwingConstants.CENTER), BorderLayout.SOUTH);

        // Panneau pour le programme B (droite)
        JPanel panelProgrammeB = new JPanel(new BorderLayout());
        genererB = new JButton("Générer B");
        programmeB = new JTextArea(20, 20);
        panelProgrammeB.add(genererB, BorderLayout.NORTH);
        panelProgrammeB.add(new JScrollPane(programmeB), BorderLayout.CENTER);
        panelProgrammeB.add(new JLabel("Programme B", SwingConstants.CENTER), BorderLayout.SOUTH);

        // Panneau pour la grille mémoire (centre)
        grilleMemoire = new JPanel(new GridLayout(80, 100, 1, 1)); // Espacement entre cases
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

        // Panneau pour l'instruction en cours (zone de texte stylisée avec label)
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

        // Panneau pour contenir la grille mémoire et l'instruction
        JPanel panelGrilleContainer = new JPanel(new BorderLayout());
        panelGrilleContainer.add(scrollPane, BorderLayout.CENTER);
        panelGrilleContainer.add(panelInstruction, BorderLayout.SOUTH);

        // Panneau de contrôle (bas)
        JPanel panelControle = new JPanel();
        lancer = new JButton("Lancer");
        arreter = new JButton("Arrêter");
        reinitialiser = new JButton("Réinitialiser");
        panelControle.setPreferredSize(new Dimension(300, 50));

        // Changer la couleur des aboutons
        lancer.setBackground(new Color(0, 100, 0)); // Vert foncé
        lancer.setForeground(Color.WHITE);

        arreter.setBackground(Color.RED);
        arreter.setForeground(Color.WHITE); // Texte blanc pour contraster avec le rouge

        reinitialiser.setBackground(Color.BLUE);
        reinitialiser.setForeground(Color.WHITE);

        // Ajouter les boutons au panneau de contrôle
        panelControle.add(lancer);
        panelControle.add(arreter);
        panelControle.add(reinitialiser);

        // Action du bouton "Réinitialiser"
        reinitialiser.addActionListener(e -> {
            // Réinitialisation de l'état de la mémoire
            for (JLabel caseMemoire : casesMemoire) {
                caseMemoire.setBackground(Color.DARK_GRAY); // Remettre les cases à leur couleur initiale
                caseMemoire.setToolTipText("Adresse: " + Arrays.asList(casesMemoire).indexOf(caseMemoire) + " | Contenu: Vide");
            }
        });

        // Ajouter les panneaux à ce panneau principal
        this.add(panelProgrammeA, BorderLayout.WEST);
        add(panelProgrammeB, BorderLayout.EAST);
        add(panelGrilleContainer, BorderLayout.CENTER);
        add(panelControle, BorderLayout.SOUTH);
    }
    public Mars getMars(){
        return this.mars;
    }

    public void mettreAJourCase(int adresse, Color couleur) {
        int index = adresse % TAILLE_MEMOIRE; // Gestion circulaire de la mémoire
        casesMemoire[index].setBackground(couleur);
        casesMemoire[index].setToolTipText("Adresse: " + adresse + " | Contenu: Modifié");
    }

    public void mettreAJourInstruction(String instruction) {
        instructionEnCours.setText(instruction);
    }

    // Méthodes pour obtenir les boutons et les zones de texte
    public JButton getGenererAButton() {
        return genererA;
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

   @Override
    public void mettreAJour() {
        Memoire memoire = mars.getMemoire();
        for (int i = 0; i < TAILLE_MEMOIRE; i++) {
            Instruction instr = memoire.lire(i);
            if (instr instanceof DAT && ((DAT) instr).estParDefaut()) {
                casesMemoire[i].setBackground(Color.GRAY); // Case vide
            } else {
                casesMemoire[i].setBackground(Color.BLACK); // Case occupée
                casesMemoire[i].setToolTipText("Adresse: " + i + " | " + instr.getClass().getSimpleName());
            }
        }
        repaint();
    }


  

}
