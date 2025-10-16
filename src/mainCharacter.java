import java.util.Random;

public class mainCharacter {
    public String name;
    private int maximumHealth;
    public int health;
    private int damage;

    /**
     *
     * @param name only controllable part of characters stats
     *             maxhealthz: set at 25 base will increase with level up
     *             damage: will increase as player levels up
     */
    public mainCharacter(String name) {
        this.name = name;
        this.health = 25;
        this.maximumHealth = 25;
        this.damage = 5;
    }

    public void introduction() {
        System.out.printf("Welcome to the colosseum %s%n here you will find many challengers waiting for you %n" +
                        "Your current health is %d and your maximum health is %d%n you may now enter the Colosseum"

                , name, health, maximumHealth);

    }

    //trying to build code for seeing stats in saferoom, never implemented saferoom :(
    public void displayStatus() {
        System.out.println(name + " currently has" + health + "/" + maximumHealth);
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getHitPoint() {
        return this.health;
    }

    public int setHitPoints() {
        return this.health;
    }

    public int getMaximumHealth() {
        return maximumHealth;
    }

    //basic player attack with random damage numbers
    public void attackEnemies(Enemy target) {
        Random attackRoll = new Random();
        int damageRoll = attackRoll.nextInt(1, this.damage + 1);
        System.out.printf("%n%s did %d damage to %s%n", this.name, damageRoll, target.type);
        target.health -= damageRoll;

    }

    //first set of cast heal allowing player to restore health
    public void castHeal() {
        this.health += 10;
        if (this.health > this.maximumHealth) {
            this.health = this.maximumHealth;
        }
    }

    //second level of healing very nice
    public void castHeal2() {
        this.health += 20;
        if (this.health > this.maximumHealth) {
            this.health = this.maximumHealth;
        }
    }

    //yeah yeah you get this while fighting gladiators
    public void castHeal3() {
        this.health += 30;
        if (this.health > this.maximumHealth) {
            this.health = this.maximumHealth;
        }
    }

    //oh no the goddess sacraficed herself so you could have more heals how does that make you feel?
    public void castHeal4() {
        this.health += 40;
        if (this.health > this.maximumHealth) {
            this.health = this.maximumHealth;
        }
    }

    //first level increasing health and damage along with unique message
    public void levelUp1() {
        this.maximumHealth += 10;
        this.health = this.maximumHealth;
        this.damage += 5;
        System.out.println("you received your first goddess blessing! increased health by 10 and damage by 5");
    }

    //second level... same stuff but now fighting a cool dragon
    public void levelUp2() {
        this.maximumHealth += 25;
        this.health = this.maximumHealth;
        this.damage += 12;
        System.out.println("you received your second goddess blessing this one done in great haste much more powerful than the last");
    }

    //third level... damn that goddess died didnt she?
    public void levelUp3() {
        this.maximumHealth += 50;
        this.health = this.maximumHealth;
        this.damage += 20;
        System.out.printf("you received your third and final goddess blessing %n" +
                "this one seems much different from the rest of them, almost sad %n" +
                "you can no longer feel her presence around you helping you... %n" +
                "you now feel it buried deep inside you, the goddess gave up her life so you had a fighting chance");
    }


}
