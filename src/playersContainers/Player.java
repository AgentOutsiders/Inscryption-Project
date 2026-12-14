package playersContainers;

import cardsHierarchy.Card;
import sigils.SacrificeSigil;
import java.util.ArrayList;

//the base player class, both human and bot extend this one
public abstract class Player
{
    //all the stuf a player have
    private int             m_bones;
    private ArrayList<Card> m_deck;
    private Hand            m_hand;
    private Stack           m_stack;
    private Card[]          m_slots;//the 4 slot on the board

    //constructer, creat a player with emty evry thing
    public Player()
    {
        m_deck  = new ArrayList<Card>();
        m_hand  = new Hand();
        m_stack = new Stack(m_deck);
        m_slots = new Card[4];//4 slot on the board
        m_bones = 0;
    }

    //setup the deck with a liste of card, shuffle it and creat the stack
    public void setupDeck(java.util.List<Card> cards)
    {
        m_deck.addAll(cards);
        java.util.Collections.shuffle(m_deck);//shuffle so evry game is diferent :)
        m_stack = new Stack(m_deck);
    }

    //draw a card from the stack and put it in hand, return false if stack is emty
    public boolean drawCardFromStack()
    {
        Card c = m_stack.drawCard();
        if (c != null)
        {
            m_hand.addCard(c);
            return true;
        }
        return false;//stack emty, cant draw
    }

    //return the hand of the player
    public Hand getHand()
    {
        return m_hand;
    }

    //return the card at a slot on the board, can be null if emty
    public Card getCardAt(int i)
    {
        return m_slots[i];
    }

    //place a card at a slot on the board
    public void setCardAt(int i, Card card)
    {
        m_slots[i] = card;
    }

    //remove a card from a slot, set to null
    public void removeCardAt(int i)
    {
        m_slots[i] = null;
    }

    //add bone to the player
    public void addBones(int amount)
    {
        m_bones += amount;
    }

    //return how many bone the player have
    public int getBones()
    {
        return m_bones;
    }

    //remove bone from player, cant go under 0
    public void removeBones(int amount)
    {
        m_bones -= amount;
        if (m_bones < 0)
        {
            m_bones = 0;//cant have negative bone lol
        }
    }

    //return emty liste by default, subclass overide if needed
    public ArrayList<SacrificeSigil> getSacrificeSigils()
    {
        return new ArrayList<>();
    }
}