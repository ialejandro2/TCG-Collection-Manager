public class CollectionItem {
    //Fields
    private Card card;                                  
    private String rarity;
    private String edition;
    private int quantity;

    //Constructor
    public CollectionItem(Card card, String rarity, String edition, int quantity) {
        this.card = card;
        this.rarity = rarity;
        this.edition = edition;
        this.quantity = quantity;

    }

    //Method
    public void displayItem() {
        
        card.displayCard();

        System.out.println("Card Rarity: " + rarity);
        System.out.println("Edition: " + edition);
        System.out.println("Quantity: " + quantity);


    }

    /**
     * Increases the quantity of cards owned.
     *
     * @param amount the number of copies to add;
     *               must be greater than zero
     */
    public void addQuantity(int amount) {
        if (amount > 0) {
           quantity += amount;
        } else {
            System.out.println("Invalid amount!");
        }

}


}
