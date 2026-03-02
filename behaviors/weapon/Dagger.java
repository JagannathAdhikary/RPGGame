package behaviors.weapon;

public class Dagger implements WeaponBehavior{

    @Override
    public int attack() {
        System.out.println("Quick stab! Damage: 30");
        return 30;
    }
}
