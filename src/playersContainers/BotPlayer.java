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
        m_queueSlots = new Card[4];//queue of bot like his brain but smaller
    }


    public void playTurn()
    {
        advanceQueue();//move cards from queue to board if possible

        ArrayList<Integer> emptyQueueSlots = new ArrayList<>();
        for (int i = 0; i < 4; i++)
        {
            if (m_queueSlots[i] == null)//if slot empty we store it
            {
                emptyQueueSlots.add(i);
            }
        }

        if (!emptyQueueSlots.isEmpty())//if bot still have space to play
        {
            Random rand = new Random();

            int cardsToPlay = rand.nextInt(2) + 1;//bot is random idiot
            cardsToPlay = Math.min(cardsToPlay, emptyQueueSlots.size());//dont overflow brain

            for (int i = 0; i < cardsToPlay; i++)
            {
                if (drawCardFromStack() && getHand().getSize() > 0)//take card from deck if possible
                {
                    Card c = getHand().getCard(0);//take first card cuz bot cant think
                    getHand().removeCard(0);

                    int randomIndex = rand.nextInt(emptyQueueSlots.size());//pick random slot like monkey
                    int slot = emptyQueueSlots.get(randomIndex);
                    emptyQueueSlots.remove(randomIndex);//remove slot so dont reuse same

                    m_queueSlots[slot] = c;//put card in queue
                }
            }
        }
    }

    public void advanceQueue()
    {
        for(int i = 0; i < 4; i++)
        {
            if(getCardAt(i) == null && m_queueSlots[i] != null) {//if board empty and queue not
                setCardAt(i, m_queueSlots[i]);
                m_queueSlots[i] = null;//move card from queue to board
            }
        }
    }

    public Card getQueueCardAt(int i)
    {
        return m_queueSlots[i];//return brain slot
    }
}