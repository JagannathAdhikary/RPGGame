package behaviors.shield;

public class NoDefense implements ShieldBehavior {

    @Override
    public int defence() {
        System.out.println("No defense! Full damage taken!");
        return 0;
    }
}
