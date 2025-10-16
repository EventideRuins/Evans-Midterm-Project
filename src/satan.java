public class satan extends Enemy {
    satan(String type, int health, int damage) {
        super(type, health, damage);
    }

    @Override
    public void attack() {
//stop looking at satan im not happy with him
    }

    //i said stop (unique intro instead of cookie cutter)
    public void introduction() {
        System.out.printf("Satan: you puny human i will tear you limb from limb %n" +
                "I will rip you soul from your body myself %n" +
                "I will personally make sure you spend the rest of your measly existence as nothing more than a" +
                "skidmark on my arenas walls %n" +
                "Initializing final boss fight in %n" +
                "3... please make sure whatever you are doing is absolutely worth it! %n" +
                "2... there is absolutely no chance of you surviving this %n" +
                "1... Im truly sorry");
    }

    //just go away (unique defeat where Evan complements you for wasting your time)
    public void defeat() {
        System.out.printf("wow! Satan's dead... i didn't expect you to get this far in my shity code %n" +
                "i mean... good job i think... this is a waste of probably 30 minutes");
    }
}
