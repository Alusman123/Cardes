package CardesGame;

public class Enemy extends Character {

    private final String name;
    private final int stage;

    public Enemy(String name, int hp, int stage) {
        super(hp);
        this.name = name;
        this.stage = stage;
    }

            @Override
        public void takeTurn(Deck deck) {

            if(stage == 1) {
                return;
            }

            if(stage == 2) {

                int hits = 0;

                while(getHandValue() < 17 && hits < 2) {
                    addCard(deck.drawCard());
                    hits++;
                }
            }

            if(stage == 3) {

                while(getHandValue() < 19) {
                    Card drawn = deck.drawCard();
                    if(drawn != null) {
                        addCard(drawn);
                    }
                }
            }
        }

    public String getName() {
        return name;
    }
}
