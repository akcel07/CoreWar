package coeur.coreware;
import coeur.instruction.*;
import coeur.adressage.*;
import java.util.*;
import java.util.Random;
import java.util.Observable;





public class Memoire extends Observable  {
    private static final int TAILLE_MEMOIRE = 8000;
    private final Instruction[] cellules;
    public ListeProgrammes liste;

    public Memoire(ListeProgrammes liste) {
        this.cellules = new Instruction[TAILLE_MEMOIRE];
        initialiserMemoire();
        this.liste =liste;
        this.remplirMemoire(this.liste);
    }

    //Getters

     // Initialise la mémoire avec des instructions DAT par défaut
    private void initialiserMemoire() {
        for (int i = 0; i < TAILLE_MEMOIRE; i++) {
        this.ecrire(i, new DAT(0, new ModeDirect(0), true)); // Indique que c'est un DAT par défaut
    }
    }


    // Écriture en mémoire
    public void ecrire(int adresse, Instruction instruction) {
        int adr = normaliserAdresse(adresse);
        cellules[adr] = instruction;
        setChanged();  // Indique qu'il y a eu un changement
        notifyObservers();  // Notifie tous les observateurs (ex: la Vue)
    }

    // Lecture sécurisée en mémoire
    public Instruction lire(int adresse) {
        int adr = normaliserAdresse(adresse);
        return cellules[adr];
    }

    // Normalisation d'adresse avec vérification
    private int normaliserAdresse(int adresse) {
        if (adresse < 0) {
            adresse = TAILLE_MEMOIRE + (adresse % TAILLE_MEMOIRE);
        }
        return adresse % TAILLE_MEMOIRE;
    }
       // Place un programme en mémoire et retourne l'adresse de départ
    public int placerProgrammeEnMemoire(ProgrammeRedCode programme) {
        int adresseDepart;
        //System.out.println("ca passe il virifie si cette zonne est occuper ");
        do {
            adresseDepart = new Random().nextInt(TAILLE_MEMOIRE);
        }
         while (zoneMemoireOccupee(adresseDepart, programme.getSizeOfProgramme()));
        
        int index = 0;
        Iterator<Instruction> it = programme.iterator();
        while (it.hasNext()) {
            this.ecrire(adresseDepart + index, it.next());
            index++;
        }

        return adresseDepart;
    }

    private boolean zoneMemoireOccupee(int adresse, int taille) {
        for (int i = 0; i < taille; i++) {
            Instruction instruction = this.lire(adresse);
            // Vérifie si l'instruction n'est pas un DAT 0 "par défaut"
            if (!(instruction instanceof DAT && ((DAT) instruction).estParDefaut())) {
                return true; // Zone occupée
                }
            }
        return false;
    }

       // Remplir la mémoire avec les programmes de ListeProgrammes
    public void remplirMemoire(ListeProgrammes liste){
        Iterator<ProgrammeRedCode> iterator = liste.iterator();  // Récupérer l'itérateur
        while (iterator.hasNext()) {
            ProgrammeRedCode programme = iterator.next();  // Récupérer chaque programme
            int pointeur =this.placerProgrammeEnMemoire(programme);  // Placer dans la mémoire
            System.out.println("Le programme commance à l'adresse : "+pointeur);
            if (programme.fileAttente.estVide()){
                programme.fileAttente.ajouter(pointeur);
                programme.fileAttente.afficher();
                System.out.println("Adresse "+pointeur+" est ajouter a la fille d'attente ");
            }
        }
    }

    public void afficherMemoire() {
        for (int i = 0; i < TAILLE_MEMOIRE; i++) {
            Instruction instruction = cellules[i];

                String instructionStr = instruction.getClass().getSimpleName();
                if (instruction.hasSecondOperand()) {
                    instructionStr += " " + instruction.getOperandeA() + " " + instruction.getOperandeB();
                } else {
                    instructionStr += " " + instruction.getOperandeA();
                }
                System.out.println(i + " : " + instructionStr);
            
        }
    }

    public int getTaille() {
        return Memoire.TAILLE_MEMOIRE;  // Retourne la taille de la mémoire
    }
}
