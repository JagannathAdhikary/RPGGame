package behaviors.weapon;

public class Sword implements WeaponBehavior{
    @Override
    public int attack() {
        System.out.println("Slashing with sword! Damage: 50");
        return 50;
    }
}
