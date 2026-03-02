package behaviors.weapon;

public class Staff implements WeaponBehavior{

    @Override
    public int attack() {
        System.out.println("Casting spell! Damage: 60");
        return 60;
    }
}
