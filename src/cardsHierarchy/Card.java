package cardsHierarchy;

import sigils.AttackSigil;
import sigils.DamageDealtSigil;
import sigils.SacrificeSigil;

import java.util.ArrayList;
import java.util.List;

public abstract class Card
{
    private int m_hp;
    private String m_name;


    public Card(String name, int hp)
    {
        this.m_name = name;
        this.m_hp = hp;
    }

    public void takeDamage(int amount)
    {
        this.m_hp -= amount;
    }

    public int getHp()
    {
        return m_hp;
    }

    public String getName()
    {
        return m_name;
    }

    public int getBloodCost()
    {
        return 0;
    }

    public int getBoneCost()
    {
        return 0;
    }

    public boolean isDead()
    {
        return m_hp <= 0;
    }

    public boolean isSacrificable()
    {
        return false;
    }

    public java.util.ArrayList<SacrificeSigil> getSacrificeSigils()
    {
        return new ArrayList<>();
    }

    public boolean isAffectedByPoison()
    {
        return false;
    }

    public java.util.ArrayList<DamageDealtSigil> getDamageDealtSigils()
    {
        return new ArrayList<>();
    }

    public java.util.ArrayList<sigils.DefenseSigil> getDefenseSigils()
    {
        return new ArrayList<>();
    }

    public int getAd()
    {
        return 0;
    }

    public int getAge()
    {
        return 0;
    }
    public void grow()
    {

    }

    public ArrayList<sigils.TurnStartSigil> getTurnStartSigils()
    {
        return new java.util.ArrayList<>();
    }
}