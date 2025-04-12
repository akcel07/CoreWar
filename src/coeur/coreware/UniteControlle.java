package coeur.coreware;
import coeur.adressage.ModeDirect;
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
 public void parcourireListeProgrammes(ListeProgrammes liste) {
    Iterator<ProgrammeRedCode> iterator = liste.iterator();

    while (iterator.hasNext()) {
        ProgrammeRedCode programme = iterator.next();

        if (programme.fileAttente.estVide()) {
            this.memoire.afficherMemoire();
            iterator.remove(); // Le programme est éliminé
        } else {
            int adresse = programme.fileAttente.retirer();
            Instruction instr = this.memoire.lire(adresse);
            int prochaineAdresse = instr.execute(memoire, adresse, programme);

            // 🔥 CAS SPÉCIAL : SPL exécuté, on ajoute le père PUIS le fils
            if (instr instanceof SPL && prochaineAdresse == -8001) {
                int adressePere = memoire.normaliserAdresse(adresse + 1);
                int adresseFils = memoire.normaliserAdresse(((SPL) instr).getSpawnTarget());

                programme.fileAttente.ajouter(adressePere); // le père (MOV)
                programme.fileAttente.ajouter(adresseFils); // le fils (SPL)
                int prochaine = programme.fileAttente.consulterPremier();
                System.out.println("🧠 Prochaine adresse à exécuter je suis dans spl : " + prochaine);
                continue;
            }

            // Cas standard
            if (prochaineAdresse != -8000) {
                int prochaineAdresseNormalisee = memoire.normaliserAdresse(prochaineAdresse);
                Instruction cible = memoire.lire(prochaineAdresseNormalisee);

                Instruction instructionAPlacer;
               this.memoire.afficherMemoire();

                if (cible instanceof DAT && ((DAT) cible).estParDefaut()) {
                    instructionAPlacer = new DAT(
                        0, 0,
                        new ModeDirect(0),
                        new ModeDirect(0),
                        false,
                        instr.getOrigineProgramme()
                    );
                } else {
                    instructionAPlacer = cible.clone();
                    instructionAPlacer.setOrigineProgramme(instr.getOrigineProgramme());
                }

                memoire.ecrire(prochaineAdresseNormalisee, instructionAPlacer);
                programme.fileAttente.ajouter(prochaineAdresseNormalisee);
                programme.fileAttente.afficher();
                int prochaine = programme.fileAttente.consulterPremier();
                System.out.println("🧠 Prochaine adresse à exécuter je suis dans l ut : " + prochaine);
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
