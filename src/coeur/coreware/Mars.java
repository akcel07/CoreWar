package coeur.coreware;

import java.util.*;
import java.util.List;
import java.util.ArrayList;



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