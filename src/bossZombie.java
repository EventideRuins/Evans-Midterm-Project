//check boss skeleton for reasoning
public class bossZombie extends zombie implements bossIntroduction, BossDefeat {
    /**
     *
     * @param type   tells the type of enemy this is
     * @param health tells the base health
     * @param damage tells base damage
     */
    bossZombie(String type, int health, int damage) {
        super(type, health, damage);
        this.type = "king zombie";
        this.health = 50;
        this.damage = 9;
    }

    @Override
    public void attack() {
        super.attack();
    }


    @Override
    public void Introduction() {
        bossIntroduction.super.Introduction();

    }

    @Override
    public void defeat() {
        BossDefeat.super.defeat();
    }
}
