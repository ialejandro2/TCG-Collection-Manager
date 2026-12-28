

public class MonsterCard extends Card {

    // 1. Monster-specific fields
    private String type;
    private String attribute;
    private int level;
    private int attack;
    private int defense;

    // 2. Constructor
    public MonsterCard(
            String name,
            String description,
            String cardFrame,
            String cardId,
            String type,
            String attribute,
            int level,
            int attack,
            int defense) {

        // Initialize the Card portion
        super(name, description, cardFrame, cardId);

        // Initialize the MonsterCard portion
        this.type = type;
        this.attribute = attribute;
        this.level = level;
        this.attack = attack;
        this.defense = defense;
    }

    // 3. Monster-specific method
    @Override
    public void displayCard() {

        // Reuse the inherited method
        super.displayCard();

        System.out.println("Attribute: " + attribute);
        System.out.println("Type: " + type);
        System.out.println("Level: " + level);
        System.out.println("Attack Points: " + attack);
        System.out.println("Defense Points: " + defense);
    }

    public boolean isStrongMonster( ) {

        if (attack >= 2500) {
            return true;

        } else {
            return false;
        }
    }

    public boolean isHighLevel() {

    if (level >= 7) {
        System.out.println("You're monster is a High Level!");
        return true;


    } else {
        System.out.println("Your monster is not a high level.");
        return false;
    }

}
}

