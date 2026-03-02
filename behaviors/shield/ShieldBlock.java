package behaviors.shield;

public class ShieldBlock implements ShieldBehavior{

    @Override
    public int defence() {
        System.out.println("Blocking with shield! Reduced damage by 50%");
        return -50;
    }
}
