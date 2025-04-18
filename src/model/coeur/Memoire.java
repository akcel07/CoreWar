package model.coeur;

import model.adressage.*;
import model.instruction.*;
import controleur.ecouteurs.ModeleEcoutable;

import java.util.*;

/**
 * Représente la mémoire centrale de l’environnement CoreWar.
 * 
 * La mémoire est composée de 8000 cellules, chacune contenant une instruction RedCode.
 * Elle permet la lecture, l'écriture, l'initialisation, et le placement automatique
 * de programmes RedCode dans des zones libres.
 */



public class Memoire extends ModeleEcoutable  {
    private static final int TAILLE_MEMOIRE = 8000;
    public Instruction[] cellules;


    /**
     * Constructeur.
     * Initialise la mémoire avec des instructions DAT par défaut.
     */

    public Memoire() {
        this.cellules = new Instruction[TAILLE_MEMOIRE];
        initialiserMemoire();
    }

    /**
     * Remplit chaque cellule de la mémoire avec une instruction DAT par défaut.
     * Notifie les observateurs à la fin de l'initialisation.
     */


    public void initialiserMemoire() {
        for (int i = 0; i < TAILLE_MEMOIRE; i++) {
            cellules[i] = new DAT(0, 0,new ModeImmediat(0), new ModeImmediat(0), 0);
        }
        notifierObservateurs(); // On notifie une seule fois à la fin
    }


    /**
     * Écrit une instruction à une adresse mémoire donnée (après normalisation).
     *
     * @param adresse L'adresse en mémoire (peut être négative)
     * @param instruction L'instruction à écrire dans la mémoire
     */

    public void ecrire(int adresse, Instruction instruction) {
        int adr = normaliserAdresse(adresse);
        cellules[adr] = instruction;
        notifierObservateurs();
    }
    /**
     * Lit l'instruction présente à une adresse donnée (après normalisation).
     *
     * @param adresse L'adresse en mémoire à lire
     * @return L'instruction présente à cette adresse
     */

    public Instruction lire(int adresse) {
        int adr = normaliserAdresse(adresse);
        return cellules[adr];
    }

     /**
     * Normalise une adresse en la ramenant dans l'intervalle [0, TAILLE_MEMOIRE[.
     *
     * @param adresse L'adresse à normaliser
     * @return Une adresse valide dans la mémoire
     */


    public int normaliserAdresse(int adresse) {
        if (adresse < 0) {
            adresse = TAILLE_MEMOIRE + (adresse % TAILLE_MEMOIRE);
        }
        return adresse % TAILLE_MEMOIRE;
    }
    /**
     * Place un programme dans une zone libre de la mémoire.
     * Recherche un emplacement contigu où les instructions peuvent être stockées.
     *
     * @param programme Le programme RedCode à insérer
     * @return L'adresse de départ où le programme a été placé
     * @throws RuntimeException si aucune zone libre n’est trouvée
     */



       public int placerProgrammeEnMemoire(ProgrammeRedCode programme) {
        int tailleProgramme = programme.getSizeOfProgramme();
        int maxEssais = TAILLE_MEMOIRE / 2; // Évite les boucles inutiles
        Random random = new Random();
        HashSet<Integer> positionsTestees = new HashSet<>(); // Pour éviter les doublons
    
        int essais = 0;
        while (essais < maxEssais) {
            int adresseDepart = random.nextInt(TAILLE_MEMOIRE);
            
            // Vérifie si cette adresse a déjà été testée
            if (positionsTestees.contains(adresseDepart)) continue;
            positionsTestees.add(adresseDepart);
    
            if (!zoneMemoireOccupee(adresseDepart, tailleProgramme)) {
                int index = 0;
                Iterator<Instruction> it = programme.iterator();
                while (it.hasNext()) {
                    this.ecrire(adresseDepart + index, it.next());
                    index++;
                }
                return adresseDepart;
            }
            essais++;
        }
    
        throw new RuntimeException("Pas d’espace libre pour placer le programme !");
    }

    /**
     * Vérifie si une zone de mémoire est occupée.
     * Une zone est considérée comme libre uniquement si elle contient des DAT de programme d'origine 0.
     *
     * @param adresse Adresse de départ à tester
     * @param taille Nombre de cellules à vérifier
     * @return true si la zone est occupée, false si elle est libre
     */
    
    private boolean zoneMemoireOccupee(int adresse, int taille) {
        for (int i = 0; i < taille; i++) {
            Instruction instruction = this.lire((adresse + i) % TAILLE_MEMOIRE); // Wrap-around
            if (!(instruction instanceof DAT && ((DAT) instruction).getOrigineProgramme()==0)) {
                return true;
            }
        }
        return false;
    }
    
    /**
     * Remplit la mémoire avec une liste de programmes.
     * Chaque programme est placé automatiquement, et son pointeur d’exécution initial est ajouté à sa file d'attente.
     *
     * @param liste La liste des programmes RedCode à insérer en mémoire
     */


    public void remplirMemoire(ListeProgrammes liste) {
        Iterator<ProgrammeRedCode> iterator = liste.iterator();
       
    
        while (iterator.hasNext()) {
            ProgrammeRedCode programme = iterator.next();
            int pointeur = this.placerProgrammeEnMemoire(programme);
            //Color color = (numProgramme == 1) ? Color.RED : Color.BLUE;
    
            int index = 0;
            Iterator<Instruction> it = programme.iterator();
            while (it.hasNext()) {
                Instruction inst = it.next();
                //inst.setOrigineProgramme(numProgramme);
                this.ecrire(pointeur + index, inst);
                index++;
            }
    
            if (programme.fileAttente.estVide()) {
                programme.fileAttente.ajouter(pointeur);
            }
    
        }
    }

     /**
     * Affiche le contenu de chaque cellule mémoire dans la console (à des fins de débogage).
     */


    public void afficherMemoire() {
        for (int i = 0; i < TAILLE_MEMOIRE; i++) {
            System.out.println(cellules[i]);
        }
    }

    /**
     * Retourne la taille fixe de la mémoire.
     *
     * @return Le nombre total de cellules mémoire
     */
    
    public int getTaille() {
        return Memoire.TAILLE_MEMOIRE;  // Retourne la taille de la mémoire
    }
}
