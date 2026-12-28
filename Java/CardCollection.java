import java.util.ArrayList;

public class CardCollection {

    private ArrayList<Card> cards = new ArrayList<>();

    public void addCard(Card card) {
        cards.add(card);
    }

    public int getTotalCards() {
        return cards.size();
    }

    public void displayCollection() {

    // Write your for-each loop here
    for (Card card : cards) {

    // What method should we call here?
        card.displayCard();
}

    }

}