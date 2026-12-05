package CardesGame;

import java.util.Scanner;

public class Player extends Character {

    private boolean buffActive;
    private int defenseCards;
    private int buffCards;

    public Player(int hp) {
        super(hp);

        buffActive = false;
        defenseCards = 0;
        buffCards = 0;
    }

    public void activateBuff() {
        buffActive = true;
    }

    public void deactivateBuff() {
        buffActive = false;
    }

    public boolean isBuffActive() {
        return buffActive;
    }

    public int getBustLimit() {

        if (buffActive) {
            return 24;
        }

        return 21;
    }

    public void addBuffCard() {
        buffCards++;
    }

    public void addDefenseCard() {
        defenseCards++;
    }

    public int getBuffCards() {
        return buffCards;
    }

    public int getDefenseCards() {
        return defenseCards;
    }

    public void useBuffCard() {

        if (buffCards > 0) {

            buffActive = true;
            buffCards--;

            System.out.println("\nBUFF CARD USED!");
            System.out.println("Bust limit increased to 24.");

        } else {

            System.out.println("\nNo Buff Cards available!");
        }
    }

    public void useDefenseCard() {

        if (defenseCards > 0) {

            hp += 2;
            defenseCards--;

            System.out.println("\nDEFENSE CARD USED!");
            System.out.println("+2 HP!");

        } else {

            System.out.println("\nNo Defense Cards available!");
        }
    }

    @Override
    public void takeTurn(Deck deck) {

        Scanner niel = new Scanner(System.in);

        while (true) {

            System.out.println("\n====================");
            System.out.println("HP: " + hp);
            System.out.println("Hand: " + hand);
            System.out.println("Total: " + getHandValue());
            System.out.println("Buff Cards: " + buffCards);
            System.out.println("Defense Cards: " + defenseCards);
            System.out.println("====================");

            if (getHandValue() > getBustLimit()) {

                System.out.println("You Busted!");
                break;
            }

            System.out.println("1. Hit");
            System.out.println("2. Stand");
            System.out.println("3. Use Special Card");

            int choice = niel.nextInt();

            switch (choice) {

                case 1:

                    Card drawn = deck.drawCard();

                    if (drawn != null) {

                        addCard(drawn);

                        System.out.println(
                            "▶You drew: "
                            + drawn
                        );
                    }
                    break;

                case 2:
                    return;

                case 3:

                    System.out.println("\nSPECIAL CARDS");
                    System.out.println("1. Buff Card");
                    System.out.println("2. Defense Card");
                    System.out.println("3. Cancel");

                    int specialChoice = niel.nextInt();

                    switch (specialChoice) {

                        case 1:
                            useBuffCard();
                            break;

                        case 2:
                            useDefenseCard();
                            break;

                        case 3:
                            break;

                        default:
                            System.out.println("Invalid choice.");
                    }

                    break;

                default:
                    System.out.println("Invalid choice.");
            }
            
        }
    }
}
