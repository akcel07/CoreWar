package adressage;



public class ModeDirect implements ModeAdressage {
    private int operande;

    public ModeDirect(String operande) {
        this.operande = Integer.parseInt(operande);
    }

    /*@Override
    public int obtenirAdresseEffective(int adresse, int operande) {
        return this.operande;
    }*/

    public void initialiserOperande(String operande) {
        this.operande = Integer.parseInt(operande);
    }
}
