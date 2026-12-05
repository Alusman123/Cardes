package CardesGame;

import java.util.ArrayList;

public abstract class Character {

    protected int hp;
    protected ArrayList<Card> hand;

    public Character(int hp) {
        this.hp = hp;
        hand = new ArrayList<>();
    }

    public void addCard(Card card) {
        hand.add(card);
    }

    public void clearHand() {
        hand.clear();
    }

    public int getHandValue() {

        int total = 0;

        for (Card card : hand) {
            total += card.getValue();
        }

        return total;
    }

    public int getHp() {
        return hp;
    }

    public void takeDamage(int damage) {
        hp -= damage;
    }

    public ArrayList<Card> getHand() {
        return hand;
    }

    public abstract void takeTurn(Deck deck);
}
