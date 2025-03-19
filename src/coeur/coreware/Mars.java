package coeur.coreware;

import java.util.*;
import java.util.List;
import java.util.ArrayList;



public class Mars {
    private final Memoire memoire;
    public ListeProgrammes liste;
    public UniteControlle cu;

    public Mars(ListeProgrammes liste) {
        this.liste = liste;
        this.memoire = new Memoire(this.liste);
        this.cu = new UniteControlle(memoire,liste);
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