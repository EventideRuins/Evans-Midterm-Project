//introduces the boss and how they spawn
public interface bossIntroduction {
    default void Introduction() {
        System.out.printf("Initializing Boss Spawn Procedures %n" +
                "3... initializing barrier %n" +
                "2... clearing nearby personnel and front row spectators %n" +
                "1... are you sure whatever you're doing is worth it? %n" +
                "may lady luck be ever in your favor noe initializing combat");
    }
}
