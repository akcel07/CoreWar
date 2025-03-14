package visualisation; 
import javax.swing.*;
import java.awt.*;
import java.util.Observable;
import java.util.Observer;
import coeur.coreware.*;



public class Vue extends JPanel implements Observer {
    private JLabel[] casesMemoire;
    private static final int TAILLE_MEMOIRE = 8000;

    public Vue() {
        this.setLayout(new GridLayout(5, 4));  // Grille 5x4
        casesMemoire = new JLabel[TAILLE_MEMOIRE];

        for (int i = 0; i < TAILLE_MEMOIRE; i++) {
            casesMemoire[i] = new JLabel("DAT");
            casesMemoire[i].setBorder(BorderFactory.createLineBorder(Color.BLACK));
            casesMemoire[i].setHorizontalAlignment(SwingConstants.CENTER);
            this.add(casesMemoire[i]);
        }
    }

    @Override
    public void update(Observable o, Object arg) {
        if (o instanceof Memoire) {
            Memoire memoire = (Memoire) o;
            for (int i = 0; i < TAILLE_MEMOIRE; i++) {
                casesMemoire[i].setText(memoire.lire(i).getClass().getSimpleName());
            }
        }
    }
}
