//wildcard import

import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        //allows for longer user imputs
        String userInputString = "";
        //basic introduction to the game
        System.out.println("Welcome to The Colosseum");
        //first use of the scanner action
        Scanner userInput = new Scanner(System.in);

        //allows for user to save their name
        System.out.println("What should i call you?");
        String name = userInput.next();
        System.out.printf("alright ill call you %s.%n", name);

        //creates the arena
        colosseumArena colosseum = new colosseumArena();
        //creates new main character
        mainCharacter player = new mainCharacter(name);
        player.introduction();

//do loop making you enter the arena
        do {
            System.out.printf("%n Are you prepared to enter? (type: Enter)");
            userInputString = userInput.next();
        } while (!userInputString.equalsIgnoreCase("Enter") && !userInputString.equalsIgnoreCase("no"));

        if (userInputString.equalsIgnoreCase("Enter")) {
            System.out.printf("You made the right choice %n you are now entering the Colosseum %n Be prepared to fight!%n");
        } else {
            System.out.println("you have made the wrong choice");
            System.exit(0);
        }

        colosseum.arenaIntro();


//do loop allowing you to look around and see whats inside the arena
        do {
            System.out.println("what would you like to do as you enter? (hint: LookAround)");
            userInputString = userInput.next();
        } while (!userInputString.equalsIgnoreCase("LookAround") && !userInputString.equalsIgnoreCase("ignore"));

        if (userInputString.equalsIgnoreCase("LookAround")) {
            System.out.printf("The Colosseum Arena is a large circular battlefield littered with weapons from many battles, %n something seems almost magical about it and no its not the fact that all the spectators are ghosts %n or even the fact that the person sitting on the throne looks like the devil himself");
        } else {
            System.out.println("you chose to not look around, it wont affect you that much anyway (i just thought it was cool)");
        }

        System.out.println("you will now fight your first opponent");
//first array list for round 1 zombies
        //same list 4 times because i couldnt figure out how to stop it pulling the same character over and over again
        ArrayList<zombie> randomZombie = new ArrayList<>();
        randomZombie.add(new zombie("Biter", 5, 3));
        randomZombie.add(new zombie("Zombie Wolf", 8, 6));
        randomZombie.add(new zombie("Freshly Turned Zombie", 15, 4));
        randomZombie.add(new zombie("Damage Zombie", 10, 10));
        randomZombie.add(new zombie("Tanky Zombie", 25, 2));
        randomZombie.add(new zombie("Weak Zombie", 2, 1));
        randomZombie.add(new zombie("Mini Zombie", 5, 9));
        randomZombie.add(new zombie("Biter", 5, 3));
        randomZombie.add(new zombie("Zombie Wolf", 8, 6));
        randomZombie.add(new zombie("Freshly Turned Zombie", 15, 4));
        randomZombie.add(new zombie("Damage Zombie", 10, 10));
        randomZombie.add(new zombie("Tanky Zombie", 25, 2));
        randomZombie.add(new zombie("Weak Zombie", 2, 1));
        randomZombie.add(new zombie("Mini Zombie", 5, 9));
        randomZombie.add(new zombie("Biter", 5, 3));
        randomZombie.add(new zombie("Zombie Wolf", 8, 6));
        randomZombie.add(new zombie("Freshly Turned Zombie", 15, 4));
        randomZombie.add(new zombie("Damage Zombie", 10, 10));
        randomZombie.add(new zombie("Tanky Zombie", 25, 2));
        randomZombie.add(new zombie("Weak Zombie", 2, 1));
        randomZombie.add(new zombie("Mini Zombie", 5, 9));
        randomZombie.add(new zombie("Biter", 5, 3));
        randomZombie.add(new zombie("Zombie Wolf", 8, 6));
        randomZombie.add(new zombie("Freshly Turned Zombie", 15, 4));
        randomZombie.add(new zombie("Damage Zombie", 10, 10));
        randomZombie.add(new zombie("Tanky Zombie", 25, 2));
        randomZombie.add(new zombie("Weak Zombie", 2, 1));
        randomZombie.add(new zombie("Mini Zombie", 5, 9));
//lets you know the game is randomizing what zombie you will fight
        System.out.println("Now generating random Zombie");
//randomizes the enemy spawn
        Collections.shuffle(randomZombie);
        Enemy randomCombatant1 = randomZombie.getFirst();
        System.out.printf("you are now fighting %s%n", randomCombatant1.type);
//5 sets of combat loops allowing player to fight 5 enemies prior to boss
        while (player.health > 0 && randomCombatant1.health > 0) {
            System.out.printf("%n the %S has %d health", randomCombatant1.type, randomCombatant1.health);
            System.out.println("it is now your turn");
            System.out.println("what would you like to do? (1. attack 2. cast heal)");
            String Choice = userInput.next();
//user inputs allowing player to heal or attack
            if (Choice.equals("1")) {
                player.attackEnemies(randomCombatant1);
            } else if (Choice.equals("2")) {
                //Allows player to heal leveling up through the game
                player.castHeal();
            } else {
                System.out.println("invalid option please select 1 or 2");
            }
            //if player defeats enemy then it will end loop and send you to next fight
            if (randomCombatant1.health <= 0) {
                System.out.println("enemy defeated round one over");
                break;
            }
//basic script telling you what the enemy does
            System.out.println("enemies turn");
            randomCombatant1.attack(player);
//tells both player and enemy health instead of having to guess
            System.out.println("Player health: " + player.health);
            System.out.println("Enemy Health: " + randomCombatant1.health);
//death comand that ends game
            if (player.health <= 0) {
                System.out.println("you died");
                System.exit(0);
            }
        }
        System.out.println("congratulations you have completed Zombie round 1, prepare for round 2");
        System.out.println("Now generating random Zombie");


        Collections.shuffle(randomZombie);
        Enemy randomCombatant2 = randomZombie.getFirst();
        System.out.printf("you are now fighting %s%n", randomCombatant2.type);

        while (player.health > 0 && randomCombatant2.health > 0) {
            System.out.printf("%n the %S has %d health", randomCombatant2.type, randomCombatant2.health);
            System.out.println("it is now your turn");
            System.out.println("what would you like to do? (1. attack 2. cast heal)");
            String Choice = userInput.next();

            if (Choice.equals("1")) {
                player.attackEnemies(randomCombatant2);
            } else if (Choice.equals("2")) {
                player.castHeal();
            } else {
                System.out.println("invalid option please select 1 or 2");
            }
            if (randomCombatant2.health <= 0) {
                System.out.println("enemy defeated round two over");
                break;
            }

            System.out.println("enemies turn");
            randomCombatant2.attack(player);

            System.out.println("Player health: " + player.health);
            System.out.println("Enemy Health: " + randomCombatant2.health);

            if (player.health <= 0) {
                System.out.println("you died");
                System.exit(0);
            }
        }

        System.out.println("congratulations you have completed Zombie round 2, prepare for round 3");
        System.out.println("Now generating random Zombie");


        Collections.shuffle(randomZombie);
        Enemy randomCombatant3 = randomZombie.getFirst();
        System.out.printf("you are now fighting %s%n", randomCombatant3.type);

        while (player.health > 0 && randomCombatant3.health > 0) {
            System.out.printf("%n the %S has %d health", randomCombatant3.type, randomCombatant3.health);
            System.out.println("it is now your turn");
            System.out.println("what would you like to do? (1. attack 2. cast heal)");
            String Choice = userInput.next();

            if (Choice.equals("1")) {
                player.attackEnemies(randomCombatant3);
            } else if (Choice.equals("2")) {
                player.castHeal();
            } else {
                System.out.println("invalid option please select 1 or 2");
            }
            if (randomCombatant3.health <= 0) {
                System.out.println("enemy defeated round three over");
                break;
            }

            System.out.println("enemies turn");
            randomCombatant3.attack(player);

            System.out.println("Player health: " + player.health);
            System.out.println("Enemy Health: " + randomCombatant3.health);

            if (player.health <= 0) {
                System.out.println("you died");
                System.exit(0);
            }
        }

        System.out.println("congratulations you have completed Zombie round 3, prepare for round 4");
        System.out.println("Now generating random Zombie");


        Collections.shuffle(randomZombie);
        Enemy randomCombatant4 = randomZombie.getFirst();
        System.out.printf("you are now fighting %s%n", randomCombatant4.type);

        while (player.health > 0 && randomCombatant4.health > 0) {
            System.out.printf("%n the %S has %d health", randomCombatant4.type, randomCombatant4.health);
            System.out.println("it is now your turn");
            System.out.println("what would you like to do? (1. attack 2. cast heal)");
            String Choice = userInput.next();

            if (Choice.equals("1")) {
                player.attackEnemies(randomCombatant4);
            } else if (Choice.equals("2")) {
                player.castHeal();
            } else {
                System.out.println("invalid option please select 1 or 2");
            }
            if (randomCombatant4.health <= 0) {
                System.out.println("enemy defeated round four over");
                break;
            }

            System.out.println("enemies turn");
            randomCombatant4.attack(player);

            System.out.println("Player health: " + player.health);
            System.out.println("Enemy Health: " + randomCombatant4.health);

            if (player.health <= 0) {
                System.out.println("you died");
                System.exit(0);
            }
        }

        System.out.println("congratulations you have completed Zombie round 4, prepare for round 5");
        System.out.println("Now generating random Zombie");


        Collections.shuffle(randomZombie);
        Enemy randomCombatant5 = randomZombie.getFirst();
        System.out.printf("you are now fighting %s%n", randomCombatant5.type);

        while (player.health > 0 && randomCombatant5.health > 0) {
            System.out.printf("%n the %S has %d health", randomCombatant5.type, randomCombatant5.health);
            System.out.println("it is now your turn");
            System.out.println("what would you like to do? (1. attack 2. cast heal)");
            String Choice = userInput.next();

            if (Choice.equals("1")) {
                player.attackEnemies(randomCombatant5);
            } else if (Choice.equals("2")) {
                player.castHeal();
            } else {
                System.out.println("invalid option please select 1 or 2");
            }
            if (randomCombatant5.health <= 0) {
                System.out.println("enemy defeated round five over");
                break;
            }

            System.out.println("enemies turn");
            randomCombatant5.attack(player);

            System.out.println("Player health: " + player.health);
            System.out.println("Enemy Health: " + randomCombatant5.health);

            if (player.health <= 0) {
                System.out.println("you died");
                System.exit(0);
            }
        }
//unique enemy spawning
        System.out.printf("you hear a voice boom from above %n Satan: you have done well to pass the first round of" +
                "combat but now i think its time for you to face your first real challenge %n" +
                "*as you stand covered in the blood of zombies their body's fallen beneath you a loud roar can be heard above you%n*");

        System.out.printf("Mysterious Woman's Voice: you cant beat that thing on your own you need my help! %n" +
                "you can borrow some of my power here you go!");
//player levels up increasing health and damage
        player.levelUp1();
//summons boss
        bossZombie kingZombie = new bossZombie("King Zombie", 50, 9);

        System.out.printf("Preparing King Zombie %n");

        kingZombie.Introduction();

        while (player.health > 0 && kingZombie.health > 0) {
            System.out.printf("%n the %S has %d health", kingZombie.type, kingZombie.health);
            System.out.println("it is now your turn");
            System.out.println("what would you like to do? (1. attack 2. cast heal)");
            String Choice = userInput.next();

            if (Choice.equals("1")) {
                player.attackEnemies(kingZombie);
            } else if (Choice.equals("2")) {
                player.castHeal();
            } else {
                System.out.println("invalid option please select 1 or 2");
            }
            if (kingZombie.health <= 0) {
                System.out.println("King Zombie defeated returning arena to normal");
                break;
            }

            System.out.println("enemies turn");
            kingZombie.attack(player);

            System.out.println("Player health: " + player.health);
            System.out.println("Enemy Health: " + kingZombie.health);

            if (player.health <= 0) {
                System.out.println("you died");
                System.exit(0);
            }
        }

        kingZombie.defeat();

        System.out.println("You will now begin the Skeleton Stage");

        ArrayList<skeleton> randomSkeleton = new ArrayList<>();
        randomSkeleton.add(new skeleton("Skeleton", 15, 6));
        randomSkeleton.add(new skeleton("Bones", 1, 0));
        randomSkeleton.add(new skeleton("Draugr", 25, 7));
        randomSkeleton.add(new skeleton("Large Skeleton", 40, 5));
        randomSkeleton.add(new skeleton("Withered Skeleton", 10, 15));
        randomSkeleton.add(new skeleton("Small Skeleton", 5, 13));
        randomSkeleton.add(new skeleton("Animal Skeleton", 15, 6));
        randomSkeleton.add(new skeleton("Brute Skeleton", 30, 8));
        randomSkeleton.add(new skeleton("Shambling Skeleton", 10, 5));
        randomSkeleton.add(new skeleton("Skeleton Pirate", 25, 8));
        randomSkeleton.add(new skeleton("Skeleton", 15, 6));
        randomSkeleton.add(new skeleton("Bones", 1, 0));
        randomSkeleton.add(new skeleton("Draugr", 25, 7));
        randomSkeleton.add(new skeleton("Large Skeleton", 40, 5));
        randomSkeleton.add(new skeleton("Withered Skeleton", 10, 15));
        randomSkeleton.add(new skeleton("Small Skeleton", 5, 13));
        randomSkeleton.add(new skeleton("Animal Skeleton", 15, 6));
        randomSkeleton.add(new skeleton("Brute Skeleton", 30, 8));
        randomSkeleton.add(new skeleton("Shambling Skeleton", 10, 5));
        randomSkeleton.add(new skeleton("Skeleton Pirate", 25, 8));
        randomSkeleton.add(new skeleton("Skeleton", 15, 6));
        randomSkeleton.add(new skeleton("Bones", 1, 0));
        randomSkeleton.add(new skeleton("Draugr", 25, 7));
        randomSkeleton.add(new skeleton("Large Skeleton", 40, 5));
        randomSkeleton.add(new skeleton("Withered Skeleton", 10, 15));
        randomSkeleton.add(new skeleton("Small Skeleton", 5, 13));
        randomSkeleton.add(new skeleton("Animal Skeleton", 15, 6));
        randomSkeleton.add(new skeleton("Brute Skeleton", 30, 8));
        randomSkeleton.add(new skeleton("Shambling Skeleton", 10, 5));
        randomSkeleton.add(new skeleton("Skeleton Pirate", 25, 8));
        randomSkeleton.add(new skeleton("Skeleton", 15, 6));
        randomSkeleton.add(new skeleton("Bones", 1, 0));
        randomSkeleton.add(new skeleton("Draugr", 25, 7));
        randomSkeleton.add(new skeleton("Large Skeleton", 40, 5));
        randomSkeleton.add(new skeleton("Withered Skeleton", 10, 15));
        randomSkeleton.add(new skeleton("Small Skeleton", 5, 13));
        randomSkeleton.add(new skeleton("Animal Skeleton", 15, 6));
        randomSkeleton.add(new skeleton("Brute Skeleton", 30, 8));
        randomSkeleton.add(new skeleton("Shambling Skeleton", 10, 5));
        randomSkeleton.add(new skeleton("Skeleton Pirate", 25, 8));

        System.out.println("Now Initializing Skeletons");

        Collections.shuffle(randomSkeleton);
        Enemy randomSkeleton1 = randomSkeleton.getFirst();
        System.out.printf("you are now fighting %s%n", randomSkeleton1.type);

        while (player.health > 0 && randomSkeleton1.health > 0) {
            System.out.printf("%n the %S has %d health", randomSkeleton1.type, randomSkeleton1.health);
            System.out.println("it is now your turn");
            System.out.println("what would you like to do? (1. attack 2. cast heal)");
            String Choice = userInput.next();

            if (Choice.equals("1")) {
                player.attackEnemies(randomSkeleton1);
            } else if (Choice.equals("2")) {
                player.castHeal2();
            } else {
                System.out.println("invalid option please select 1 or 2");
            }
            if (randomSkeleton1.health <= 0) {
                System.out.println("enemy defeated round one over");
                break;
            }

            System.out.println("enemies turn");
            randomSkeleton1.attack(player);

            System.out.println("Player health: " + player.health);
            System.out.println("Enemy Health: " + randomSkeleton1.health);

            if (player.health <= 0) {
                System.out.println("you died");
                System.exit(0);
            }
        }
        System.out.println("congratulations you have completed Skeleton round 1, prepare for round 2");
        System.out.println("Now generating random Skeleton");

        Collections.shuffle(randomSkeleton);
        Enemy randomSkeleton2 = randomSkeleton.getFirst();
        System.out.printf("you are now fighting %s%n", randomSkeleton2.type);

        while (player.health > 0 && randomSkeleton2.health > 0) {
            System.out.printf("%n the %S has %d health", randomSkeleton2.type, randomSkeleton2.health);
            System.out.println("it is now your turn");
            System.out.println("what would you like to do? (1. attack 2. cast heal)");
            String Choice = userInput.next();

            if (Choice.equals("1")) {
                player.attackEnemies(randomSkeleton2);
            } else if (Choice.equals("2")) {
                player.castHeal2();
            } else {
                System.out.println("invalid option please select 1 or 2");
            }
            if (randomSkeleton2.health <= 0) {
                System.out.println("enemy defeated round one over");
                break;
            }

            System.out.println("enemies turn");
            randomSkeleton2.attack(player);

            System.out.println("Player health: " + player.health);
            System.out.println("Enemy Health: " + randomSkeleton2.health);

            if (player.health <= 0) {
                System.out.println("you died");
                System.exit(0);
            }
        }
        System.out.println("congratulations you have completed Skeleton round 2, prepare for round 3");
        System.out.println("Now generating random Skeleton");

        Collections.shuffle(randomSkeleton);
        Enemy randomSkeleton3 = randomSkeleton.getFirst();
        System.out.printf("you are now fighting %s%n", randomSkeleton3.type);

        while (player.health > 0 && randomSkeleton3.health > 0) {
            System.out.printf("%n the %S has %d health", randomSkeleton3.type, randomSkeleton3.health);
            System.out.println("it is now your turn");
            System.out.println("what would you like to do? (1. attack 2. cast heal)");
            String Choice = userInput.next();

            if (Choice.equals("1")) {
                player.attackEnemies(randomSkeleton3);
            } else if (Choice.equals("2")) {
                player.castHeal2();
            } else {
                System.out.println("invalid option please select 1 or 2");
            }
            if (randomSkeleton3.health <= 0) {
                System.out.println("enemy defeated round one over");
                break;
            }

            System.out.println("enemies turn");
            randomSkeleton3.attack(player);

            System.out.println("Player health: " + player.health);
            System.out.println("Enemy Health: " + randomSkeleton3.health);

            if (player.health <= 0) {
                System.out.println("you died");
                System.exit(0);
            }
        }
        System.out.println("congratulations you have completed Skeleton round 3, prepare for round 4");
        System.out.println("Now generating random Skeleton");

        Collections.shuffle(randomSkeleton);
        Enemy randomSkeleton4 = randomSkeleton.getFirst();
        System.out.printf("you are now fighting %s%n", randomSkeleton4.type);

        while (player.health > 0 && randomSkeleton4.health > 0) {
            System.out.printf("%n the %S has %d health", randomSkeleton4.type, randomSkeleton4.health);
            System.out.println("it is now your turn");
            System.out.println("what would you like to do? (1. attack 2. cast heal)");
            String Choice = userInput.next();

            if (Choice.equals("1")) {
                player.attackEnemies(randomSkeleton4);
            } else if (Choice.equals("2")) {
                player.castHeal2();
            } else {
                System.out.println("invalid option please select 1 or 2");
            }
            if (randomSkeleton4.health <= 0) {
                System.out.println("enemy defeated round one over");
                break;
            }

            System.out.println("enemies turn");
            randomSkeleton4.attack(player);

            System.out.println("Player health: " + player.health);
            System.out.println("Enemy Health: " + randomSkeleton4.health);

            if (player.health <= 0) {
                System.out.println("you died");
                System.exit(0);
            }
        }
        System.out.println("congratulations you have completed Skeleton round 4, prepare for round 5");
        System.out.println("Now generating random Skeleton");

        Collections.shuffle(randomSkeleton);
        Enemy randomSkeleton5 = randomSkeleton.getFirst();
        System.out.printf("you are now fighting %s%n", randomSkeleton5.type);

        while (player.health > 0 && randomSkeleton5.health > 0) {
            System.out.printf("%n the %S has %d health", randomSkeleton5.type, randomSkeleton5.health);
            System.out.println("it is now your turn");
            System.out.println("what would you like to do? (1. attack 2. cast heal)");
            String Choice = userInput.next();

            if (Choice.equals("1")) {
                player.attackEnemies(randomSkeleton5);
            } else if (Choice.equals("2")) {
                player.castHeal2();
            } else {
                System.out.println("invalid option please select 1 or 2");
            }
            if (randomSkeleton5.health <= 0) {
                System.out.println("enemy defeated round one over");
                break;
            }

            System.out.println("enemies turn");
            randomSkeleton5.attack(player);

            System.out.println("Player health: " + player.health);
            System.out.println("Enemy Health: " + randomSkeleton5.health);

            if (player.health <= 0) {
                System.out.println("you died");
                System.exit(0);
            }
        }
        System.out.printf("congratulations you have completed Skeleton round 5, prepare for your next major challenge %n" +
                "Satan in growing anger: you dare defile my arena you puny human! well then i guess ill just send my lapdog %n" +
                "Mysterious Woman's Voice: this isn't good! his pat is a huge... i don't have time for this take this!");


        player.levelUp2();

        bossSkeleton dragonSkeleton = new bossSkeleton("Skeletal Dragon", 125, 17);

        System.out.printf("Preparing Skeletal Dragon %n");

        dragonSkeleton.Introduction();

        while (player.health > 0 && dragonSkeleton.health > 0) {
            System.out.printf("%n the %S has %d health", dragonSkeleton.type, dragonSkeleton.health);
            System.out.println("it is now your turn");
            System.out.println("what would you like to do? (1. attack 2. cast heal)");
            String Choice = userInput.next();

            if (Choice.equals("1")) {
                player.attackEnemies(dragonSkeleton);
            } else if (Choice.equals("2")) {
                player.castHeal2();
            } else {
                System.out.println("invalid option please select 1 or 2");
            }
            if (dragonSkeleton.health <= 0) {
                System.out.println("Skeletal Dragon defeated returning arena to normal");
                break;
            }

            System.out.println("enemies turn");
            dragonSkeleton.attack(player);

            System.out.println("Player health: " + player.health);
            System.out.println("Enemy Health: " + dragonSkeleton.health);

            if (player.health <= 0) {
                System.out.println("you died");
                System.exit(0);
            }
        }

        dragonSkeleton.defeat();

        System.out.printf("Skeletal Dragon defeated good job, your final challenge awaits %n" +
                "now beginning Gladiator phase");

        System.out.println("Satan: YOU DARE KILL MY LAPDOG I WILL HAVE YOU BEHEADED");

        ArrayList<gladiator> randomGladiator = new ArrayList<>();
        randomGladiator.add(new gladiator("Axe Gladiator", 70, 14));
        randomGladiator.add(new gladiator("Maul Gladiator", 50, 19));
        randomGladiator.add(new gladiator("Sword Gladiator", 100, 16));
        randomGladiator.add(new gladiator("Huge Gladiator", 125, 23));
        randomGladiator.add(new gladiator("Dagger Gladiator", 20, 35));
        randomGladiator.add(new gladiator("Katana Gladiator", 90, 21));
        randomGladiator.add(new gladiator("Axe Gladiator", 70, 14));
        randomGladiator.add(new gladiator("Maul Gladiator", 50, 19));
        randomGladiator.add(new gladiator("Sword Gladiator", 100, 16));
        randomGladiator.add(new gladiator("Huge Gladiator", 125, 23));
        randomGladiator.add(new gladiator("Dagger Gladiator", 20, 35));
        randomGladiator.add(new gladiator("Katana Gladiator", 90, 21));
        randomGladiator.add(new gladiator("Axe Gladiator", 70, 14));
        randomGladiator.add(new gladiator("Maul Gladiator", 50, 19));
        randomGladiator.add(new gladiator("Sword Gladiator", 100, 16));
        randomGladiator.add(new gladiator("Huge Gladiator", 125, 23));
        randomGladiator.add(new gladiator("Dagger Gladiator", 20, 35));
        randomGladiator.add(new gladiator("Katana Gladiator", 90, 21));
        randomGladiator.add(new gladiator("Axe Gladiator", 70, 14));
        randomGladiator.add(new gladiator("Maul Gladiator", 50, 19));
        randomGladiator.add(new gladiator("Sword Gladiator", 100, 16));
        randomGladiator.add(new gladiator("Huge Gladiator", 125, 23));
        randomGladiator.add(new gladiator("Dagger Gladiator", 20, 35));
        randomGladiator.add(new gladiator("Katana Gladiator", 90, 21));

        System.out.println("Now Initializing Gladiators");

        Collections.shuffle(randomGladiator);
        Enemy randomGladiator1 = randomGladiator.getFirst();
        System.out.printf("you are now fighting %s%n", randomGladiator1.type);

        while (player.health > 0 && randomGladiator1.health > 0) {
            System.out.printf("%n the %S has %d health", randomGladiator1.type, randomGladiator1.health);
            System.out.println("it is now your turn");
            System.out.println("what would you like to do? (1. attack 2. cast heal)");
            String Choice = userInput.next();

            if (Choice.equals("1")) {
                player.attackEnemies(randomGladiator1);
            } else if (Choice.equals("2")) {
                player.castHeal3();
            } else {
                System.out.println("invalid option please select 1 or 2");
            }
            if (randomGladiator1.health <= 0) {
                System.out.println("enemy defeated round one over");
                break;
            }

            System.out.println("enemies turn");
            randomGladiator1.attack(player);

            System.out.println("Player health: " + player.health);
            System.out.println("Enemy Health: " + randomGladiator1.health);

            if (player.health <= 0) {
                System.out.println("you died");
                System.exit(0);
            }
        }
        System.out.println("congratulations you have completed Gladiator round 1, prepare for round 2");
        System.out.println("Now generating random Gladiator");

        Collections.shuffle(randomGladiator);
        Enemy randomGladiator2 = randomGladiator.getFirst();
        System.out.printf("you are now fighting %s%n", randomGladiator2.type);

        while (player.health > 0 && randomGladiator2.health > 0) {
            System.out.printf("%n the %S has %d health", randomGladiator2.type, randomGladiator2.health);
            System.out.println("it is now your turn");
            System.out.println("what would you like to do? (1. attack 2. cast heal)");
            String Choice = userInput.next();

            if (Choice.equals("1")) {
                player.attackEnemies(randomGladiator2);
            } else if (Choice.equals("2")) {
                player.castHeal3();
            } else {
                System.out.println("invalid option please select 1 or 2");
            }
            if (randomGladiator2.health <= 0) {
                System.out.println("enemy defeated round two over");
                break;
            }

            System.out.println("enemies turn");
            randomGladiator2.attack(player);

            System.out.println("Player health: " + player.health);
            System.out.println("Enemy Health: " + randomGladiator2.health);

            if (player.health <= 0) {
                System.out.println("you died");
                System.exit(0);
            }
        }
        System.out.println("congratulations you have completed Gladiator round 2, prepare for round 3");
        System.out.println("Now generating random Gladiator");

        Collections.shuffle(randomGladiator);
        Enemy randomGladiator3 = randomGladiator.getFirst();
        System.out.printf("you are now fighting %s%n", randomGladiator3.type);

        while (player.health > 0 && randomGladiator3.health > 0) {
            System.out.printf("%n the %S has %d health", randomGladiator3.type, randomGladiator3.health);
            System.out.println("it is now your turn");
            System.out.println("what would you like to do? (1. attack 2. cast heal)");
            String Choice = userInput.next();

            if (Choice.equals("1")) {
                player.attackEnemies(randomGladiator3);
            } else if (Choice.equals("2")) {
                player.castHeal3();
            } else {
                System.out.println("invalid option please select 1 or 2");
            }
            if (randomGladiator3.health <= 0) {
                System.out.println("enemy defeated round three over");
                break;
            }

            System.out.println("enemies turn");
            randomGladiator3.attack(player);

            System.out.println("Player health: " + player.health);
            System.out.println("Enemy Health: " + randomGladiator3.health);

            if (player.health <= 0) {
                System.out.println("you died");
                System.exit(0);
            }
        }
        System.out.println("congratulations you have completed Gladiator round 3, prepare for round 4");
        System.out.println("Now generating random Gladiator");

        Collections.shuffle(randomGladiator);
        Enemy randomGladiator4 = randomGladiator.getFirst();
        System.out.printf("you are now fighting %s%n", randomGladiator4.type);

        while (player.health > 0 && randomGladiator4.health > 0) {
            System.out.printf("%n the %S has %d health", randomGladiator4.type, randomGladiator4.health);
            System.out.println("it is now your turn");
            System.out.println("what would you like to do? (1. attack 2. cast heal)");
            String Choice = userInput.next();

            if (Choice.equals("1")) {
                player.attackEnemies(randomGladiator4);
            } else if (Choice.equals("2")) {
                player.castHeal3();
            } else {
                System.out.println("invalid option please select 1 or 2");
            }
            if (randomGladiator4.health <= 0) {
                System.out.println("enemy defeated round one over");
                break;
            }

            System.out.println("enemies turn");
            randomGladiator4.attack(player);

            System.out.println("Player health: " + player.health);
            System.out.println("Enemy Health: " + randomGladiator4.health);

            if (player.health <= 0) {
                System.out.println("you died");
                System.exit(0);
            }
        }
        System.out.println("congratulations you have completed Gladiator round 4, prepare for round 5");
        System.out.println("Now generating random Gladiator");

        Collections.shuffle(randomGladiator);
        Enemy randomGladiator5 = randomGladiator.getFirst();
        System.out.printf("you are now fighting %s%n", randomGladiator5.type);

        while (player.health > 0 && randomGladiator5.health > 0) {
            System.out.printf("%n the %S has %d health", randomGladiator5.type, randomGladiator5.health);
            System.out.println("it is now your turn");
            System.out.println("what would you like to do? (1. attack 2. cast heal)");
            String Choice = userInput.next();

            if (Choice.equals("1")) {
                player.attackEnemies(randomGladiator5);
            } else if (Choice.equals("2")) {
                player.castHeal3();
            } else {
                System.out.println("invalid option please select 1 or 2");
            }
            if (randomGladiator5.health <= 0) {
                System.out.println("enemy defeated round five over");
                break;
            }

            System.out.println("enemies turn");
            randomGladiator5.attack(player);

            System.out.println("Player health: " + player.health);
            System.out.println("Enemy Health: " + randomGladiator5.health);

            if (player.health <= 0) {
                System.out.println("you died");
                System.exit(0);
            }
        }
        System.out.println("congratulations you have completed Gladiator round 5, prepare for... chaos");
        System.out.printf("Satan: Really? Really now? You killed all my gladiators? Now that's just impressive... %n" +
                "too bad i HAVE to kill you now... you were a nice plaything while you lasted... %n" +
                "i am still mad about my dragon... that took a lot work to tame");

        satan satan = new satan("Satan", 500, 30);

        satan.introduction();

        player.levelUp3();

        while (player.health > 0 && satan.health > 0) {
            System.out.printf("%n the %S has %d health", satan.type, satan.health);
            System.out.println("it is now your turn");
            System.out.println("what would you like to do? (1. attack 2. cast heal)");
            String Choice = userInput.next();

            if (Choice.equals("1")) {
                player.attackEnemies(satan);
            } else if (Choice.equals("2")) {
                player.castHeal4();
            } else {
                System.out.println("invalid option please select 1 or 2");
            }
            if (satan.health <= 0) {
                System.out.println("Satan defeated returning arena to normal");
                break;
            }

            System.out.println("enemies turn");
            satan.attack(player);

            System.out.println("Player health: " + player.health);
            System.out.println("Enemy Health: " + satan.health);

            if (player.health <= 0) {
                System.out.println("you died");
                System.exit(0);
            }
        }

        satan.defeat();
        System.exit(0);
    }
}