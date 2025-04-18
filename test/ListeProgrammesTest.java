package test;

import model.coeur.ListeProgrammes;
import model.coeur.ProgrammeRedCode;
import model.instruction.DAT;
import model.adressage.ModeImmediat;

import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

public class ListeProgrammesTest {

    private ListeProgrammes liste;
    private ProgrammeRedCode p1;
    private ProgrammeRedCode p2;

    @Before
    public void setUp() {
        liste = new ListeProgrammes();
        p1 = new ProgrammeRedCode("Prog1", 1);
        p2 = new ProgrammeRedCode("Prog2", 2);

        // Ajout d'instructions pour que les programmes soient réalistes
        p1.ajouterInstruction(new DAT(0, 0, new ModeImmediat(0), new ModeImmediat(0), 1));
        p2.ajouterInstruction(new DAT(0, 0, new ModeImmediat(0), new ModeImmediat(0), 2));
    }

    @Test
    public void testAjoutProgramme() {
        liste.ajouterProgramme(p1);
        liste.ajouterProgramme(p2);

        assertEquals(2, liste.size());
        assertEquals(p1, liste.getProgramme(0));
        assertEquals(p2, liste.getProgramme(1));
    }

    @Test
    public void testSuppressionProgramme() {
        liste.ajouterProgramme(p1);
        liste.ajouterProgramme(p2);
        liste.supprimerProgramme(p1);

        assertEquals(1, liste.size());
        assertEquals(p2, liste.getProgramme(0));
    }

    @Test
    public void testViderListe() {
        liste.ajouterProgramme(p1);
        liste.ajouterProgramme(p2);
        liste.vider();

        assertEquals(0, liste.size());
    }

    @Test
    public void testIteration() {
        liste.ajouterProgramme(p1);
        liste.ajouterProgramme(p2);

        int count = 0;
        for (ProgrammeRedCode p : liste) {
            assertNotNull(p);
            count++;
        }
        assertEquals(2, count);
    }

    @Test(expected = IndexOutOfBoundsException.class)
    public void testIndexInvalide() {
        liste.getProgramme(0); // Aucun programme ajouté, donc devrait lever une exception
    }
}
