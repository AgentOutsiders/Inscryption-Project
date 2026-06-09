package cardsHierarchy;

import sigils.*;

import java.util.ArrayList;
import java.util.List;

//the base card class, evry card extend this one
public abstract class Card
{
    //the 2 thing evry card have, hp and name
    private int    m_hp;
    private String m_name;

    //constructer, give the name and hp to the card
    public Card(String name, int hp)
    {
        this.m_name = name;
        this.m_hp   = hp;
    }

    //remove hp from the card when it take damage
    public void takeDamage(int amount)
    {
        this.m_hp -= amount;
    }

    //return the hp
    public int getHp()
    {
        return m_hp;
    }

    //return the name
    public String getName()
    {
        return m_name;
    }

    //by default card cost 0 blood, subclass can overide this
    public int getBloodCost()
    {
        return 0;
    }

    //by default card cost 0 bone, subclass can overide this
    public int getBoneCost()
    {
        return 0;
    }

    //card is ded when hp go 0 or lower
    public boolean isDead()
    {
        return m_hp <= 0;
    }

    //by default card cant be sacrified, animal overide this to true
    public boolean isSacrificable()
    {
        return false;
    }

    //return empty liste by default, subclass overide if they have sacrifis sigils
    public ArrayList<SacrificeSigil> getSacrificeSigils()
    {
        return new ArrayList<>();
    }

    //by default card is not afected by poison, animal overide this
    public boolean isAffectedByPoison()
    {
        return false;
    }

    //return empty liste by default for damage sigils
    public ArrayList<DamageDealtSigil> getDamageDealtSigils()
    {
        return new ArrayList<>();
    }

    //return empty liste by default for defens sigils
    public ArrayList<DefenseSigil> getDefenseSigils()
    {
        return new ArrayList<>();
    }

    //by default card do 0 atack damage, animal overide this
    public int getAd()
    {
        return 0;
    }

    //by default age is 0, animal overide this
    public int getAge()
    {
        return 0;
    }

    //by default grow do nothing, only animal get older :)
    public void grow()
    {

    }

    //return empty liste by default for turn start sigils
    public ArrayList<TurnStartSigil> getTurnStartSigils()
    {
        return new ArrayList<>();
    }

    //return empty liste by default for turn end sigils
    public ArrayList<TurnEndSigil> getTurnEndSigils()
    {
        return new ArrayList<>();
    }

    public ArrayList<DamageTakenSigil> getDamageTakenSigils()
    {
        return new ArrayList<>();
    }
}