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
}