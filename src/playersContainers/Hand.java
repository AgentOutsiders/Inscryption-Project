package playersContainers;

import cardsHierarchy.Card;
import java.util.ArrayList;

//the hand class, it stock the card the player have in hand
public class Hand
{
    //the liste of card in hand
    private ArrayList<Card> m_cards;

    //constructer, creat a emty hand
    public Hand()
    {
        m_cards = new ArrayList<Card>();
    }

    //add a card to the hand
    public void addCard(Card card)
    {
        m_cards.add(card);
    }

    //remove a card from hand by referense
    public void removeCard(Card card)
    {
        m_cards.remove(card);
    }

    //remove a card from hand by index, check if index is valid before removing
    public void removeCard(int index)
    {
        if (index >= 0 && index < m_cards.size())
        {
            m_cards.remove(index);
        }
    }

    //return a card by index, return null if index not valid
    public Card getCard(int index)
    {
        if (index >= 0 && index < m_cards.size())
        {
            return m_cards.get(index);
        }
        return null;//index out of bound so return null
    }

    //return how many card in hand
    public int getSize()
    {
        return m_cards.size();
    }
}