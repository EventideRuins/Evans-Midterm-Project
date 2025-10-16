//interface for when you kill a boss (polymorphism?)
public interface BossDefeat {
    default void defeat() {
        System.out.printf("Congratulations on defeating the boss %n" +
                "you may now keep your Goddess given powers");
    }
}
