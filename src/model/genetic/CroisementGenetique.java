package model.genetic;

import model.coeur.*;
import java.util.*;

/**
 * Cette classe fournit des méthodes pour générer des enfants (programmes RedCode)
 * en croisant deux parents via différents types de croisement génétique.
 */
public class CroisementGenetique {

    private static final Random random = new Random();

    /**
     * Génère une liste d'enfants à partir d'une liste de parents, en croisant
     * chaque paire de parents.
     *
     * @param parents     Liste des programmes parents
     * @param maxEnfants  Nombre maximal d'enfants à générer
     * @return Liste de programmes enfants générés par croisement
     */
    public static ListeProgrammes croiserParents(ListeProgrammes parents, int maxEnfants) {
        ListeProgrammes enfants = new ListeProgrammes();

        for (int i = 0; i < parents.size(); i++) {
            for (int j = i + 1; j < parents.size(); j++) {
                ProgrammeRedCode parent1 = parents.getProgramme(i);
                ProgrammeRedCode parent2 = parents.getProgramme(j);

                // Générer 3 enfants minimum par paire de parents
                enfants.ajouterProgramme(croiserDeuxProgrammes(parent1, parent2));
                enfants.ajouterProgramme(croiserDeuxProgrammes(parent2, parent1));
                enfants.ajouterProgramme(croiserDeuxProgrammesAleatoire(parent1, parent2));

                if (enfants.size() >= maxEnfants) {
                    return enfants;
                }
            }
        }

        return enfants;
    }

    /**
     * Effectue un croisement à un point fixe entre deux programmes.
     *
     * @param p1 Premier parent
     * @param p2 Deuxième parent
     * @return Enfant résultant d’un croisement à un point fixe
     */
    private static ProgrammeRedCode croiserDeuxProgrammes(ProgrammeRedCode p1, ProgrammeRedCode p2) {
        ProgrammeRedCode enfant = new ProgrammeRedCode("enfant", 1);

        int taille1 = p1.getSizeOfProgramme();
        int taille2 = p2.getSizeOfProgramme();
        int minTaille = Math.min(taille1, taille2);

        if (minTaille < 2) {
            return p1.copier();
        }

        int pointCroisement = 1 + random.nextInt(minTaille - 1);

        for (int i = 0; i < pointCroisement; i++) {
            enfant.ajouterInstruction(p1.getInstruction(i).clone());
        }
        for (int i = pointCroisement; i < minTaille; i++) {
            enfant.ajouterInstruction(p2.getInstruction(i).clone());
        }

        return enfant;
    }

    /**
     * Effectue un croisement aléatoire entre deux programmes. À chaque position,
     * une instruction est choisie aléatoirement entre le parent 1 ou 2.
     *
     * @param p1 Premier parent
     * @param p2 Deuxième parent
     * @return Enfant résultant d’un croisement aléatoire
     */
    private static ProgrammeRedCode croiserDeuxProgrammesAleatoire(ProgrammeRedCode p1, ProgrammeRedCode p2) {
        ProgrammeRedCode enfant = new ProgrammeRedCode("enfant", 1);

        int taille1 = p1.getSizeOfProgramme();
        int taille2 = p2.getSizeOfProgramme();
        int minTaille = Math.min(taille1, taille2);

        for (int i = 0; i < minTaille; i++) {
            if (random.nextBoolean()) {
                enfant.ajouterInstruction(p1.getInstruction(i).clone());
            } else {
                enfant.ajouterInstruction(p2.getInstruction(i).clone());
            }
        }

        return enfant;
    }
}
