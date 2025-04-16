package model.genetic;

import model.instruction.*;
import model.adressage.*;
import model.coeur.*;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.*;


import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.charset.StandardCharsets;
import java.io.IOException;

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
        }
        
        Interpreteur inter = new Interpreteur();

        try {
String dwarf = Files.readString(Paths.get("../programmes/bombardier.red"), StandardCharsets.UTF_8);

System.out.println(dwarf);

            String imp = Files.readString(Paths.get("../programmes/test.red"), StandardCharsets.UTF_8);
            String myrmidon = Files.readString(Paths.get("../programmes/chaos88.red"), StandardCharsets.UTF_8);
            String silk = Files.readString(Paths.get("../programmes/programme1.red"), StandardCharsets.UTF_8);
            String vamp = Files.readString(Paths.get("../programmes/programme2.red"), StandardCharsets.UTF_8);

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
}