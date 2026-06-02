package playersContainers;

import cardsHierarchy.Card;
import sigils.SacrificeSigil;

import java.util.ArrayList;

public abstract class Player
{
    private int m_bones;
    private ArrayList<Card> m_deck;
    private Hand m_hand;
    private Stack m_stack;
    private Card[] m_slots;

    public Player()
    {
        m_deck = new ArrayList<Card>();
        m_hand = new Hand();
        m_stack = new Stack(m_deck);
        m_slots = new Card[4];
        m_bones = 0;
    }

    public void setupDeck(java.util.List<Card> cards)
    {
        m_deck.addAll(cards);

        java.util.Collections.shuffle(m_deck);

        m_stack = new Stack(m_deck);
    }

    public boolean drawCardFromStack()
    {
        Card c = m_stack.drawCard();
        if(c != null)
        {
            m_hand.addCard(c);
            return true;
        }
        return false;
    }

    public Hand getHand()
    {
        return m_hand;
    }

    public Card getCardAt(int i)
    {
        return m_slots[i];
    }

    public void setCardAt(int i, Card card)
    {
        m_slots[i] = card;
    }

    public void removeCardAt(int i)
    {
        m_slots[i] = null;
    }

    public void addBones(int amount)
    {
        m_bones += amount;
    }

    public int getBones()
    {
        return m_bones;
    }

    public void removeBones(int amount)
    {
        m_bones -= amount;
        if (m_bones < 0)
        {
            m_bones = 0;
        }
    }

    public ArrayList<SacrificeSigil> getSacrificeSigils()
    {
        return new ArrayList<>();
    }
}
