package testingpackage;

abstract class GameCharacter {
    protected final String name;
    protected final int level;

    public GameCharacter(String name, int level) {
        this.name = name;
        this.level = level;
    }

    //test line
    
    
    
    public abstract void attack();
}

interface SpecialAbility {
    void useAbility();
}

record Score(String playerName, int points) { }

final class Warrior extends GameCharacter implements SpecialAbility {
    public Warrior(String name, int level) { super(name, level); }

    @Override
    public void attack() { System.out.println(name + " swings a mighty sword!"); }

    @Override
    public void useAbility() { System.out.println(name + " uses Shield Block!"); }
}

final class Mage extends GameCharacter implements SpecialAbility {
    public Mage(String name, int level) { super(name, level); }

    @Override
    public void attack() { System.out.println(name + " casts a fireball!"); }

    @Override
    public void useAbility() { System.out.println(name + " uses Teleport!"); }
}

final class Archer extends GameCharacter implements SpecialAbility {
    public Archer(String name, int level) { super(name, level); }

    @Override
    public void attack() { System.out.println(name + " shoots an arrow!"); }

    @Override
    public void useAbility() { System.out.println(name + " uses Eagle Eye!"); }
}

public class Main {
    public static void main(String[] args) {
        GameCharacter[] characters = {
            new Warrior("Riddick", 10),
            new Mage("Harry", 15),
            new Archer("Skeleton", 12)
        };

        for (GameCharacter c : characters) {
            c.attack();
            ((SpecialAbility)c).useAbility();
        }

        System.out.println("\n--- High Scores ---");
        Score[] scores = {
            new Score(" Riddick", 1200),
            new Score(" Harry", 2000),
            new Score(" Skeleton", 1500)
        };
        for (Score s : scores) System.out.println(s);
    }
}
