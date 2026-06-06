package sigils;

import engineContext.Game;
import playersContainers.Player;
import cardsHierarchy.Card;

public class RunnerSigil implements TurnEndSigil
{
    @Override
    public void onTurnEnd(Card card, Player owner, Game game, int currentCol)
    {
        if (currentCol < 3 && owner.getCardAt(currentCol + 1) == null) {
            owner.setCardAt(currentCol + 1, card);
            owner.removeCardAt(currentCol);
            game.getBattleLogs().add("    [~] " + card.getName() + " se déplace vers la droite.");
        }
        else if (currentCol > 0 && owner.getCardAt(currentCol - 1) == null)
        {
            owner.setCardAt(currentCol - 1, card);
            owner.removeCardAt(currentCol);
            game.getBattleLogs().add("    [~] " + card.getName() + " se déplace vers la gauche.");
        }
    }
}