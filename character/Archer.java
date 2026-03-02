package character;

import behaviors.weapon.Bow;
import behaviors.shield.NoDefense;

public class Archer extends GameCharacter {

    public Archer(String name) {
        super(new Bow(), new NoDefense(), "Archer : "+name);
    }
}
