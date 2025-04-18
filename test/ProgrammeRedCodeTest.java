package test;

import model.coeur.ProgrammeRedCode;
import model.instruction.DAT;
import model.adressage.ModeImmediat;

import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;  // N'oublie pas ça pour les assertions

public class ProgrammeRedCodeTest {

    private ProgrammeRedCode programme;
    private DAT instruction;

    @Before
    public void setUp() {
        programme = new ProgrammeRedCode("RedCodeTest", 1);
        instruction = new DAT(0, 0, new ModeImmediat(0), new ModeImmediat(0), 1);
    }

    @Test
    public void testAjouterInstruction() {
        programme.ajouterInstruction(instruction);
        assertEquals("Le programme doit contenir 1 instruction", 1, programme.getSizeOfProgramme());
    }

    @Test
    public void testProgrammeEstValide() {
        programme.ajouterInstruction(instruction);
        programme.estValide();
        assertTrue("Le programme doit être valide", programme.getEstValide());
    }

    @Test
    public void testProgrammeInvalide() {
        instruction.setCorrecte(false);
        programme.ajouterInstruction(instruction);
        programme.estValide();
        assertFalse("Le programme doit être invalide si une instruction est incorrecte", programme.getEstValide());
    }

    @Test
    public void testCopieProgramme() {
        programme.ajouterInstruction(instruction);
        ProgrammeRedCode copie = programme.copier();

        assertNotSame("La copie doit être un objet différent", programme, copie);
        assertEquals("La copie doit avoir la même taille", programme.getSizeOfProgramme(), copie.getSizeOfProgramme());
        assertEquals("Les noms doivent être identiques", programme.getNom(), copie.getNom());
    }
}
