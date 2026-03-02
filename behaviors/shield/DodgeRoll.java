package behaviors.shield;

public class DodgeRoll implements ShieldBehavior {

    @Override
    public int defence() {
        System.out.println("Rolling away! Avoided attack!");
        return -100;
    }
}
