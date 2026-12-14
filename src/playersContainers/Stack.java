package playersContainers;

import cardsHierarchy.Card;
import java.util.ArrayList;

//the stack class, its the draw pile of card
public class Stack
{
    //the liste of card in the stack
    private ArrayList<Card> m_cards;

    //constructer, take a liste of card and copie it
    public Stack(ArrayList<Card> cards)
    {
        m_cards = new ArrayList<>(cards);//copie so we dont modifie the original deck
    }

    //draw the top card from the stack, return null if emty
    public cardsHierarchy.Card drawCard()
    {
        if (m_cards.isEmpty())
        {
            return null;//no more card to draw
        }
        return m_cards.removeLast();//take the last card like a real stack :)
    }
}