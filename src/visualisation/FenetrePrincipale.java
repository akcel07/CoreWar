package visualisation;

import javax.swing.*;
import java.awt.*;

public class FenetrePrincipale extends JFrame {
    public FenetrePrincipale(Panneau panneau) {
        this.setTitle("CoreWar Simulation");
        this.setSize(1150, 800);
        this.setLayout(new BorderLayout());
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLocationRelativeTo(null);

        // Ajouter le panneau à la fenêtre
        this.add(panneau, BorderLayout.CENTER);
        
        this.setVisible(true);
    }
}
