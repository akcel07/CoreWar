package model.coeur;

import model.instruction.*;
import controleur.ecouteurs.ModeleEcoutable;

import java.util.ArrayList;
import java.util.Iterator;


/**
 * Représente l’unité de contrôle centrale de l’environnement CoreWar.
 * 
 * Elle est responsable de l’exécution des instructions des programmes,
 * du suivi du nombre de cycles, de la gestion de la fin du jeu
 * et de la détection du programme vainqueur.
 */


public class UniteControlle extends ModeleEcoutable{
    public Memoire memoire;
    public ListeProgrammes liste;
    public ProgrammeRedCode programmeVanqueur;
    public ArrayList<ProgrammeRedCode> listePerdu;
    public int nombreCycle;
    public boolean jeuTerminer ; 

     /**
     * Initialise une unité de contrôle avec la mémoire et la liste des programmes à exécuter.
     *
     * @param memoire La mémoire utilisée
     * @param liste La liste des programmes à faire exécuter
     */

    public UniteControlle(Memoire memoire , ListeProgrammes liste){
        this.memoire=memoire;
        this.liste=liste;
        this.programmeVanqueur=null;
        this.jeuTerminer = false ;
        this.nombreCycle=0;
          
    }

        // ============================
    // Getters
    // ============================

    /**
     * Retourne la mémoire utilisée par cette unité de contrôle.
     *
     * @return Instance de la mémoire
     */
    public Memoire getMemoire() {
        return memoire;
    }


    /**
     * Retourne la liste actuelle des programmes en cours d’exécution.
     *
     * @return Liste des programmes actifs
     */


    public ListeProgrammes getListe() {
        return liste;
    }

    /**
     * Retourne le programme vainqueur si déterminé.
     *
     * @return Le programme gagnant, ou null s'il n'y en a pas
     */

    public ProgrammeRedCode getProgrammeVainqueur(){
       return this.programmeVanqueur;
    }

    /**
     * Indique si la partie est terminée.
     *
     * @return true si le jeu est fini, sinon false
     */

    public boolean getJeuTerminer (){
        return this.jeuTerminer;
    }

     /**
     * Retourne le nombre total de cycles exécutés jusqu'à présent.
     *
     * @return Nombre de cycles
     */

    public int getNombreCycle(){
        return this.nombreCycle;
    }

    // ============================
    // Setters
    // ============================

    /**
     * Définit le programme vainqueur.
     *
     * @param programmeVanqueur Le programme déclaré gagnant
     */


    public void setProgrammeVainqueur (ProgrammeRedCode programmeVanqueur){
        this.programmeVanqueur=programmeVanqueur;
    }

    

    public void setJeuTerminer (boolean jeuTerminer){
        this.jeuTerminer = jeuTerminer;
    }

    /**
     * Définit la mémoire utilisée par l’unité de contrôle.
     *
     * @param memoire Nouvelle instance de mémoire
     */
    

        public void setMemoire(Memoire memoire) {
        this.memoire = memoire;
    }

     /**
     * Définit la liste des programmes à exécuter.
     *
     * @param liste Nouvelle liste de programmes
     */

    public void setListe(ListeProgrammes liste) {
        this.liste = liste;
    }

    /**
     * Met à jour le nombre de cycles exécutés.
     *
     * @param nombreCycle Nombre total de cycles à fixer
     */

    public void setNombreCycle(int nombreCycle){
        this.nombreCycle=nombreCycle;


    }


    // ============================
    // Exécution
    // ============================

    /**
     * Exécute un cycle unique d’instructions.
     */
    public void executerCycle() {
        executerCycle(1);
    }

    /**
     * Exécute plusieurs cycles d’instructions.
     * Arrête l'exécution si un seul programme reste actif.
     *
     * @param nombreCycle Nombre de cycles à exécuter
     */
    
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
    



 /**
     * Parcourt tous les programmes et exécute une instruction pour chacun,
     * si leur file d'attente n’est pas vide.
     *
     * @param liste La liste des programmes à exécuter
     */

 public void parcourireListeProgrammes(ListeProgrammes liste) {
    Iterator<ProgrammeRedCode> iterator = liste.iterator();

    while (iterator.hasNext()) {
        ProgrammeRedCode programme = iterator.next();

        if (programme.fileAttente.estVide()) {
            iterator.remove();
            continue;
        }

        int adresse = programme.fileAttente.retirer();
        Instruction instr = memoire.lire(adresse);
        instr.setOrigineProgramme(programme.getNumeroProgramme());
        

        notifierObservateurs(instr.toString(),instr.getOrigineProgramme());

        int prochaineAdresse = instr.execute(memoire, adresse, programme);

        if (prochaineAdresse != Instruction.TERMINER) {
            int prochaineAdresseNormalisee = memoire.normaliserAdresse(prochaineAdresse);
            programme.fileAttente.ajouter(prochaineAdresseNormalisee);
        }
    }
 }

 /**
     * Vérifie s’il reste un programme encore actif et le désigne comme vainqueur.
     * Affiche "Matche nul" si aucun ne reste.
     */


    public void verifierVainqueur(){
        if(this.liste.size()==1){
            setProgrammeVainqueur(this.liste.getProgramme(0));
        }
        else if (this.liste.size()==0){
            //setProgrammeVanqueur(null);
            System.out.println("Matche null");
        }
    }


}
