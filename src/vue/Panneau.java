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
    private JLabel instructionEnCours;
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


    public Panneau(Mars mars) {
        this.mars = mars;
        this.mars.getMemoire().ajouterObservateur(this);
        this.mars.getCU().ajouterObservateurInstruction(this);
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
        labelInstruction.setFont(new Font("Arial", Font.BOLD, 14));
        panelInstruction.add(labelInstruction, BorderLayout.NORTH);
        
        // Instruction centrée dans le panneau
        instructionEnCours = new JLabel("Aucune instruction", SwingConstants.CENTER);
        instructionEnCours.setFont(new Font("Courier New", Font.BOLD, 20));
        instructionEnCours.setOpaque(true);
        instructionEnCours.setBackground(Color.LIGHT_GRAY);
        instructionEnCours.setPreferredSize(new Dimension(600, 70));
        
        // Conteneur pour centrer le JLabel au milieu
        JPanel instructionCenterPanel = new JPanel(new GridBagLayout());
        instructionCenterPanel.add(instructionEnCours);
        
        panelInstruction.add(instructionCenterPanel, BorderLayout.CENTER);
        panelInstruction.setPreferredSize(new Dimension(600, 100));
        panelInstruction.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        
        // Panneau pour la grille mémoire et l'instruction
        JPanel panelGrilleContainer = new JPanel(new BorderLayout());
        panelGrilleContainer.add(scrollPane, BorderLayout.CENTER);
        panelGrilleContainer.add(panelInstruction, BorderLayout.SOUTH);

      // Panneau de contrôle (bas)
      JPanel panelControle = new JPanel();
      lancer = new JButton("Lancer");
      arreter = new JButton("Pause");
      reinitialiser = new JButton("Réinitialiser");
      panelControle.setPreferredSize(new Dimension(300,75));
  
      // Couleurs des boutons
      lancer.setBackground(new Color(0, 100, 0)); 
      lancer.setForeground(Color.WHITE);
      arreter.setBackground(Color.RED);
      arreter.setForeground(Color.WHITE);
      reinitialiser.setBackground(Color.BLUE);
      reinitialiser.setForeground(Color.WHITE);
  
      // Panneau pour les boutons (centré)
      JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER)); // Centrer les boutons
      buttonPanel.add(lancer);
      buttonPanel.add(arreter);
      buttonPanel.add(reinitialiser);
      panelControle.add(buttonPanel, BorderLayout.CENTER); // Centrer les boutons
  
      // Panneau pour la vitesse et slider
      JPanel vitessePanel = new JPanel();
      vitessePanel.setLayout(new BoxLayout(vitessePanel, BoxLayout.X_AXIS)); // Utilisation de BoxLayout pour placer horizontalement
  

      // Ajouter le label "Vitesse" à gauche
      labelVitesse = new JLabel("Vitesse", SwingConstants.CENTER);
      vitessePanel.add(labelVitesse);
  
      // Ajouter le slider de vitesse à droite
      sliderVitesse = new JSlider(JSlider.HORIZONTAL, 1, 1000, 100); 
      sliderVitesse.setPreferredSize(new Dimension(200, 50));
      sliderVitesse.setMajorTickSpacing(200);
      sliderVitesse.setMinorTickSpacing(50);
      sliderVitesse.setPaintTicks(true);
      sliderVitesse.setPaintLabels(true);
      vitessePanel.add(sliderVitesse); // Slider à droite
 
  
      panelControle.add(vitessePanel, BorderLayout.EAST); // Placer ce panel à droite du panneau de contrôle


      // Panneau pour le nombre de cycles (à gauche)
        JPanel cyclesPanel = new JPanel();
        cyclesPanel.setLayout(new BoxLayout(cyclesPanel, BoxLayout.X_AXIS));

        // Label "Cycles"
        labelCycles = new JLabel("Cycles", SwingConstants.CENTER);
        cyclesPanel.add(labelCycles);

        // Slider du nombre de cycles
        sliderCycles = new JSlider(JSlider.HORIZONTAL, 1, 100, 10); // de 1 à 100 cycles, par défaut 10
        sliderCycles.setPreferredSize(new Dimension(200, 50));
        sliderCycles.setMajorTickSpacing(20);
        sliderCycles.setMinorTickSpacing(5);
        sliderCycles.setPaintTicks(true);
        sliderCycles.setPaintLabels(true);

        cyclesPanel.add(sliderCycles);

        // Ajouter ce panneau à gauche
        panelControle.add(cyclesPanel, BorderLayout.WEST);

  
      // Ajouter le panneau de contrôle au bas de la fenêtre
      this.add(panelProgrammeA, BorderLayout.WEST);
      this.add(panelProgrammeB, BorderLayout.EAST);
      this.add(panelGrilleContainer, BorderLayout.CENTER);
      this.add(panelControle, BorderLayout.SOUTH);
  }
    
    
    public Mars getMars() {
        return this.mars;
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

    public int getVitesse() {
        return sliderVitesse.getValue();
    }

    public int getNombreCycles() {
        return sliderCycles.getValue();
    }
    

    // Méthode publique pour mettre à jour le label de la vitesse
    public void setVitesseLabel(String text) {
        labelVitesse.setText(text);
    }

    @Override
    public void mettreAJour() {
        Memoire memoire = mars.getMemoire();
        for (int i = 0; i < TAILLE_MEMOIRE; i++) {
            Instruction inst = memoire.lire(i);
            if (inst instanceof DAT && ((DAT) inst).getOrigineProgramme()==0) {
                casesMemoire[i].setBackground(Color.GRAY);
                casesMemoire[i].setToolTipText("Adresse: " + i + " | Contenu: Vide"+"original prog"+inst.getOrigineProgramme());
            } else {
                if(inst.getOrigineProgramme()==1){
                casesMemoire[i].setBackground(Color.RED);
                casesMemoire[i].setToolTipText("Adresse: " + i + " | Instruction: " + inst.toString() +"original prog"+ inst.getOrigineProgramme());
            }
            else if (inst.getOrigineProgramme()==2) {
                casesMemoire[i].setBackground(Color.BLUE);
                casesMemoire[i].setToolTipText("Adresse: " + i + " | Instruction: " + inst.toString()+"original prog"+inst.getOrigineProgramme());
            }
            }
        }
        repaint();
    }


    @Override
    public void mettreAJourInstruction(String instruction, int origine) {
        instructionEnCours.setText(instruction);

        // Définir la couleur de fond selon l’origine
        if (origine == 1) {
            instructionEnCours.setBackground(Color.RED);
            instructionEnCours.setForeground(Color.WHITE);
        } else if (origine == 2) {
            instructionEnCours.setBackground(Color.BLUE);
            instructionEnCours.setForeground(Color.WHITE);
        } else {
            instructionEnCours.setBackground(Color.LIGHT_GRAY);
            instructionEnCours.setForeground(Color.BLACK);
        }
    }



    
}
