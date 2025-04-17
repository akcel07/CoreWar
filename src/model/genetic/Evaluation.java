package model.genetic;

import model.coeur.*;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.nio.charset.StandardCharsets;


public class Evaluation {
    ListeProgrammes programmesGenetiques;
    ListeProgrammes programmesReferences;
    public Evaluation() {
        this.programmesGenetiques = new ListeProgrammes();
        this.programmesReferences = new ListeProgrammes();

        // Générer 5 programmes aléatoires
        for (int i = 0; i < 5; i++) {
            ProgrammeRedCode guerrier = GuerrierFactory.genererGuerrierAleatoire(5, 1);
            programmesGenetiques.ajouterProgramme(guerrier);
            guerrier.setNom("guerrier_"+(i+1));
        }
        
        Interpreteur inter = new Interpreteur();

        try {
            String dwarf = Files.readString(Paths.get("programmes/dwarf.red"), StandardCharsets.UTF_8);
            String imp = Files.readString(Paths.get("programmes/imp.red"), StandardCharsets.UTF_8);
            String myrmidon = Files.readString(Paths.get("programmes/myrmidon.red"), StandardCharsets.UTF_8);
            String silk = Files.readString(Paths.get("programmes/silk.red"), StandardCharsets.UTF_8);
            String vamp = Files.readString(Paths.get("programmes/vamp.red"), StandardCharsets.UTF_8);

            ProgrammeRedCode prog1 = inter.textToProgramme(dwarf,"dwarf",2);
            ProgrammeRedCode prog2 = inter.textToProgramme(imp,"imp",2);
            ProgrammeRedCode prog3 = inter.textToProgramme(myrmidon,"myrmidon",2);
            ProgrammeRedCode prog4 = inter.textToProgramme(silk,"silk",2);
            ProgrammeRedCode prog5 = inter.textToProgramme(vamp,"vamp",2);
            programmesReferences.ajouterProgramme(prog1);
            programmesReferences.ajouterProgramme(prog2);
            programmesReferences.ajouterProgramme(prog3);
            programmesReferences.ajouterProgramme(prog4);
            programmesReferences.ajouterProgramme(prog5);
        } catch (IOException e) {
            System.err.println("Erreur de lecture des fichiers : " + e.getMessage());
        }
    }

    public ListeProgrammes getProgrammesGenetiques() {
        return this.programmesGenetiques;
    }

    public void setProgrammesGenetiques(ListeProgrammes programmesGenetiques) {
        this.programmesGenetiques = programmesGenetiques;
    }

    public ListeProgrammes getProgrammesReferences() {
        return programmesReferences;
    }

    public void setProgrammesReferences(ListeProgrammes programmesReferences) {
        this.programmesReferences = programmesReferences;
    }









































    
    public static void executerMatch(ProgrammeRedCode p1, ProgrammeRedCode p2) {
        System.out.println("=== Nouveau Match ===");
        System.out.println(p1.getNom() + " VS " + p2.getNom());
    
        // Création d'une nouvelle instance de Mars
        Mars mars = new Mars();
    
        // Clonage des deux programmes pour ne pas altérer les originaux
        ProgrammeRedCode copieP1 = p1.copier();
        ProgrammeRedCode copieP2 = p2.copier();
    
        // Ajout des programmes clonés à la simulation
        mars.getListeProgrammes().ajouterProgramme(copieP1);
        mars.getListeProgrammes().ajouterProgramme(copieP2);
    
        // Chargement des programmes dans la mémoire
        mars.getMemoire().remplirMemoire(mars.getListeProgrammes());
    
        // Exécution des cycles jusqu'à la fin du jeu
        while (!mars.getCU().getJeuTerminer()) {
            mars.getCU().executerCycle();
        }
    
        // Affichage du résultat
        ProgrammeRedCode vainqueur = mars.getCU().getProgrammeVainqueur();
        if (vainqueur != null) {
            System.out.println("🏆 Vainqueur : " + vainqueur.getNom());
        } else {
            System.out.println("🤝 Match nul !");
        }
    
        System.out.println("============================\n");
    }
    
    
    
    
    




























      
    public void afficherProgrammesGenetiques() {
        System.out.println("===== Programmes Générés Aléatoirement =====");
        for (ProgrammeRedCode g : programmesGenetiques) {
            System.out.println(g.getNom() + " :");
            System.out.println(g); // Appelle le toString() défini dans ProgrammeRedCode
            System.out.println("-----------------------------------------------------");
        }
    }
    
    















public void testerTousLesProgrammes() {
    for (ProgrammeRedCode guerrier : programmesGenetiques) {
        List<List<String>> tableauResultats = new ArrayList<>();
        tableauResultats.add(Arrays.asList("Adversaire", "Résultat"));

        String nomGuerrier = guerrier.getNom();

        for (ProgrammeRedCode adversaire : programmesReferences) {
            String nomAdversaire = adversaire.getNom();

            System.out.println("💥 Match entre " + nomGuerrier + " et " + nomAdversaire);
            ProgrammeRedCode copieG = guerrier.copier();
            ProgrammeRedCode copieAdv = adversaire.copier();

            // Simulation
            Mars mars = new Mars();
            mars.getListeProgrammes().ajouterProgramme(copieG);
            mars.getListeProgrammes().ajouterProgramme(copieAdv);
            mars.getMemoire().remplirMemoire(mars.getListeProgrammes());

            while (!mars.getCU().getJeuTerminer()) {
                mars.getCU().executerCycle();
            }

            ProgrammeRedCode vainqueur = mars.getCU().getProgrammeVainqueur();

            // Résultat
            String resultat;
            if (vainqueur == null) {
                resultat = "nul";
            } else if (vainqueur.getNom().equals(nomGuerrier)) {
                resultat = "gagné";
            } else {
                resultat = "perdu";
            }

            tableauResultats.add(Arrays.asList(nomGuerrier + " vs " + nomAdversaire, resultat));
        }

        // Affichage du tableau
        System.out.println("\n=== Résultats pour " + nomGuerrier + " ===");
        for (List<String> ligne : tableauResultats) {
            System.out.printf("%-30s | %-7s\n", ligne.get(0), ligne.get(1));
        }
        System.out.println("==========================================\n");
    }
}

    
    
    
    
    
    
}
