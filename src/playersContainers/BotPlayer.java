package playersContainers;

import cardsHierarchy.Animal;
import cardsHierarchy.Card;
import sigils.DamageDealtSigil;
import sigils.DefenseSigil;
import sigils.StinkySigil;
import sigils.TouchOfDeathSigil;

import java.util.ArrayList;
import java.util.Random;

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

        ArrayList<Integer> emptyQueueSlots = new ArrayList<>();
        for (int i = 0; i < 4; i++)
        {
            if (m_queueSlots[i] == null)
            {
                emptyQueueSlots.add(i);
            }
        }

        if (!emptyQueueSlots.isEmpty())
        {
            Random rand = new Random();

            int cardsToPlay = rand.nextInt(2) + 1;
            cardsToPlay = Math.min(cardsToPlay, emptyQueueSlots.size());

            for (int i = 0; i < cardsToPlay; i++)
            {
                if (drawCardFromStack() && getHand().getSize() > 0)
                {
                    Card c = getHand().getCard(0);
                    getHand().removeCard(0);

                    int randomIndex = rand.nextInt(emptyQueueSlots.size());
                    int slot = emptyQueueSlots.get(randomIndex);
                    emptyQueueSlots.remove(randomIndex);

                    m_queueSlots[slot] = c;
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
        return m_queueSlots[i];
    }
}