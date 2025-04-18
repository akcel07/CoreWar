package model.adressage;

import model.coeur.Memoire;

/**
 * Interface représentant un mode d'adressage dans le langage RedCode.
 * 
 * Les implémentations de cette interface définissent comment une adresse
 * mémoire est calculée à partir d'une adresse de base et d'un opérande.
 */
public interface ModeAdressage {

    /**
     * Calcule l'adresse effective en mémoire selon le mode d'adressage.
     *
     * @param memoire Référence à la mémoire centrale
     * @param adresse Adresse de base de l'instruction
     * @param operande Valeur de l'opérande (offset ou immédiat)
     * @return Adresse cible calculée en mémoire
     */
    public int adresseCible(Memoire memoire, int adresse, int operande);

    /**
     * Clone le mode d'adressage.
     *
     * @return Une nouvelle instance identique du mode d'adressage
     */
    ModeAdressage clone();

    /**
     * Représente le mode d'adressage sous forme textuelle.
     *
     * @return Une chaîne représentant le symbole du mode (ex: "#", "@", "<", "")
     */
    @Override
    public abstract String toString();
}
