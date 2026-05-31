package engineContext;

public class AttackContext
{
    private int m_damage;
    private int m_targetColumn;
    private boolean m_ignoreCards; // Pour les cartes volantes plus tard

    // Constructeur
    public AttackContext(int damage, int targetColumn)
    {
        this.m_damage = damage;
        this.m_targetColumn = targetColumn;
        this.m_ignoreCards = false; // Par défaut, on n'ignore pas les cartes
    }

    // --- Getters et Setters demandés par Game.java ---

    public int getDamage()
    {
        return m_damage;
    }

    public void setDamage(int damage)
    {
        this.m_damage = damage;
    }

    public int getTargetColumn()
    {
        return m_targetColumn;
    }

    public void setTargetColumn(int col)
    {
        this.m_targetColumn = col;
    }

    public boolean getIgnoreCards()
    {
        return m_ignoreCards;
    }

    public void setIgnoreCards(boolean ignore)
    {
        this.m_ignoreCards = ignore;
    }
}