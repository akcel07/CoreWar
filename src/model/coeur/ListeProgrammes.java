package model.coeur;


import java.util.ArrayList;
import java.util.Iterator;

/**
 * Liste gérant plusieurs programmes RedCode.
 */

public class ListeProgrammes implements Iterable<ProgrammeRedCode> {
    private final ArrayList<ProgrammeRedCode> programmes;

    public ListeProgrammes(){
        this.programmes = new ArrayList<>();
    }

    /**
     * Ajoute un programme à la liste.
     *
     * @param programme Programme à ajouter
     */

    public void ajouterProgramme(ProgrammeRedCode programme){
        this.programmes.add(programme);
    }

    /**
     * Supprime un programme de la liste.
     *
     * @param programme Programme à retirer
     */

    public void supprimerProgramme(ProgrammeRedCode programme){
        this.programmes.remove(programme);
    }

    /**
     * Retourne le nombre de programmes actuellement dans la liste.
     *
     * @return Le nombre de programmes
     */

    public int size() {
        return this.programmes.size();  // Retourne la taille de la liste
    }

    /**
     * Accède à un programme RedCode à un index donné.
     *
     * @return Le programme à l'index spécifié
     * @throws IndexOutOfBoundsException si l'index est invalide
     * @param index L'index du programme dans la liste
     */

    public ProgrammeRedCode getProgramme(int index) {
        return this.programmes.get(index);  // Retourne le programme à l'index spécifié
    }

     /**
     * Fournit un itérateur pour parcourir la liste des programmes.
     *
     * @return Un itérateur sur la liste
     */

    @Override
    public Iterator<ProgrammeRedCode> iterator() {
        return programmes.iterator();  // Retourne un Iterator sur la liste de programmes
    }

    /**
     * Supprime tous les programmes de la liste.
     */

    public void vider() {
        programmes.clear();  // Supprime tous les programmes chargés
    }


    public ArrayList<ProgrammeRedCode> getListe(){
        return this.programmes;
    }
    
}