package behaviors.shield;

public class MagicBarrier implements ShieldBehavior{

    @Override
    public int defence() {
        System.out.println("Magic shield! Reduced damage by 70%");
        return -70;
    }
}
