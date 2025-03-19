package coeur.coreware;
import coeur.adressage.*;
import coeur.instruction.*;
import java.util.ArrayList;
import java.util.Iterator;

public class UniteControlle{
    public Memoire memoire;
    public ListeProgrammes liste;
    public ProgrammeRedCode programmeVanqueur;
    public ArrayList<ProgrammeRedCode> listePerdu;

    public UniteControlle(Memoire memoire , ListeProgrammes liste){
        this.memoire=memoire;
        this.liste=liste;
        this.programmeVanqueur=null;
        this.listePerdu = new ArrayList<>();
    }

    public ProgrammeRedCode getVanqueur(){
        return this.programmeVanqueur;
    }

    public void executerCycle(ListeProgrammes liste) {
        while (liste.size()>0) {
            parcourireListeProgrammes(liste);
            verifierVainqueur();
        }
        System.out.println(" Programme gagnant : " + programmeVanqueur.getNom());
    }

    //parcourire la liste des programme 
    public void parcourireListeProgrammes(ListeProgrammes liste){
        Iterator<ProgrammeRedCode> iterator = liste.iterator();  // Récupérer l'itérateur
        while (iterator.hasNext()) {
            ProgrammeRedCode programme = iterator.next();  // Récupérer chaque programme
            if (programme.fileAttente.estVide()){
                listePerdu.add(programme);
                iterator.remove();;
            }
            else {
            int adresse =programme.fileAttente.retirer();
            Instruction instr = this.memoire.lire(adresse);
            
            int prochaineAdresse = instr.execute(memoire,adresse,programme);
            if (prochaineAdresse != -1){
                System.out.println("La prochaine adresse a executer est "+prochaineAdresse);
                programme.fileAttente.ajouter(prochaineAdresse);
            }
            this.memoire.afficherMemoire();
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