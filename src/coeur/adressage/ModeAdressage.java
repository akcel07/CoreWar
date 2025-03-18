package coeur.adressage;

import coeur.coreware.*;
import coeur.instruction.*;

public interface  ModeAdressage {

    public int adresseCible(Memoire memoire ,int adresse, int operande );
}
