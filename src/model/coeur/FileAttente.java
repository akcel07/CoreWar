package model.coeur;

import java.util.LinkedList;
import java.util.Queue;

/**
 * Représente une file d'attente FIFO pour les adresses d'instructions.
 */

public class FileAttente {
    private Queue<Integer> queue;

    // Constructeur
    public FileAttente() {
        this.queue = new LinkedList<>();
    }

     /**
     * Ajoute une adresse à la file.
     *
     * @param adresse L'adresse à ajouter
     */
    public void ajouter(int adresse) {
        queue.add(adresse);
    }

    /**
     * Retire et retourne l'adresse en tête de file.
     *
     * @return L'adresse retirée, ou -1 si la file est vide
     */
    public int retirer() {
        if (queue.isEmpty()) {
            System.out.println("La file est vide !");
            return -1;  // Valeur spéciale indiquant une file vide
        }
        return queue.poll();
    }

    /**
     * Consulte l'adresse en tête sans la retirer.
     *
     * @return L'adresse en tête, ou -1 si vide
     */

    public int consulterPremier() {
        return queue.isEmpty() ? -1 : queue.peek();
    }

    /**
     * Vérifie si la file est vide.
     *
     * @return true si vide, false sinon
     */
    public boolean estVide() {
        return queue.isEmpty();
    }

    /**
     * Affiche le contenu de la file sur la console.
     */
    public void afficher() {
        System.out.println("Contenu de la file : " + queue);
    }

    /**
     * Retourne la taille actuelle de la file.
     *
     * @return Le nombre d'adresses dans la file
     */
    public int taille() {
        return queue.size();
    }

    
    /**
     * Crée une copie indépendante de la file.
     *
     * @return Un clone de la file d'attente
     */
    
    @Override
    public FileAttente clone() {
        FileAttente copie = new FileAttente();
        copie.queue.addAll(this.queue); // Clonage réel
        return copie;
    }
    

}

