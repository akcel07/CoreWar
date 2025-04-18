package model.coeur;

import java.util.ArrayList;
import java.util.Iterator;
import model.instruction.Instruction;


/**
 * Représente un programme RedCode, composé d'une liste d'instructions
 * et d'une file d'attente pour gérer l'exécution en mémoire.
 */


public class ProgrammeRedCode implements Iterable<Instruction> {
    public String nom;
    public int numeroProgramme;
    private final ArrayList<Instruction> programme;
    public FileAttente fileAttente ;
    public boolean estValide ;


    /**
     * Constructeur du programme.
     *
     * @param nom Nom du programme
     * @param numeroProgramme Identifiant unique du programme
     */

    public ProgrammeRedCode(String nom, int numeroProgramme) {
        this.nom =nom;
        this.programme = new ArrayList<>();
        this.fileAttente =new FileAttente();
        this.numeroProgramme = numeroProgramme;
        this.estValide=false;
    }


    /**
     * Retourne la liste des instructions du programme.
     *
     * @return Liste d'instructions RedCode
     */
    public ArrayList<Instruction> getProgramme(){
        return this.programme;
    }

    /**
     * Retourne le nom du programme.
     *
     * @return Nom du programme
     */

    public String getNom(){
        return this.nom;
    }

    /**
     * Définit un nouveau nom pour le programme.
     *
     * @param nom Le nouveau nom à attribuer
     */

    public void setNom(String nom){
        this.nom=nom;
    }
     /**
     * Vérifie si le programme est valide (toutes les instructions sont valides).
     *
     * @return true si le programme est valide, sinon false
     */

    public boolean getEstValide (){
        return this.estValide;
    }

     /**
     * Définit si le programme est valide ou non.
     *
     * @param estValide true si valide, false sinon
     */

    public void setEstValid(boolean estValide){
        this.estValide=estValide;
    }

    public int getNumeroProgramme(){
        return this.numeroProgramme;
    }
   /**
     * Permet d'itérer sur les instructions du programme.
     *
     * @return Un itérateur sur la liste des instructions
     */


    @Override
    public Iterator<Instruction> iterator() {
        return programme.iterator();  // Retourne un Iterator sur la liste
    }


    /**
     * Ajoute une instruction à la fin du programme.
     *
     * @param instruction L'instruction à ajouter
     * @throws IllegalArgumentException si l'instruction est nulle
     */


    public void ajouterInstruction(Instruction instruction) {
        if (instruction == null) {
            throw new IllegalArgumentException("L'instruction ne peut pas être nulle.");
        }
        this.programme.add(instruction);
    }

    /**
     * Récupère l'instruction à l'index spécifié dans le programme.
     *
     * @param index L'index de l'instruction à récupérer (doit être compris entre 0 et programme.size() - 1)
     * @return L'instruction située à la position spécifiée
     * @throws IndexOutOfBoundsException si l'index est invalide
     */

    public Instruction getInstruction (int index ){
        return this.programme.get(index);
    }

    /**
 * Remplace l'instruction située à l'index spécifié par une nouvelle instruction.
 *
 * @param index L'index de l'instruction à modifier (doit être compris entre 0 et programme.size() - 1)
 * @param inst La nouvelle instruction à placer à cette position (ne doit pas être null)
 * @throws IndexOutOfBoundsException si l'index est invalide
 * @throws IllegalArgumentException si l'instruction passée est null
 */

    public void setInstruction(int index,Instruction inst){
    this.programme.set(index,inst);
    }

    /**
     * Retourne la taille actuelle du programme.
     *
     * @return Le nombre d'instructions dans le programme
     */


    
    public int getSizeOfProgramme(){
        return this.programme.size();
    }

    /**
     * Vérifie si toutes les instructions du programme sont correctes.
     * Si au moins une instruction est incorrecte, le programme est invalide.
     */

     public void estValide() {
        for (Instruction instruction : programme) {
            if (!instruction.getCorrecte()) {
                this.setEstValid(false);
                return; // Dès qu'une instruction est invalide, on arrête
            }
        }
        setEstValid(true);
    }

     /**
     * Affiche le contenu du programme en tant que chaîne (pour débogage).
     *
     * @return Chaîne représentant toutes les instructions du programme
     */

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("ProgrammeRedCode:\n");
        for (Instruction instruction : programme) {
            sb.append(instruction.toString()).append("\n");
        }
        return sb.toString();
    }

    /**
     * Crée une copie indépendante du programme RedCode.
     *
     * @return Une nouvelle instance contenant une copie profonde des instructions et de la file d'attente
     */
    
    public ProgrammeRedCode copier() {
        ProgrammeRedCode copie = new ProgrammeRedCode(this.nom, this.numeroProgramme);
        for (Instruction i : this.programme) {
            copie.ajouterInstruction(i.clone());
        }
        copie.fileAttente = this.fileAttente.clone(); // si FileAttente supporte le clonage
        return copie;
    }
    


} 

