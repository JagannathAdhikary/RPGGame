package character;

import behaviors.weapon.Sword;
import behaviors.shield.NoDefense;

public class Knight extends GameCharacter{

    public Knight(String name){
        super(new Sword(), new NoDefense(), "Knight : "+name);
    }
}