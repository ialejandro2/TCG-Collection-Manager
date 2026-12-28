public class Card {
    
    //Three Fields
    private String name;
    private String description;
    private String card_frame;
    private String card_id;
    
    //Constructor
    public Card(String name, String description, String card_frame, String card_id) {
        this.name = name;
        this.description = description;
        this.card_frame = card_frame;
        this.card_id = card_id;
    }

    //Methods
    public void displayCard() {
        System.out.println("Card Name: " + name);
        System.out.println("Description: " + description);
        System.out.println("Card Frame: " + card_frame);
        System.out.println("Card ID: " + card_id);
    }

}

