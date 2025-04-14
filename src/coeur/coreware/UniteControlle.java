package coeur.coreware;
import coeur.adressage.ModeDirect;
import coeur.instruction.*;
import java.util.ArrayList;
import java.util.Iterator;
import visualisation.*;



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

    public ProgrammeRedCode getProgrammeVanqueur(){
       return this.programmeVanqueur;
    }

    public boolean getJeuTerminer (){
        return this.jeuTerminer;
    }

    public int getNombreCycle(){
        return this.nombreCycle;
    }

    //Setters
    public void setProgrammeVanqueur (ProgrammeRedCode programmeVanqueur){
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
        if(liste.size() > 1){
            parcourireListeProgrammes(this.liste);
            this.nombreCycle=this.nombreCycle+1;
            System.out.println(this.nombreCycle);
        }else {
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

        notifierObservateurs(instr.toString());

        int prochaineAdresse = instr.execute(memoire, adresse, programme);

        if (prochaineAdresse != -8000) {
            int prochaineAdresseNormalisee = memoire.normaliserAdresse(prochaineAdresse);
            programme.fileAttente.ajouter(prochaineAdresseNormalisee);
        }
    }
 }


    public void verifierVainqueur(){
        if(this.liste.size()==1){
            setProgrammeVanqueur(this.liste.get(0));
        }
        else if (this.liste.size()==0){
            //setProgrammeVanqueur(null);
            System.out.println("Matche null");
        }
    }


}
