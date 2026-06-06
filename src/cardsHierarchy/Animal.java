package cardsHierarchy;

import engineContext.AttackContext;
import sigils.AttackSigil;
import sigils.DamageDealtSigil;
import sigils.DefenseSigil;
import sigils.SacrificeSigil;

import java.util.ArrayList;


public class Animal extends Card
{
    private int m_ad;
    private int m_bloodCost;
    private int m_boneCost;
    private int m_age = 0;

    private ArrayList<AttackSigil> m_attackSigils;
    private ArrayList<SacrificeSigil> m_sacrificeSigils;
    private ArrayList<DamageDealtSigil> m_damageDealtSigils;
    private ArrayList<DefenseSigil> m_defenseSigils;
    private ArrayList<sigils.TurnStartSigil> m_turnStartSigils;


    public Animal(String name, int hp, int ad, int blood, int bone,
                  ArrayList<AttackSigil> attackSigils,
                  ArrayList<SacrificeSigil> sacrificeSigils,
                  ArrayList<DamageDealtSigil> damageDealtSigils,
                  ArrayList<DefenseSigil> defenseSigils,
                  ArrayList<TurnStartSigil> turnStartSigils)
    {
        super(name, hp);
        this.m_ad = ad;
        this.m_bloodCost = blood;
        this.m_boneCost = bone;
        this.m_attackSigils = attackSigils;
        this.m_sacrificeSigils = sacrificeSigils;
        this.m_damageDealtSigils = damageDealtSigils;
        this.m_defenseSigils = defenseSigils;
    }

    public Animal(Animal other)
    {
        super(other.getName(), other.getHp());
        this.m_ad = other.m_ad;
        this.m_bloodCost = other.m_bloodCost;
        this.m_boneCost = other.m_boneCost;

        this.m_attackSigils = new ArrayList<>(other.getAttackSigils());
        this.m_sacrificeSigils = new ArrayList<>(other.getSacrificeSigils());
        this.m_damageDealtSigils = new ArrayList<>(other.getDamageDealtSigils());
        this.m_defenseSigils = new ArrayList<>(other.getDefenseSigils());
    }

    @Override
    public int getAd()
    {
        return m_ad;
    }

    @Override
    public int getBloodCost()
    {
        return m_bloodCost;
    }

    @Override
    public int getBoneCost()
    {
        return m_boneCost;
    }

    @Override
    public boolean isSacrificable()
    {
        return true;
    }

    public ArrayList<AttackSigil> getAttackSigils()
    {
        return m_attackSigils;
    }

    @Override
    public ArrayList<SacrificeSigil> getSacrificeSigils()
    {
        return m_sacrificeSigils;
    }

    @Override
    public boolean isAffectedByPoison()
    {
        return true;
    }

    @Override
    public java.util.ArrayList<DamageDealtSigil> getDamageDealtSigils()
    {
        return m_damageDealtSigils;
    }

    public engineContext.AttackContext triggerAttack()
    {
        return new AttackContext(this.m_ad, -1);
    }

    @Override
    public ArrayList<DefenseSigil> getDefenseSigils()
    {
        return m_defenseSigils;
    }
}
