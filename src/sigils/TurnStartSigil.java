package sigils;
import engineContext.Game;
import playersContainers.Player;
import cardsHierarchy.Card;

public interface TurnStartSigil
{
    void onTurnStart(Card card, Player owner, Game game, int col);//and there is the start
}