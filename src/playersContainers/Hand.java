package playersContainers;

import cardsHierarchy.Card;
import java.util.ArrayList;

public class Hand
{
    private ArrayList<Card> m_cards;

    public Hand()
    {
        m_cards = new ArrayList<Card>();
    }

    public void addCard(Card card)
    {
        m_cards.add(card);
    }

    public void removeCard(Card card)
    {
        m_cards.remove(card);
    }

    public Card getCard(int index)
    {
        if(index >= 0 && index < m_cards.size())
        {
            return m_cards.get(index);
        }
        return null;
    }

    public int getSize()
    {
        return m_cards.size();
    }

}