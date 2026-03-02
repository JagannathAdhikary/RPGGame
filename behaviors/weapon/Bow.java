package behaviors.weapon;

public class Bow implements WeaponBehavior{

    @Override
    public int attack() {
        System.out.println("Shooting arrow! Damage: 40");
        return 40;
    }
}
