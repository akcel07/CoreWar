package adressage;


public class ModeDirect extends ModeAdressage {
    public int obtenirAdresseEffective(int adresseDeBase, Memoire memoire) {
        return adresseDeBase % 8000;
    }
}