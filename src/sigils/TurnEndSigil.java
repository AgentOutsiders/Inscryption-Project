package sigils;

import engineContext.Game;
import playersContainers.Player;
import cardsHierarchy.Card;

public interface TurnEndSigil
{
    void onTurnEnd(Card card, Player owner, Game game, int currentCol);//end of turn event for card
}