package behaviors.weapon;

public class Axe implements WeaponBehavior{

    @Override
    public int attack() {
        System.out.println("Crushing with axe! Damage: 70");
        return 70;
    }
}
