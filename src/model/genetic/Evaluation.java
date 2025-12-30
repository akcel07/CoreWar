package model.genetic;

import model.coeur.*;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.nio.charset.StandardCharsets;

/**
 * Cette classe permet d'évaluer des programmes RedCode (guerriers) générés aléatoirement
 * en les confrontant à des programmes de référence. Elle détermine les programmes "parents"
 * qui ont un comportement suffisamment bon pour être conservés.
 */
public class Evaluation {
    ListeProgrammes programmesGenetiques;
    ListeProgrammes programmesReferences;
    ListeProgrammes parents;

    /**
     * Constructeur de l'évaluateur.
     * Initialise les listes et charge les programmes de référence depuis des fichiers RedCode.
     */
    public Evaluation() {
        this.programmesGenetiques = new ListeProgrammes();
        this.programmesReferences = new ListeProgrammes();
        this.parents = new ListeProgrammes();

        Interpreteur inter = new Interpreteur();

        try {
            String dwarf = Files.readString(Paths.get("programmes/dwarf.red"), StandardCharsets.UTF_8);
            String imp = Files.readString(Paths.get("programmes/imp.red"), StandardCharsets.UTF_8);
            String myrmidon = Files.readString(Paths.get("programmes/myrmidon.red"), StandardCharsets.UTF_8);
            String silk = Files.readString(Paths.get("programmes/silk.red"), StandardCharsets.UTF_8);
            String vamp = Files.readString(Paths.get("programmes/vamp.red"), StandardCharsets.UTF_8);

            ProgrammeRedCode prog1 = inter.textToProgramme(dwarf, "dwarf", 2);
            ProgrammeRedCode prog2 = inter.textToProgramme(imp, "imp", 2);
            ProgrammeRedCode prog3 = inter.textToProgramme(myrmidon, "myrmidon", 2);
            ProgrammeRedCode prog4 = inter.textToProgramme(silk, "silk", 2);
            ProgrammeRedCode prog5 = inter.textToProgramme(vamp, "vamp", 2);
            programmesReferences.ajouterProgramme(prog1);
            programmesReferences.ajouterProgramme(prog2);
            programmesReferences.ajouterProgramme(prog3);
            programmesReferences.ajouterProgramme(prog4);
            programmesReferences.ajouterProgramme(prog5);
        } catch (IOException e) {
            System.err.println("Erreur de lecture des fichiers : " + e.getMessage());
        }
    }

    /**
     * Retourne la liste des programmes génétiques.
     */
    public ListeProgrammes getProgrammesGenetiques() {
        return this.programmesGenetiques;
    }

    /**
     * Définit la liste des programmes génétiques.
     */
    public void setProgrammesGenetiques(ListeProgrammes programmesGenetiques) {
        this.programmesGenetiques = programmesGenetiques;
    }

    /**
     * Retourne la liste des programmes de référence.
     */
    public ListeProgrammes getProgrammesReferences() {
        return programmesReferences;
    }

    /**
     * Définit la liste des programmes de référence.
     */
    public void setProgrammesReferences(ListeProgrammes programmesReferences) {
        this.programmesReferences = programmesReferences;
    }

    /**
     * Retourne la liste des parents sélectionnés.
     */
    public ListeProgrammes getParents() {
        return this.parents;
    }

    /**
     * Définit la liste des parents.
     */
    public void setParents(ListeProgrammes parent) {
        this.parents = parent;
    }

    /**
     * Affiche tous les programmes génétiques actuellement chargés.
     */
    public void afficherProgrammesGenetiques() {
        System.out.println("===== Programmes Générés Aléatoirement =====");
        for (ProgrammeRedCode g : programmesGenetiques) {
            System.out.println(g.getNom() + " :");
            System.out.println(g);
            System.out.println("-----------------------------------------------------");
        }
    }

    /**
     * Teste les performances de chaque programme génétique contre tous les programmes de référence.
     * Sélectionne ceux qui réussissent suffisamment bien comme "parents".
     */
    public void testerTousLesProgrammes() {
        this.parents = new ListeProgrammes();
        int tentative = 1;

        while (this.parents.size() < 2) {
            System.out.println("🔁 Tentative de génération n°" + tentative);
            this.parents = new ListeProgrammes();
            this.programmesGenetiques = new ListeProgrammes();

            for (int i = 0; i < 5; i++) {
                ProgrammeRedCode guerrier = GuerrierFactory.genererGuerrierAleatoire(10, 1);
                guerrier.setNom("guerrier_" + tentative + "_" + (i + 1));
                programmesGenetiques.ajouterProgramme(guerrier);
            }

            for (ProgrammeRedCode guerrier : programmesGenetiques) {
                List<List<String>> tableauResultats = new ArrayList<>();
                String nomGuerrier = guerrier.getNom();
                int nbNuls = 0;
                int nbVictoires = 0;

                for (ProgrammeRedCode adversaire : programmesReferences) {
                    String nomAdversaire = adversaire.getNom();
                    ProgrammeRedCode copieG = guerrier.copier();
                    ProgrammeRedCode copieAdv = adversaire.copier();

                    Mars mars = new Mars();
                    mars.getListeProgrammes().ajouterProgramme(copieG);
                    mars.getListeProgrammes().ajouterProgramme(copieAdv);
                    mars.getMemoire().remplirMemoire(mars.getListeProgrammes());

                    int cycles = 0;
                    while (!mars.getCU().getJeuTerminer() && cycles < 10000) {
                        mars.getCU().executerCycle();
                        cycles++;
                    }

                    ProgrammeRedCode vainqueur = mars.getCU().getProgrammeVainqueur();
                    String resultat = (vainqueur == null) ? "nul" : (vainqueur == guerrier ? "gagné" : "perdu");
                    String survie = (cycles == 10000) ? "survécu" : "KO";

                    if (resultat.equals("nul")) nbNuls++;
                    if (resultat.equals("gagné")) nbVictoires++;

                    tableauResultats.add(Arrays.asList(nomGuerrier + " vs " + nomAdversaire, resultat, survie));
                }

                if (nbNuls >= 2 || nbVictoires >= 1) {
                    this.parents.ajouterProgramme(guerrier);
                }

                System.out.println("\n=== Résultats pour " + nomGuerrier + " ===");
                System.out.printf("%-30s | %-8s | %-8s\n", "Adversaire", "Résultat", "Survie");
                System.out.println("----------------------------------------------------------");
                for (List<String> ligne : tableauResultats) {
                    System.out.printf("%-30s | %-8s | %-8s\n", ligne.get(0), ligne.get(1), ligne.get(2));
                }
                System.out.println("==========================================\n");
            }

            tentative++;
        }

        System.out.println("✅ Parents valables trouvés !");
        for (ProgrammeRedCode parent : parents) {
            System.out.println("👨‍👧‍👦 Parent : " + parent.getNom());
        }
    }

    /**
     * Teste les programmes déjà présents dans la liste programmesGenetiques contre les programmes de référence.
     * Met à jour la liste des parents si certains remplissent les conditions.
     */
    public void testerProgrammeExistant() {
        this.parents = new ListeProgrammes();
    
        for (ProgrammeRedCode guerrier : this.programmesGenetiques) {
            List<List<String>> tableauResultats = new ArrayList<>();
            String nomGuerrier = guerrier.getNom();
            int nbNuls = 0;
            int nbVictoires = 0;
    
            for (ProgrammeRedCode adversaire : programmesReferences) {
                String nomAdversaire = adversaire.getNom();
                ProgrammeRedCode copieG = guerrier.copier();
                ProgrammeRedCode copieAdv = adversaire.copier();
    
                Mars mars = new Mars();
                mars.getListeProgrammes().ajouterProgramme(copieG);
                mars.getListeProgrammes().ajouterProgramme(copieAdv);
                mars.getMemoire().remplirMemoire(mars.getListeProgrammes());
    
                int cycles = 0;
                while (!mars.getCU().getJeuTerminer() && cycles < 10000) {
                    mars.getCU().executerCycle();
                    cycles++;
                }
    
                ProgrammeRedCode vainqueur = mars.getCU().getProgrammeVainqueur();
                String resultat = (vainqueur == null) ? "nul" : (vainqueur == guerrier ? "gagné" : "perdu");
                String survie = (cycles == 10000) ? "survécu" : "KO";
    
                if (resultat.equals("nul")) nbNuls++;
                if (resultat.equals("gagné")) nbVictoires++;
    
                tableauResultats.add(Arrays.asList(nomGuerrier + " vs " + nomAdversaire, resultat, survie));
            }
    
            if (nbNuls >= 2 || nbVictoires >= 1) {
                this.parents.ajouterProgramme(guerrier);
            }
    
            System.out.println("\n=== Résultats pour " + nomGuerrier + " ===");
            System.out.printf("%-30s | %-8s | %-8s\n", "Adversaire", "Résultat", "Survie");
            System.out.println("----------------------------------------------------------");
            for (List<String> ligne : tableauResultats) {
                System.out.printf("%-30s | %-8s | %-8s\n", ligne.get(0), ligne.get(1), ligne.get(2));
            }
            System.out.println("==========================================\n");
        }
    
        if (this.parents.size() > 0) {
            System.out.println("\n✅ Parents valables trouvés !");
            for (ProgrammeRedCode parent : parents) {
                System.out.println("🔹 " + parent.getNom());
                System.out.println(parent.toString());
                System.out.println("----------------------------------");
            }
        } else {
            System.out.println("❌ Aucun parent valide trouvé parmi les programmes existants.");
        }
    }
}
