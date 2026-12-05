package CardesGame;

import java.util.Random;

public class Game {

    private final Player player;
    private final Random boom;

    public Game() {
        player = new Player(5);
        boom = new Random();
        
    }

    public void startGame() {

        int[] stageHealth = {
            3, 5, 7
        };

        String[] enemies = {
            "'Crashper' The Orc","'Ghartbo' The Demon Guard","'Isogore' The Warhead"
        };

        for (int stage = 0; stage < 3; stage++) {

            System.out.println("\n==================");
            System.out.println("STAGE " + (stage + 1));
            System.out.println("==================");

                Enemy enemy = new Enemy(enemies[stage],stageHealth[stage],stage + 1);

            System.out.println(
                enemy.getName() + " appears with " + enemy.getHp() + " HP!");

            battle(enemy);

            if (player.getHp() <= 0) {

                System.out.println("\nGAME OVER");
                return;
            }

            if (stage < 2) {
                rewardPlayer();
            }
        }

        System.out.println("\nYOU CLEARED CARDES!");
    }

    private int randomHp(int min, int max) {
    return boom.nextInt(max - min + 1) + min;
}
    private void battle(Enemy enemy) {

        while (enemy.getHp() > 0 && player.getHp() > 0) {

            Deck deck = new Deck();

            player.clearHand();
            enemy.clearHand();

            player.addCard(deck.drawCard());
            player.addCard(deck.drawCard());

            enemy.addCard(deck.drawCard());
            enemy.addCard(deck.drawCard());

            player.takeTurn(deck);
            enemy.takeTurn(deck);

            int playerValue = player.getHandValue();
            int enemyValue = enemy.getHandValue();

            System.out.println("\nEnemy Hand: "+ enemy.getHand()+ " = "+ enemyValue);

                    if (playerValue > player.getBustLimit()) {

            System.out.println("You busted!");

            player.takeDamage(1);
        }

        else if (playerValue == enemyValue) {

            System.out.println("Tie! No damage dealt.");
        }

        else if (enemyValue > 21 || playerValue > enemyValue) {

            int difference = playerValue - enemyValue;

            if (difference >= 7) {

                enemy.takeDamage(2);

                System.out.println("CRITICAL HIT! Lucky 7 bonus!");

                System.out.println("You dealt 2 Hit Points!");

            } else {

                enemy.takeDamage(1);

                System.out.println("You dealt 1 Hit Point!");
            }
        }

        else {

            int difference = enemyValue - playerValue;

            if (difference >= 7) {

                player.takeDamage(2);

                System.out.println(
                    enemy.getName() +" landed a CRITICAL HIT!");

                System.out.println("You lost 2 Hit Points!");

            } else {

                player.takeDamage(1);

                System.out.println(enemy.getName() +" dealt 1 Hit Point!");
            }
        }

                    System.out.println("\nPlayer Hit Points: " + player.getHp());

                    System.out.println(enemy.getName() + " Hit Points: " + enemy.getHp());

                player.deactivateBuff();
                }
            }

        private void rewardPlayer() {

        int choice = boom.nextInt(2);

        System.out.println("\nReward Card Earned!");

        switch (choice) {

            case 0:
                new BuffCard().activate(player);
                break;

            case 1:
                new DefenseCard().activate(player);
                break;
        }
        }
    }
