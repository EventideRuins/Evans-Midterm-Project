//gives the basic info for arena
public class colosseumArena {
    public String name;
    public String description;


    public colosseumArena() {
        this.name = "The Colosseum Arena";
        this.description = "The Colosseum Arena is a large circular battlefield littered with weapons from many battles, %n something seems almost magical about it and no its not the fact that all the spectators are ghosts %n or even the fact that the person sitting on the throne looks like the devil himself";
    }

    public void arenaIntro() {
        System.out.printf("welcome to %s!%n", name);

    }

}
