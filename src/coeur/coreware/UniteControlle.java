package coeur.coreware;
import coeur.instruction.*;
import java.util.ArrayList;
import java.util.Iterator;



public class UniteControlle{
    public Memoire memoire;
    public ListeProgrammes liste;
    public ProgrammeRedCode programmeVanqueur;
    public ArrayList<ProgrammeRedCode> listePerdu;
    public int nombreCycle;

    public UniteControlle(Memoire memoire , ListeProgrammes liste){
        this.memoire=memoire;
        this.liste=liste;

        this.programmeVanqueur=null;

          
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



    public void executerCycle(int nombreCycle) {
        for (int i = 0 ; i< nombreCycle;i++ ) {
            parcourireListeProgrammes(this.liste);
            verifierVainqueur();
            }
    }

 //parcourire la liste des programme 
 public void parcourireListeProgrammes(ListeProgrammes liste){
    Iterator<ProgrammeRedCode> iterator = liste.iterator(); // Récupérer l'itérateur
    while (iterator.hasNext()) {
    ProgrammeRedCode programme = iterator.next(); // Récupérer chaque programme
    if (programme.fileAttente.estVide()){
        this.memoire.afficherMemoire();
    System.out.println("erreurs car tout la file d'attente est vide ");
    //listePerdu.add(programme);
    iterator.remove();
    }
    else {
    int adresse =programme.fileAttente.retirer();
    Instruction instr = this.memoire.lire(adresse);
    System.out.println("j'execute actullement l'adresse "+adresse);
    int prochaineAdresse = instr.execute(memoire,adresse,programme);
    System.out.println("la prochaine adresse a éxecuter "+prochaineAdresse);
    //programme.fileAttente.afficher();
    //this.memoire.afficherMemoire();
    if (prochaineAdresse != -8000) {
   
    
    int prochaineAdresseNormaliser =this.memoire.normaliserAdresse(prochaineAdresse);
    
    // System.out.println("La prochaine adresse a executer est "+prochaineAdresseNormaliser);
    programme.fileAttente.ajouter(prochaineAdresseNormaliser);
    programme.fileAttente.afficher();
    
    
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
