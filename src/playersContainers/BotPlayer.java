package playersContainers;

import cardsHierarchy.Animal;
import cardsHierarchy.Card;
import sigils.DamageDealtSigil;
import sigils.DefenseSigil;
import sigils.StinkySigil;
import sigils.TouchOfDeathSigil;

import java.util.ArrayList;

public class BotPlayer extends Player
{
    private Card[] m_queueSlots;

    public BotPlayer()
    {
        super();
        m_queueSlots = new Card[4];
    }

    public void playTurn()
    {
        advanceQueue();

        for (int i = 0; i < 4; i++)
        {
            if (m_queueSlots[i] == null)
            {
                drawCardFromStack();

                if (getHand().getSize() > 0)
                {
                    cardsHierarchy.Card c = getHand().getCard(0);

                    m_queueSlots[i] = c;

                    getHand().removeCard(0);
                }
            }
        }
    }

    public void advanceQueue()
    {
        for(int i = 0; i < 4; i++)
        {
            if(getCardAt(i) == null && m_queueSlots[i] != null) {
                setCardAt(i, m_queueSlots[i]);
                m_queueSlots[i] = null;
            }
        }
    }

    public Card getQueueCardAt(int i)
    {
        return m_queueSlots[0];
    }
}