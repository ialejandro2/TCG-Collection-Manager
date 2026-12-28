public class SpellCard extends Card {

    // Declare your spellType field here
    private String type;


    // Create your constructor here
    public SpellCard(
            String name,
            String description,
            String cardFrame,
            String cardId,
            String type) {

        super(name, description, cardFrame, cardId);
        
        this.type = type;
    
    }


    // Create your displaySpell() method here
    @Override
    public void displayCard(){

        super.displayCard();

        System.out.println("Spell Type: " + type);

    }
}