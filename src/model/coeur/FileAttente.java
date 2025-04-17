package model.coeur;

import java.util.LinkedList;
import java.util.Queue;

public class FileAttente {
    private Queue<Integer> queue;

    // Constructeur
    public FileAttente() {
        this.queue = new LinkedList<>();
    }

    // Ajouter un entier à la file
    public void ajouter(int adresse) {
        queue.add(adresse);
    }

    // Retirer un entier de la file
    public int retirer() {
        if (queue.isEmpty()) {
            System.out.println("La file est vide !");
            return -1;  // Valeur spéciale indiquant une file vide
        }
        return queue.poll();
    }

    // Consulter l'entier en tête sans le retirer
    public int consulterPremier() {
        return queue.isEmpty() ? -1 : queue.peek();
    }

    // Vérifier si la file est vide
    public boolean estVide() {
        return queue.isEmpty();
    }

    // Afficher la file
    public void afficher() {
        System.out.println("Contenu de la file : " + queue);
    }

    // Taille de la file
    public int taille() {
        return queue.size();
    }
    
    @Override
    public FileAttente clone() {
        FileAttente copie = new FileAttente();
        copie.queue.addAll(this.queue); // Clonage réel
        return copie;
    }
    

}

