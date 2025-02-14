package corware;
import java.util.*;

public class Mars {
    private Memoire memoire;
    private List<ProgrammeRedCode> programmes;
    private Executeur executeur;

    public MARS() {
        this.memoire = new Memoire();
        this.programmes = new ArrayList<>();
        this.executeur = new Executeur(this);
    }

    public void chargerProgramme(ProgrammeRedCode programme) {
        programmes.add(programme);
    }

    public void executer() {
        for (ProgrammeRedCode programme : programmes) {
            executeur.executerProgramme(programme);
        }
    }

    public Memoire getMemoire() {
        return memoire;
    }
}
