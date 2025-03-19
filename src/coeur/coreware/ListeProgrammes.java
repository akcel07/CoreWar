package coeur.coreware;
import coeur.adressage.*;
import coeur.instruction.*;

import java.util.ArrayList;
import java.util.Iterator;

public class ListeProgrammes implements Iterable<ProgrammeRedCode> {
    private final ArrayList<ProgrammeRedCode> programmes;

    public ListeProgrammes(){
        this.programmes = new ArrayList<>();
    }

    public void ajouterProgramme(ProgrammeRedCode programme){
        this.programmes.add(programme);
    }

    public void supprimerProgramme(ProgrammeRedCode programme){
        this.programmes.remove(programme);
    }

    public int size() {
        return this.programmes.size();  // Retourne la taille de la liste
    }

    public ProgrammeRedCode get(int index) {
        return this.programmes.get(index);  // Retourne le programme à l'index spécifié
    }

    @Override
    public Iterator<ProgrammeRedCode> iterator() {
        return programmes.iterator();  // Retourne un Iterator sur la liste de programmes
    }

    public void vider() {
        programmes.clear();  // Supprime tous les programmes chargés
    }
}