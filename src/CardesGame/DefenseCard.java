package CardesGame;

public class DefenseCard implements SpecialCard {

    @Override
    public void activate(Player player) {

        player.addDefenseCard();

        System.out.println("You received a Defense Card!");
    }
}
