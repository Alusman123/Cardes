package CardesGame;

import java.util.ArrayList;
import java.util.Collections;

public class Deck {

    private final ArrayList<Card> cards;

    public Deck() {
        cards = new ArrayList<>();

        for (int i = 1; i <= 10; i++) {
            for (int j = 0; j < 4; j++) {
                cards.add(new Card(i));
            }
        }

        Collections.shuffle(cards);
    }

    public Card drawCard() {

        if (cards.isEmpty()) {
            return null;
        }

        return cards.remove(0);
    }
}
