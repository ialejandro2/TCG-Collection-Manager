public class TrapCard extends Card {

    private String type;


    // Constructor
    public TrapCard(
            String name,
            String description,
            String cardFrame,
            String cardId,
            String type) {

        super(name, description, cardFrame, cardId);
        
        this.type = type;
    
    }


    //displayTrap() method
    @Override
    public void displayCard(){

        super.displayCard();

        System.out.println("Trap Type: " + type);

    }
}