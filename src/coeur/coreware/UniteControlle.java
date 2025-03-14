package coeur.coreware;
import coeur.instruction.*;
import coeur.adressage.*;
import java.util.Iterator;

public class UniteControlle{
    public Memoire memoire;
    public ListeProgrammes liste;

    public UniteControlle(Memoire memoire , ListeProgrammes liste){
        this.memoire=memoire;
        this.liste=liste;
        this.executerCycle(this.liste);
    }

    public void executerCycle(ListeProgrammes liste){
        int n = 5;
        System.out.println("un test de "+n+" cycle de  ");
        for(int i = 0 ; i<n;i++){
            System.out.println("\nCycle numero "+ i);
            parcourireListeProgrammes(liste);   
        }
    }

    //parcourire la liste des programme 
    public void parcourireListeProgrammes(ListeProgrammes liste){
        Iterator<ProgrammeRedCode> iterator = liste.iterator();  // Récupérer l'itérateur
        while (iterator.hasNext()) {
            ProgrammeRedCode programme = iterator.next();  // Récupérer chaque programme
            int adresse =this.teteDeLaFile(programme);
            Instruction instr = this.memoire.lire(adresse);
            
            int prochaineAdresse = instr.execute(memoire,adresse,programme);
            this.memoire.afficherMemoire();
            if (prochaineAdresse != -1){
            System.out.println("La prochaine adresse a executer est "+prochaineAdresse);
            this.miseAJourFile(programme,prochaineAdresse);
            }
            else{
                System.out.println("--On va pas remplir la file et on va retirer le premier element ");
                programme.fileAttente.retirer();
            }
        }
    }

    //récuperer le prmier element de la file d'attente 
    public int teteDeLaFile(ProgrammeRedCode programme){
        return  programme.fileAttente.consulterPremier();
    }
    //Mise a jours de la file d'attente de chaque programme 
    public void miseAJourFile(ProgrammeRedCode programme , int prochaineAdresse){
        if (prochaineAdresse == -1 || programme.fileAttente.estVide()){
            //System.out.println("le programme execute pas DAT 0 \n et la file d'attente de programme est pas vide ");
            liste.supprimerProgramme(programme);
            //System.out.println("Programme supprimer ");
            System.out.println("le programme meure ");
        }
        else{
            //System.out.println("le programme execute pas DAT 0 \n oubien la file d'attente de programme n'est pas vide ");               
            programme.fileAttente.ajouter(prochaineAdresse);
            System.out.println("ajouter la prochaine adresse a la file d'attente \n l affichage de la file d attente apres l ajout de la prouchaine adresse ");
            programme.fileAttente.afficher();
            System.out.println("affichage de la file d attente apres le mise a jours ");
            programme.fileAttente.retirer();
            programme.fileAttente.afficher();
        }
    }
    

    //Mise a jours de la liste des programmes 

        //*verifie si la file d'attente est vide 



    //
}