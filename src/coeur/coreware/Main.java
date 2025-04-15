package coeur.coreware;


import java.util.*;



public class Main {
    public static void main(String[] args) {
        //ListeProgrammes listeProgrammes = new ListeProgrammes();
                // Initialisation du jeu
        Mars mars = new Mars();
        Interpreteur inter = new Interpreteur();
        Scanner scanner = new Scanner(System.in);
        System.out.println("Bienvenue dans CoreWar !");
        int numeroProgramme = 1;

        while (true) {
            System.out.println("Veuillez entrer le programme RedCode numéro " + numeroProgramme + " (une instruction par ligne, ligne vide pour terminer) :");
            
            ProgrammeRedCode programme = inter.saisirProgramme(numeroProgramme);

            // Affichage du programme saisi
            System.out.println("Le programme " + numeroProgramme + " : \n" + programme);

            mars.getListeProgrammes().ajouterProgramme(programme);
            
            numeroProgramme++;

            System.out.println("Voulez-vous rentrer un autre programme ? (Tapez 'non' pour arrêter, sinon 'oui')");
            System.out.print("> ");
            String ligne = scanner.nextLine().trim().toLowerCase();

            if (ligne.equals("non")) {
                break;
            }
        }
    mars.getMemoire().remplirMemoire(mars.getListeProgrammes());
    while(!mars.getCU().getJeuTerminer()){
        mars.getCU().executerCycle();
    }
    System.out.println("je suis en dehors la boucle ");
    System.out.println("le programme vanqueur est : "+mars.getCU().getProgrammeVanqueur().getNom());

    }
    

}
