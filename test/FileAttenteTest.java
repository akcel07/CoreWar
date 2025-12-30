package test;

import model.coeur.FileAttente;

import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

public class FileAttenteTest {

    private FileAttente file;

    @Before
    public void setUp() {
        file = new FileAttente();
    }

    @Test
    public void testFileVideInitialement() {
        assertTrue(file.estVide());
        assertEquals(0, file.taille());
        assertEquals(-1, file.consulterPremier());
        assertEquals(-1, file.retirer());
    }

    @Test
    public void testAjouterEtTaille() {
        file.ajouter(10);
        assertFalse(file.estVide());
        assertEquals(1, file.taille());
    }

    @Test
    public void testAjouterEtRetirer() {
        file.ajouter(5);
        file.ajouter(15);
        assertEquals(5, file.retirer());
        assertEquals(15, file.retirer());
        assertEquals(-1, file.retirer()); // vide maintenant
    }

    @Test
    public void testConsulterPremier() {
        file.ajouter(7);
        assertEquals(7, file.consulterPremier());
        assertEquals(7, file.consulterPremier()); // ne le retire pas
    }

    @Test
    public void testClone() {
        file.ajouter(1);
        file.ajouter(2);

        FileAttente copie = file.clone();
        assertNotSame(file, copie);
        assertEquals(file.taille(), copie.taille());
        assertEquals(file.consulterPremier(), copie.consulterPremier());

        // Vérifie que le clone est indépendant
        file.retirer();
        assertNotEquals(file.taille(), copie.taille());
    }
}
