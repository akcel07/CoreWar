package adressage;

import coreware.Memoire;

public abstract class ModeAdressage {

    // Méthode abstraite que chaque mode d'adressage doit implémenter
    public abstract int obtenirAdresseEffective(int adresse, int operande, Memoire memoire);

}
