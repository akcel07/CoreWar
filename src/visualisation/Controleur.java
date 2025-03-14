package visualisation; 
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;
import coeur.coreware.*;



public class Controleur {
    private Memoire memoire;
    private JTextArea programmeA;
    private JTextArea programmeB;

    public Controleur(Memoire memoire, JButton lancer, JButton arreter, JTextArea programmeA, JTextArea programmeB) {
        this.memoire = memoire;
        this.programmeA = programmeA;
        this.programmeB = programmeB;

        lancer.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.out.println("Lancement des programmes...");
                // Ici, on pourrait charger les programmes dans la mémoire
            }
        });

        arreter.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.out.println("Arrêt du jeu !");
            }
        });
    }
}
