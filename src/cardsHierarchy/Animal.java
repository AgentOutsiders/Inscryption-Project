package cardsHierarchy;

import engineContext.AttackContext;
import sigils.AttackSigil;
import java.util.List;

public class Animal extends Card {
    private int m_ad;
    private int m_bloodCost;
    private int m_boneCost;
    private List<AttackSigil> m_attackSigils;

    public Animal(String name, int hp, int ad, int blood, int bone, java.util.List<sigils.AttackSigil> attackSigils) {
        super(name, hp);
        this.m_ad = ad;
        this.m_bloodCost = blood;
        this.m_boneCost = bone;
        this.m_attackSigils = attackSigils;
    }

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

    public java.util.List<sigils.AttackSigil> getAttackSigils()
    {
        return m_attackSigils;
    }

    public engineContext.AttackContext triggerAttack()
    {
        return new AttackContext(this.m_ad, -1);
    }

}
