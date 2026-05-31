package playersContainers;

import cardsHierarchy.Card;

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
        // 1. Les cartes en attente descendent sur le plateau
        advanceQueue();

        // 2. Le bot prépare ses prochaines attaques dans la file d'attente
        for (int i = 0; i < 4; i++)
        {
            // S'il y a un trou dans la file d'attente
            if (m_queueSlots[i] == null)
            {
                // Le bot pioche
                drawCardFromStack();

                // S'il a bien réussi à piocher une carte
                if (getHand().getSize() > 0)
                {
                    // Il prend la première carte de sa main
                    cardsHierarchy.Card c = getHand().getCard(0);

                    // Il la place dans la file d'attente (gratuitement)
                    m_queueSlots[i] = c;

                    // Il la retire de sa main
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