package cardsHierarchy;

import engineContext.AttackContext;
import sigils.AttackSigil;
import sigils.SacrificeSigil;

import java.util.ArrayList;


public class Animal extends Card
{
    private int m_ad;
    private int m_bloodCost;
    private int m_boneCost;
    private ArrayList<AttackSigil> m_attackSigils;
    private ArrayList<SacrificeSigil> m_sacrificeSigils;

    public Animal(String name, int hp, int ad, int blood, int bone, ArrayList<AttackSigil> attackSigils)
    {
        super(name, hp);
        this.m_ad = ad;
        this.m_bloodCost = blood;
        this.m_boneCost = bone;
        this.m_attackSigils = attackSigils;
    }

    public Animal(Animal other)
    {
        super(other.getName(), other.getHp());
        this.m_ad = other.m_ad;
        this.m_bloodCost = other.m_bloodCost;
        this.m_boneCost = other.m_boneCost;

        this.m_attackSigils = new ArrayList<>(other.getAttackSigils());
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

    public engineContext.AttackContext triggerAttack()
    {
        return new AttackContext(this.m_ad, -1);
    }
}
