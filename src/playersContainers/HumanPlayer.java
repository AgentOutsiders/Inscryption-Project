package playersContainers;

import cardsHierarchy.Card;
import java.util.ArrayList;

public class HumanPlayer extends Player
{
    public HumanPlayer()
    {
        super();
    }

    public void playCard(int cardIndex, int col, ArrayList<Integer> sacrifices) throws Exception
    {
        Card c = getHand().getCard(cardIndex);

        if (c == null)
        {
            throw new Exception("Carte introuvable à cet index.");
        }
        if (col < 0 || col > 3)
        {
            throw new Exception("Colonne hors limite (0-3).");
        }

        if (getBones() < c.getBoneCost())
        {
            throw new Exception("Pas assez d'os ! (Requis: " + c.getBoneCost() + ", Actuel: " + getBones() + ")");
        }

        int bloodCost = c.getBloodCost();
        if (sacrifices.size() < bloodCost)
        {
            throw new Exception("Nombre de sacrifices insuffisant.");
        }

        for (int sacCol : sacrifices)
        {
            Card sacCard = getCardAt(sacCol);
            if (sacCard == null)
            {
                throw new Exception("Sacrifice invalide : la case " + sacCol + " est vide.");
            }
            if (!sacCard.isSacrificable())
            {
                throw new Exception("Sacrifice invalide : impossible de sacrifier " + sacCard.getName() + " !");
            }
        }

        boolean targetWillBeFree = (getCardAt(col) == null) || sacrifices.contains(col);
        if (!targetWillBeFree)
        {
            throw new Exception("La case " + col + " est déjà occupée.");
        }

        removeBones(c.getBoneCost());

        // 5. APPLICATION DE L'ACTION
        removeBones(c.getBoneCost());

        for (int sacCol : sacrifices)
        {
            Card sacrificedCard = getCardAt(sacCol);
            boolean survives = false;

            for (sigils.SacrificeSigil sigil : sacrificedCard.getSacrificeSigils())
            {
                if (sigil.survivesSacrifice())
                {
                    survives = true;
                }
            }

            if (!survives)
            {
                removeCardAt(sacCol);
            }

            addBones(1);
        }

        setCardAt(col, c);
        getHand().removeCard(cardIndex);
    }
}