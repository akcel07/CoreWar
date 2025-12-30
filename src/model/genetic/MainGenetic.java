package model.genetic;

import model.coeur.*;

/**
 * Classe principale pour exécuter l'algorithme génétique sur des programmes RedCode.
 * 
 * Étapes exécutées :
 * 
 *   Évaluation initiale pour identifier des programmes parents valides</li>
 *   Génération d'enfants par croisement génétique</li>
 *   Application d'une mutation sur les enfants</li>
 *   Évaluation des enfants mutés sur des adversaires classiques</li>
 * 
 */
public class MainGenetic {

    /**
     * Point d'entrée principal pour lancer l'exécution de l'algorithme génétique.
     * Gère toutes les étapes : sélection, croisement, mutation et évaluation.
     *
     * @param args Arguments de la ligne de commande (non utilisés ici)
     */
    public static void main(String[] args) {
        System.out.println("\n========================");
        System.out.println("     🌐 ALGO GÉNÉTIQUE REDCODE     ");
        System.out.println("========================\n");

        // Étape 1 : Évaluation initiale pour trouver des parents
        Evaluation evaluation = new Evaluation();
        evaluation.testerTousLesProgrammes();

        ListeProgrammes parents = evaluation.getParents();
        System.out.println("\n✅ Nombre de parents sélectionnés : " + parents.size());

        // Étape 2 : Croisement
        ListeProgrammes enfants = CroisementGenetique.croiserParents(parents, 10);
        System.out.println("\n===== ENFANTS GÉNÉRÉS (AVANT MUTATION) =====");
        int i = 1;
        for (ProgrammeRedCode enfant : enfants) {
            enfant.setNom("enfant_" + i);
            System.out.println(enfant.getNom());
            System.out.println(enfant);
            System.out.println("----------------------------------");
            i++;
        }

        // Étape 3 : Mutation
        MutationGenetique.muterListe(enfants);
        System.out.println("\n===== ENFANTS APRÈS MUTATION =====");
        i = 1;
        for (ProgrammeRedCode enfant : enfants) {
            enfant.setNom("mutant_" + i);
            System.out.println(enfant.getNom());
            System.out.println(enfant);
            System.out.println("----------------------------------");
            i++;
        }

        int generation = 0;
        int maxGenerations = 20;

        // Étape 4 : Évaluation des enfants
        while (generation <= maxGenerations) {
            Evaluation evalEnfants = new Evaluation();
            evalEnfants.setProgrammesGenetiques(enfants);

            System.out.println("\n================= 🚨 ATTENTION 🚨 =================");
            System.out.println("AFFICHAGE DU PREMIER PROGRAMME MUTÉ POUR VÉRIFICATION");
            System.out.println("====================================================\n");

            ProgrammeRedCode premier = evalEnfants.getProgrammesGenetiques().getProgramme(0);
            System.out.println(premier.getNom());
            System.out.println(premier);

            System.out.println("\n================= 🔚 FIN DE VÉRIFICATION 🔚 =================\n");

            evalEnfants.testerProgrammeExistant();

            System.out.println("\n🏁 Fin du cycle génétique.");
            generation++;
        }
    }
}
