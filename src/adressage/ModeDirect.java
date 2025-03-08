package adressage;
import coreware.Memoire;


public class ModeDirect extends ModeAdressage {
    private int operande;

    public ModeDirect(String operande) {
        this.operande = Integer.parseInt(operande);
    }

    @Override
    public int obtenirAdresseEffective(int adresse, int operande, Memoire memoire) {
        return this.operande;
    }

    public void initialiserOperande(String operande) {
        this.operande = Integer.parseInt(operande);
    }
}
