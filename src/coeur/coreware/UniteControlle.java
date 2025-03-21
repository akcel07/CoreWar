package coeur.coreware;
import coeur.adressage.*;
import coeur.instruction.*;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import visualisation.Controleur;


public class UniteControlle{
    public Memoire memoire;
    public ListeProgrammes liste;
    public ProgrammeRedCode programmeVanqueur;
    public ArrayList<ProgrammeRedCode> listePerdu;
    private Controleur controleur;
    public boolean enExecution;

    public UniteControlle(Memoire memoire , ListeProgrammes liste){
        this.memoire=memoire;
        this.liste=liste;
        this.controleur = controleur;  
        this.programmeVanqueur=null;
        this.enExecution=false;
          
    }

        // Getters
    public Memoire getMemoire() {
        return memoire;
    }

    public ListeProgrammes getListe() {
        return liste;
    }
        // Setters
    public void setMemoire(Memoire memoire) {
        this.memoire = memoire;
    }

    public void setListe(ListeProgrammes liste) {
        this.liste = liste;
    }


    public ProgrammeRedCode getVanqueur(){
       return this.programmeVanqueur;
    }

        //Setters 
        public void setEnExecution(boolean enExecution){
            this.enExecution = enExecution;
        }

    public synchronized void executerCycle(boolean enExecution) {
        if (!enExecution) {
            System.out.println("Simulation en pause...");
            return;
        }
        while (this.liste.size() > 0 && enExecution) {
            parcourireListeProgrammes(this.liste);
            verifierVainqueur();
            
            // Ajoute un mécanisme pour gérer les pauses si nécessaire
            if (!enExecution) {
                try {
                    wait();  // Attend une notification pour reprendre
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        }
    }

    //parcourire la liste des programme 
   public void parcourireListeProgrammes(ListeProgrammes liste){
        Iterator<ProgrammeRedCode> iterator = liste.iterator();  // Récupérer l'itérateur
        while (iterator.hasNext()) {
            ProgrammeRedCode programme = iterator.next();  // Récupérer chaque programme
            if (programme.fileAttente.estVide()){
                programme.fileAttente.afficher();
                System.out.println("erreurs car tout la file d'attente est vide ");
                //listePerdu.add(programme);
                iterator.remove();
            }
            else {
            int adresse =programme.fileAttente.retirer();
            Instruction instr = this.memoire.lire(adresse);
            
            int prochaineAdresse = instr.execute(memoire,adresse,programme);
            int prochaineAdresseNormaliser =this.memoire.normaliserAdresse(prochaineAdresse);
            if (prochaineAdresseNormaliser != -1){
                System.out.println("La prochaine adresse a executer est "+prochaineAdresseNormaliser);
                programme.fileAttente.ajouter(prochaineAdresseNormaliser);
                //this.memoire.afficherMemoire();
                
            }
            
            }
        }
    }

    public void verifierVainqueur(){
        if(this.liste.size()==1){
            this.programmeVanqueur=this.liste.get(0);
        }
        else if (this.liste.size()==0){
            System.out.println("Matche null");
        }
    }


}