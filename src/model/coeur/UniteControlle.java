package model.coeur;

import model.instruction.*;
import controleur.ecouteurs.ModeleEcoutable;

import java.util.ArrayList;
import java.util.Iterator;



public class UniteControlle extends ModeleEcoutable{
    public Memoire memoire;
    public ListeProgrammes liste;
    public ProgrammeRedCode programmeVanqueur;
    public ArrayList<ProgrammeRedCode> listePerdu;
    public int nombreCycle;
    public boolean jeuTerminer ; 

    public UniteControlle(Memoire memoire , ListeProgrammes liste){
        this.memoire=memoire;
        this.liste=liste;
        this.programmeVanqueur=null;
        this.jeuTerminer = false ;
        this.nombreCycle=0;
          
    }

        // Getters
    public Memoire getMemoire() {
        return memoire;
    }

    public ListeProgrammes getListe() {
        return liste;
    }

    public ProgrammeRedCode getProgrammeVainqueur(){
       return this.programmeVanqueur;
    }

    public boolean getJeuTerminer (){
        return this.jeuTerminer;
    }

    public int getNombreCycle(){
        return this.nombreCycle;
    }

    //Setters
    public void setProgrammeVainqueur (ProgrammeRedCode programmeVanqueur){
        this.programmeVanqueur=programmeVanqueur;
    }

    public void setJeuTerminer (boolean jeuTerminer){
        this.jeuTerminer = jeuTerminer;
    }

        public void setMemoire(Memoire memoire) {
        this.memoire = memoire;
    }

    public void setListe(ListeProgrammes liste) {
        this.liste = liste;
    }

    public void setNombreCycle(int nombreCycle){
        this.nombreCycle=nombreCycle;


    }
    public void executerCycle() {
        executerCycle(1);
    }
    
    public void executerCycle(int nombreCycle) {
        for (int i = 0; i < nombreCycle && liste.size() > 1; i++) {
            parcourireListeProgrammes(this.liste);
            this.nombreCycle++;
        }
    
        if (liste.size() <= 1) {
            setJeuTerminer(true);
            verifierVainqueur();
        }
    }
    



 //parcourire la liste des programme 
 public void parcourireListeProgrammes(ListeProgrammes liste) {
    Iterator<ProgrammeRedCode> iterator = liste.iterator();

    while (iterator.hasNext()) {
        ProgrammeRedCode programme = iterator.next();

        if (programme.fileAttente.estVide()) {
            //this.memoire.afficherMemoire();
            iterator.remove();
            continue;
        }

        int adresse = programme.fileAttente.retirer();
        Instruction instr = memoire.lire(adresse);
        //memoire.afficherMemoire();

        notifierObservateurs(instr.toString(),instr.getOrigineProgramme());

        int prochaineAdresse = instr.execute(memoire, adresse, programme);

        if (prochaineAdresse != -8000) {
            int prochaineAdresseNormalisee = memoire.normaliserAdresse(prochaineAdresse);
            programme.fileAttente.ajouter(prochaineAdresseNormalisee);
        }
    }
 }


    public void verifierVainqueur(){
        if(this.liste.size()==1){
            setProgrammeVainqueur(this.liste.get(0));
        }
        else if (this.liste.size()==0){
            //setProgrammeVanqueur(null);
            System.out.println("Matche null");
        }
    }


}
