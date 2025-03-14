package visualisation; 
import javax.swing.*;
import coeur.coreware.*;
import java.awt.BorderLayout;
import coeur.coreware.*;



public class FenetrePrincipale extends JFrame {
    public FenetrePrincipale() {
        Memoire memoire = new Memoire(new ListeProgrammes());
        Vue Vue = new Vue();
        memoire.addObserver(Vue);

        JTextArea programmeA = new JTextArea(5, 20);
        JTextArea programmeB = new JTextArea(5, 20);
        JButton lancer = new JButton("Lancer");
        JButton arreter = new JButton("Arrêter");

        Controleur controleur = new Controleur(memoire, lancer, arreter, programmeA, programmeB);

        JPanel panelCommandes = new JPanel();
        panelCommandes.add(new JLabel("Programme A"));
        panelCommandes.add(programmeA);
        panelCommandes.add(new JLabel("Programme B"));
        panelCommandes.add(programmeB);
        panelCommandes.add(lancer);
        panelCommandes.add(arreter);

        this.setLayout(new BorderLayout());
        this.add(Vue, BorderLayout.CENTER);
        this.add(panelCommandes, BorderLayout.SOUTH);

        this.setTitle("CoreWar - Simulation");
        this.setSize(500, 400);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setVisible(true);
    }

    public static void main(String[] args) {
        new FenetrePrincipale();
    }
}
