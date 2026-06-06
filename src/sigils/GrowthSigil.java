package sigils;
import engineContext.Game;
import playersContainers.Player;
import cardsHierarchy.Card;

public class GrowthSigil implements TurnStartSigil
{
    @Override
    public void onTurnStart(Card card, Player owner, Game game, int col)
    {
        card.grow();

        if (card.getAge() >= 2)
        {
            game.transformCard(owner, col, "loup");
        }
    }
}