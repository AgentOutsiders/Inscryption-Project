package playersContainers;

import cardsHierarchy.Card;
import java.util.ArrayList;

public class HumanPlayer extends Player
{
    public HumanPlayer()
    {
        super();
    }

    // --- NOUVEAU : La logique pure de placement ---
    public void playCard(int cardIndex, int col, ArrayList<Integer> sacrifices) throws Exception
    {
        Card c = getHand().getCard(cardIndex);

        // 1. Validations de base
        if (c == null)
        {
            throw new Exception("Carte introuvable à cet index.");
        }
        if (col < 0 || col > 3)
        {
            throw new Exception("Colonne hors limite (0-3).");
        }

        // 2. Validation des Os
        if (getBones() < c.getBoneCost())
        {
            throw new Exception("Pas assez d'os ! (Requis: " + c.getBoneCost() + ", Actuel: " + getBones() + ")");
        }

        // 3. Validation du Sang
        int bloodCost = c.getBloodCost();
        if (sacrifices.size() < bloodCost)
        {
            throw new Exception("Nombre de sacrifices insuffisant.");
        }

        for (int sacCol : sacrifices)
        {
            if (getCardAt(sacCol) == null)
            {
                throw new Exception("Sacrifice invalide : la case " + sacCol + " est vide.");
            }
        }

        // 4. Validation de la place
        boolean targetWillBeFree = (getCardAt(col) == null) || sacrifices.contains(col);
        if (!targetWillBeFree)
        {
            throw new Exception("La case " + col + " est déjà occupée.");
        }

        // 5. APPLICATION DE L'ACTION (Si on arrive ici, tout est légal !)
        removeBones(c.getBoneCost());

        for (int sacCol : sacrifices)
        {
            removeCardAt(sacCol);
            addBones(1);
        }

        setCardAt(col, c);
        getHand().removeCard(cardIndex);
    }
}