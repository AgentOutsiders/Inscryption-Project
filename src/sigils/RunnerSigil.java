package sigils;

import engineContext.Game;
import playersContainers.Player;
import cardsHierarchy.Card;

public class RunnerSigil implements TurnEndSigil
{
    @Override
    public void onTurnEnd(Card card, Player owner, Game game, int currentCol)
    {
        if (currentCol < 3 && owner.getCardAt(currentCol + 1) == null) {//if right is free go right
            owner.setCardAt(currentCol + 1, card);
            owner.removeCardAt(currentCol);//remove card from old place
            game.getBattleLogs().add("    [~] " + card.getName() + " se déplace vers la droite.");
        }
        else if (currentCol > 0 && owner.getCardAt(currentCol - 1) == null)//if cant go right try left
        {
            owner.setCardAt(currentCol - 1, card);
            owner.removeCardAt(currentCol);//same thing but left :D
            game.getBattleLogs().add("    [~] " + card.getName() + " se déplace vers la gauche.");
        }
    }
}