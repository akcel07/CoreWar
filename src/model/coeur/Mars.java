package model.coeur;

/**
 * Classe principale représentant l'environnement de simulation CoreWar.
 * 
 * Elle encapsule :
 * <ul>
 *   <li>La mémoire centrale (Memoire)</li>
 *   <li>La liste des programmes RedCode chargés (ListeProgrammes)</li>
 *   <li>L'unité de contrôle responsable de l'exécution (UniteControlle)</li>
 * </ul>
 */


public class Mars {
    private final Memoire memoire;
    public ListeProgrammes liste;
    public UniteControlle cu;

    

    public Mars() {
        this.liste = new ListeProgrammes();
        this.memoire = new Memoire();
        this.cu = new UniteControlle(this.memoire,this.liste);
    }

    //Getters 
    public ListeProgrammes getListeProgrammes(){
        return this.liste;
    }
    public Memoire getMemoire() {
        return memoire;
    }
    public UniteControlle getCU(){
        return this.cu ; 
    }

    

}