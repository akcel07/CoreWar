package test;

import model.coeur.*;
import model.instruction.DAT;
import model.instruction.MOV;
import model.adressage.ModeDirect;
import model.adressage.ModeImmediat;

import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

public class UniteControlleTest {

    private UniteControlle unite;
    private Memoire memoire;
    private ListeProgrammes liste;
    private ProgrammeRedCode programme1;

    @Before
    public void setUp() {
        memoire = new Memoire();
        liste = new ListeProgrammes();

        // Programme P1 : meurt après 1 cycle (instruction DAT)
        programme1 = new ProgrammeRedCode("P1", 1);
        DAT instruction1 = new DAT(0, 0, new ModeImmediat(0), new ModeImmediat(0), 1);
        programme1.ajouterInstruction(instruction1);
        programme1.fileAttente.ajouter(0);
        memoire.ecrire(0, instruction1);
        liste.ajouterProgramme(programme1);

        // Initialise l’unité de contrôle avec un seul programme pour le moment
        unite = new UniteControlle(memoire, liste);
    }

    @Test
    public void testInitialisation() {
        assertEquals(memoire, unite.getMemoire());
        assertEquals(liste, unite.getListe());
        assertEquals(0, unite.getNombreCycle());
        assertNull(unite.getProgrammeVainqueur());
        assertFalse(unite.getJeuTerminer());
    }
    

    @Test
    public void testExecuterCycle_MatchNul() {
        // Simulation d’un programme mort sans file
        programme1.fileAttente.retirer(); // vide sa file
        liste.supprimerProgramme(programme1); // supprime le seul programme

        unite.executerCycle();

        assertTrue(unite.getJeuTerminer());
        assertNull("Il ne doit pas y avoir de programme vainqueur", unite.getProgrammeVainqueur());
    }

    @Test
    public void testSetters() {
        Memoire nouvelleMemoire = new Memoire();
        unite.setMemoire(nouvelleMemoire);
        assertEquals(nouvelleMemoire, unite.getMemoire());

        ListeProgrammes nouvelleListe = new ListeProgrammes();
        unite.setListe(nouvelleListe);
        assertEquals(nouvelleListe, unite.getListe());

        unite.setNombreCycle(42);
        assertEquals(42, unite.getNombreCycle());

        unite.setJeuTerminer(true);
        assertTrue(unite.getJeuTerminer());

        unite.setProgrammeVainqueur(programme1);
        assertEquals(programme1, unite.getProgrammeVainqueur());
    }
}
