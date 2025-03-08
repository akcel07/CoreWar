
package coreware;

import java.util.*;
import java.util.List;
import java.util.ArrayList;


public class Mars {
    private final Memoire memoire;
    private final List<ProgrammeRedCode> programmes;
    private final Executeur executeur;
    private boolean jeuTermine;

    public Mars() {
        this.memoire = new Memoire();
        this.programmes = new ArrayList<>();
        this.executeur = new Executeur(this);
        this.jeuTermine = false;
    }

    public void chargerProgramme(ProgrammeRedCode programme) {
        programmes.add(programme);
    }

    public void executer() {
        for (ProgrammeRedCode programme : programmes) {
            executeur.initialiserProcessus(programme);
        }

        while (!jeuTermine) {
            jeuTermine = executeur.executerCycle();
        }

        System.out.println("Le jeu est terminé !");
    }

    public Memoire getMemoire() {
        return memoire;
    }


    public Executeur getExecuteur() {
        return executeur;
    }
}