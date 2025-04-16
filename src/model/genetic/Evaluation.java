package model.genetic;

import model.instruction.*;
import model.adressage.*;
import model.coeur.ProgrammeRedCode;

//import java.io.IOException;
//import java.nio.file.Files;
//import java.nio.file.Paths;

import java.util.*;

public class Evaluation {
 private List<ProgrammeRedCode> programmesGenetiques;
 private List<ProgrammeRedCode> programmesReferences;

 public Evaluation() {
 this.programmesGenetiques = new ArrayList<>();
 this.programmesReferences = new ArrayList<>();

 // Générer 5 programmes aléatoires
 for (int i = 0; i < 5; i++) {
 ProgrammeRedCode guerrier = GuerrierFactory.genererGuerrierAleatoire(5, 1);
 programmesGenetiques.add(guerrier);
 }

ProgrammeRedCode prog1 = new ProgrammeRedCode("Dwarf",1);
prog1.ajouterInstruction(new ADD(4, 3, new ModeImmediat(4), new ModeDirect(3), 2));
prog1.ajouterInstruction(new JMP(-1, 0, new ModeDirect(-1), new ModeDirect(0), 2));

ProgrammeRedCode prog2 = new ProgrammeRedCode("Imp",1);
prog2.ajouterInstruction(new MOV(0, 1, new ModeDirect(0), new ModeDirect(1), 2));

ProgrammeRedCode prog3 = new ProgrammeRedCode("Myrmidon",1);
prog3.ajouterInstruction(new MOV(0, 1, new ModeDirect(0), new ModeDirect(1), 2));
prog3.ajouterInstruction(new JMP(-1, 0, new ModeDirect(-1), new ModeDirect(0), 2));
prog3.ajouterInstruction(new SPL(2, 0, new ModeDirect(2), new ModeDirect(0), 2));

ProgrammeRedCode prog4 = new ProgrammeRedCode("Silk",1);
prog4.ajouterInstruction(new SPL(1, 0, new ModeDirect(1), new ModeDirect(0), 2));
prog4.ajouterInstruction(new MOV(0, 1, new ModeDirect(0), new ModeDirect(1), 2));
prog4.ajouterInstruction(new JMP(-2, 0, new ModeDirect(-2), new ModeDirect(0), 2));

ProgrammeRedCode prog5 = new ProgrammeRedCode("Vamp",1);
prog5.ajouterInstruction(new ADD(4, 3, new ModeImmediat(4), new ModeDirect(3), 2));
prog5.ajouterInstruction(new JMP(-1, 0, new ModeDirect(-1), new ModeDirect(0), 2));
prog5.ajouterInstruction(new DAT(0, 0, new ModeDirect(0), new ModeDirect(0), 2));

programmesReferences.add(prog1);
programmesReferences.add(prog2);
programmesReferences.add(prog3);
programmesReferences.add(prog4);
programmesReferences.add(prog5);
 }

 public List<ProgrammeRedCode> getProgrammesGenetiques() {
 return programmesGenetiques;
 }

 public void setProgrammesGenetiques(List<ProgrammeRedCode> programmesGenetiques) {
 this.programmesGenetiques = programmesGenetiques;
 }

 public List<ProgrammeRedCode> getProgrammesReferences() {
 return programmesReferences;
 }

 public void setProgrammesReferences(List<ProgrammeRedCode> programmesReferences) {
 this.programmesReferences = programmesReferences;
 }
}