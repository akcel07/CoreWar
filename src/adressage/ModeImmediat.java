package adressage;

//import coreware.Memoire;

public class ModeImmediat implements ModeAdressage {
    private int operande;

    public ModeImmediat() {
        // Pas d'argument dans le constructeur
    }

    public void initialiserOperande(String operande) {
    if (operande.isEmpty()) {
        throw new IllegalArgumentException("Opérande vide pour le mode immédiat.");
    }
    try {
        this.operande = Integer.parseInt(operande); // Conversion en entier
    } catch (NumberFormatException e) {
        throw new IllegalArgumentException("Format d'opérande incorrect pour le mode immédiat.");
    }
}

    /*@Override
    public int obtenirAdresseEffective(int adresse, int operande, Memoire memoire) {
        return this.operande;
    }*/
}
