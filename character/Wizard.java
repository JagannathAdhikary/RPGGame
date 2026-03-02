package character;

import behaviors.weapon.Staff;
import behaviors.shield.NoDefense;

public class Wizard extends GameCharacter{

    public Wizard(String name){
        super(new Staff(), new NoDefense(), "Wizard : "+name);
    }
}