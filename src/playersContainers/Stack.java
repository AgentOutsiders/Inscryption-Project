package playersContainers;

import cardsHierarchy.Card;
import java.util.ArrayList;

public class Stack
{
    private ArrayList<Card> m_cards;

    public Stack(ArrayList<Card> cards)
    {
        m_cards = new ArrayList<>(cards);
    }

    public cardsHierarchy.Card drawCard()
    {
        if (m_cards.isEmpty())
        {
            return null;
        }
        return m_cards.removeLast();
    }
}
