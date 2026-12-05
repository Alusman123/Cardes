package CardesGame;

public class RedrawCard implements SpecialCard {

    @Override
    public void activate(Player player) {

        if (!player.getHand().isEmpty()) {

            player.getHand().remove(0);

            System.out.println(
                "REDRAW CARD ACTIVATED! First card removed.");
        }
    }
}
