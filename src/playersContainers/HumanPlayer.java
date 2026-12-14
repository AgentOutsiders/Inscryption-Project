package playersContainers;

import cardsHierarchy.Card;
import java.util.ArrayList;

//the human player class, extend player and add the play card logic
public class HumanPlayer extends Player
{
    //constructer, just call parent constructer
    public HumanPlayer()
    {
        super();
    }

    //play a card from hand to the board, throw eror if somthing is wrong
    public void playCard(int cardIndex, int col, ArrayList<Integer> sacrifices) throws Exception
    {
        Card c = getHand().getCard(cardIndex);//get the card we want to play
        if (c == null)
        {
            throw new Exception("Carte introuvable à cet index.");//no card at this index idk
        }

        //check if colum is valid
        if (col < 0 || col > 3)
        {
            throw new Exception("Colonne hors limite (0-3).");
        }

        //check if player have enought bone to play the card
        if (getBones() < c.getBoneCost())
        {
            throw new Exception("Pas assez d'os ! (Requis: " + c.getBoneCost() + ", Actuel: " + getBones() + ")");
        }

        //check if player provide enought sacrifice for blood cost
        int bloodCost = c.getBloodCost();
        if (sacrifices.size() < bloodCost)
        {
            throw new Exception("Nombre de sacrifices insuffisant.");
        }

        //check if every sacrifice is valid, card must exist and be sacrifiable
        for (int sacCol : sacrifices)
        {
            Card sacCard = getCardAt(sacCol);
            if (sacCard == null)
            {
                throw new Exception("Sacrifice invalide : la case " + sacCol + " est vide.");//cant sacrifice emty slot
            }
            if (!sacCard.isSacrificable())
            {
                throw new Exception("Sacrifice invalide : impossible de sacrifier " + sacCard.getName() + " !");//card cant be sacrified
            }
        }

        //check if the target colum will be free after sacrifice, the sacrifice can free the slot :)
        boolean targetWillBeFree = (getCardAt(col) == null) || sacrifices.contains(col);
        if (!targetWillBeFree)
        {
            throw new Exception("La case " + col + " est déjà occupée.");//slot alredy taken
        }

        //remove bone cost, idk why it here twice in the original but ok
        removeBones(c.getBoneCost());

        //apply evry thing now that all check passed
        removeBones(c.getBoneCost());
        for (int sacCol : sacrifices)
        {
            Card sacrificedCard = getCardAt(sacCol);
            boolean survives    = false;

            //check if the sacrified card have a sigil that let it survive sacrifice
            for (sigils.SacrificeSigil sigil : sacrificedCard.getSacrificeSigils())
            {
                if (sigil.survivesSacrifice())
                {
                    survives = true;
                }
            }

            //only remove the card if it dont survive the sacrifice
            if (!survives)
            {
                removeCardAt(sacCol);
            }
            addBones(1);//player get a bone for each sacrifice
        }

        //place the card on the board and remove it from hand
        setCardAt(col, c);
        getHand().removeCard(cardIndex);
    }
}