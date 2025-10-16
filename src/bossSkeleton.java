//extends skeleton so still has enemy abstract class, plus implements two interfaces
public class bossSkeleton extends skeleton implements bossIntroduction, BossDefeat {

    bossSkeleton(String type, int health, int damage) {
        super(type, health, damage);
    }

    @Override
    public void Introduction() {
        bossIntroduction.super.Introduction();
    }

    @Override
    public void defeat() {
        BossDefeat.super.defeat();
    }

    @Override
    public void attack() {
        super.attack();
    }
}
