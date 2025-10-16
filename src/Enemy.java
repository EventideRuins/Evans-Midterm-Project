import java.util.*;
import java.util.Random;
//abstract class to alllow all opponents to be targeted and have an attack function
public abstract class Enemy {
    public String type;
    public int health;
    public int damage;

    /**
     *
     * @param type type of enemy
     * @param health health of enemy
     * @param damage base damage of enemy
     */
    Enemy(String type, int health, int damage) {
        this.type = type;
        this.health = health;
        this.damage = damage;
    }
//command allows for damage to be randomized instead of a set number
    public void attack(mainCharacter target) {
        Random attackRoll = new Random();
        int damageRoll = attackRoll.nextInt(1, this.damage+1);
        System.out.printf("%n%s did %d damage to %s%n", this.type, damageRoll, target.name);
        target.health -= damageRoll;
    }


    public abstract void attack();

}

