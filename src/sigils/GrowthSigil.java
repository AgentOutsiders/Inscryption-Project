package sigils;

import engineContext.Game;
import playersContainers.Player;
import cardsHierarchy.Card;

public class GrowthSigil implements TurnStartSigil
{
    @Override
    public void onTurnStart(Card card, Player owner, Game game, int col)
    {
        card.grow();//the card get old and old and old and older

        if (card.getAge() >= 2)//if card is realy old
        {
            game.transformCard(owner, col, "loup");//baby wolf become big wolf
        }
    }
}