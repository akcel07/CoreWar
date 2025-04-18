package vue;

import javax.swing.*;
import java.awt.*;

/**
 * Fenêtre principale de l'application graphique CoreWar.
 * 
 * Elle configure la fenêtre Swing avec un panneau central représentant
 * l'interface utilisateur (mémoire, commandes, programmes...).
 */
public class FenetrePrincipale extends JFrame {

    /**
     * Constructeur de la fenêtre principale.
     *
     * @param panneau Le panneau principal à afficher dans la fenêtre
     */
    public FenetrePrincipale(Panneau panneau) {
        this.setTitle("CoreWar Simulation");
        this.setSize(1100, 1000);
        this.setLayout(new BorderLayout());
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLocationRelativeTo(null);

        // Ajouter le panneau à la fenêtre
        this.add(panneau);

        this.setVisible(true);
    }
}
