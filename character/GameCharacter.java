package character;

import behaviors.shield.NoDefense;
import behaviors.weapon.WeaponBehavior;
import behaviors.shield.ShieldBehavior;

public abstract class GameCharacter {
    GameCharacter opponent;
    String name;
    int health;

    WeaponBehavior weaponBehavior;
    ShieldBehavior shieldBehavior;

    GameCharacter(WeaponBehavior weaponBehavior, ShieldBehavior shieldBehavior, String name){
        this.weaponBehavior = weaponBehavior;
        this.shieldBehavior = shieldBehavior;
        this.name = name;
        this.health = 100;
    }
    public void setOpponent(GameCharacter opponent) {
        this.opponent = opponent;
    }
    public void setWeapon(WeaponBehavior weaponBehavior) {
        this.weaponBehavior = weaponBehavior;
    }

    public void applyShield(ShieldBehavior shieldBehavior) throws InterruptedException {
        this.shieldBehavior = shieldBehavior;
        Thread.currentThread().sleep(2000);
        this.shieldBehavior = new NoDefense();
    }

    public void attack() {
        opponent.updateCharacter(weaponBehavior.attack());
    }

    void updateCharacter(int attackScore) {
            int defenceScore = shieldBehavior.defence();
            int effectiveAttackScore = health*attackScore/100-(health*attackScore/100)*Math.abs(defenceScore)/100;
            this.health-=effectiveAttackScore;
    }

    public void display() {
        System.out.println("< "+this.name+" >  ❤\uFE0F ("+this.health+"%)");
    }
}