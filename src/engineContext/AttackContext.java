package engineContext;

//the atack context, it stock all the info about a atack when it happen
public class AttackContext
{
    private int     m_damage;
    private int     m_targetColumn;
    private boolean m_ignoreCards; //for fly sigil later, flying card ignore card in front

    //constructer, creat a atack with damage and target colum
    public AttackContext(int damage, int targetColumn)
    {
        this.m_damage       = damage;
        this.m_targetColumn = targetColumn;
        this.m_ignoreCards  = false; //by default we dont ignore card, normal atack
    }

    //return how many damage the atack do
    public int getDamage()
    {
        return m_damage;
    }

    //change the damage of the atack, usefull for sigil that modifie damage
    public void setDamage(int damage)
    {
        this.m_damage = damage;
    }

    //return witch colum we atacking
    public int getTargetColumn()
    {
        return m_targetColumn;
    }

    //change the target colum, sigil like airborn can use this :)
    public void setTargetColumn(int col)
    {
        this.m_targetColumn = col;
    }

    //return if the atack ignore card in front or not
    public boolean getIgnoreCards()
    {
        return m_ignoreCards;
    }

    //set if we ignore card or not, fly sigil will set this to true
    public void setIgnoreCards(boolean ignore)
    {
        this.m_ignoreCards = ignore;
    }
}