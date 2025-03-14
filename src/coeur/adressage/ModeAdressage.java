package coeur.adressage;
import coeur.coreware.*;
import coeur.instruction.*;

public interface  ModeAdressage {

    // Méthode abstraite que chaque mode d'adressage doit implémenter
    //public abstract int obtenirAdresseEffective(int adresse, int operande);
    public int adresseCible(Memoire memoire ,int adresse, int operande );
}
