package test;

import model.coeur.Memoire;
import model.coeur.ProgrammeRedCode;
import model.adressage.ModeImmediat;
import model.instruction.DAT;

import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

public class MemoireTest {

    private Memoire memoire;

    @Before
    public void setUp() {
        memoire = new Memoire();
    }

    @Test
    public void testMemoireInitialiseeAvecDAT() {
        for (int i = 0; i < memoire.getTaille(); i++) {
            assertTrue("Chaque cellule doit contenir un DAT",
                    memoire.lire(i) instanceof DAT);
        }
    }

    @Test
    public void testEcritureEtLecture() {
        DAT instruction = new DAT(1, 2, new ModeImmediat(3), new ModeImmediat(4), 1);
        memoire.ecrire(10, instruction);
        assertEquals(instruction, memoire.lire(10));
    }

    @Test
    public void testNormalisationAdressePositive() {
        assertEquals(5, memoire.normaliserAdresse(8005));
    }

    @Test
    public void testNormalisationAdresseNegative() {
        assertEquals(7999, memoire.normaliserAdresse(-1));
    }

    @Test
    public void testPlacerProgrammeEnMemoire() {
        ProgrammeRedCode programme = new ProgrammeRedCode("TestProg", 1);
        programme.ajouterInstruction(new DAT(0, 0, new ModeImmediat(0), new ModeImmediat(0), 1));

        int adresse = memoire.placerProgrammeEnMemoire(programme);

        assertTrue("Adresse retournée valide", adresse >= 0 && adresse < memoire.getTaille());
        assertEquals("L'instruction placée doit être celle du programme",
                programme.getProgramme().get(0), memoire.lire(adresse));
    }

    @Test
    public void testRemplirMemoireAvecPlusieursProgrammes() {
        ProgrammeRedCode p1 = new ProgrammeRedCode("P1", 1);
        ProgrammeRedCode p2 = new ProgrammeRedCode("P2", 2);

        p1.ajouterInstruction(new DAT(0, 0, new ModeImmediat(0), new ModeImmediat(0), 1));
        p2.ajouterInstruction(new DAT(0, 0, new ModeImmediat(0), new ModeImmediat(0), 2));

        model.coeur.ListeProgrammes liste = new model.coeur.ListeProgrammes();
        liste.ajouterProgramme(p1);
        liste.ajouterProgramme(p2);

        memoire.remplirMemoire(liste);

        // Vérifie que les files d'attente ont bien été remplies
        assertFalse(p1.fileAttente.estVide());
        assertFalse(p2.fileAttente.estVide());
    }
}
