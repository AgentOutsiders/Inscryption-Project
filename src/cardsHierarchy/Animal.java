package cardsHierarchy;

import engineContext.AttackContext;
import sigils.*;

import java.util.ArrayList;

//the animaul card class, extends card cuz animal is a card lol
public class Animal extends Card
{
    //all the stuf for the animal
    private int m_ad;
    private int m_bloodCost;
    private int m_boneCost;
    private int m_age = 0; //start at 0 cuz its new born :)

    //6 liste of sigils, one for evry type
    private ArrayList<AttackSigil>      m_attackSigils;
    private ArrayList<SacrificeSigil>   m_sacrificeSigils;
    private ArrayList<DamageDealtSigil> m_damageDealtSigils;
    private ArrayList<DefenseSigil>     m_defenseSigils;
    private ArrayList<TurnStartSigil>   m_turnStartSigils;
    private ArrayList<TurnEndSigil>     m_turnEndSigils;
    private ArrayList<DamageTakenSigil> m_damageTakenSigils;

    //
    //big constructer with evry thing
    //
    public Animal(String name, int hp, int ad, int blood, int bone,
                  ArrayList<AttackSigil> attackSigils,
                  ArrayList<SacrificeSigil> sacrificeSigils,
                  ArrayList<DamageDealtSigil> damageDealtSigils,
                  ArrayList<DefenseSigil> defenseSigils,
                  ArrayList<TurnStartSigil> turnStartSigils,
                  ArrayList<TurnEndSigil> turnEndSigils,
                  ArrayList<DamageTakenSigil> damageTakenSigils)
    {
        super(name, hp);//give name and hp to card parent
        this.m_ad         = ad;
        this.m_bloodCost  = blood;
        this.m_boneCost   = bone;
        //asign all the sigils liste
        this.m_attackSigils      = attackSigils;
        this.m_sacrificeSigils   = sacrificeSigils;
        this.m_damageDealtSigils = damageDealtSigils;
        this.m_defenseSigils     = defenseSigils;
        this.m_turnStartSigils   = turnStartSigils;
        this.m_turnEndSigils     = turnEndSigils;
        this.m_damageTakenSigils = damageTakenSigils;
    }

    //
    //copy constructer, take a other animal and copie evry thing
    //
    public Animal(Animal other)
    {
        super(other.getName(), other.getHp());//copie name and hp from other
        this.m_ad        = other.m_ad;
        this.m_bloodCost = other.m_bloodCost;
        this.m_boneCost  = other.m_boneCost;

        //new liste for each sigil type so we dont share the same referense with other
        this.m_attackSigils      = new ArrayList<>(other.getAttackSigils());
        this.m_sacrificeSigils   = new ArrayList<>(other.getSacrificeSigils());
        this.m_damageDealtSigils = new ArrayList<>(other.getDamageDealtSigils());
        this.m_defenseSigils     = new ArrayList<>(other.getDefenseSigils());
        this.m_turnStartSigils   = new ArrayList<>(other.getTurnStartSigils());
        this.m_turnEndSigils     = new ArrayList<>(other.getTurnEndSigils());
        this.m_damageTakenSigils = new ArrayList<>(other.getDamageTakenSigils());
    }

    //return atack damage
    @Override
    public int getAd()
    {
        return m_ad;
    }

    //return how many blood it cost to play
    @Override
    public int getBloodCost()
    {
        return m_bloodCost;
    }

    //return how many bone it cost to play
    @Override
    public int getBoneCost()
    {
        return m_boneCost;
    }

    //animal can alway be sacrified, so alway true
    @Override
    public boolean isSacrificable()
    {
        return true;
    }

    //return the atack sigils liste
    public ArrayList<AttackSigil> getAttackSigils()
    {
        return m_attackSigils;
    }

    //return the sacrifis sigils liste
    @Override
    public ArrayList<SacrificeSigil> getSacrificeSigils()
    {
        return m_sacrificeSigils;
    }

    //animal can get poison so true
    @Override
    public boolean isAffectedByPoison()
    {
        return true;
    }

    //return the damage dealed sigils liste
    @Override
    public ArrayList<DamageDealtSigil> getDamageDealtSigils()
    {
        return m_damageDealtSigils;
    }

    //creat a atack context with the ad, -1 for the target cuz we dont know yet who we atack
    public engineContext.AttackContext triggerAttack()
    {
        return new AttackContext(this.m_ad, -1);
    }

    //return the defens sigils liste
    @Override
    public ArrayList<DefenseSigil> getDefenseSigils()
    {
        return m_defenseSigils;
    }

    //return age of the animaul
    @Override
    public int getAge()
    {
        return m_age;
    }

    //animal get older by 1, use this each turn or somthing
    @Override
    public void grow()
    {
        m_age++;
    }

    //return the turn start sigils liste
    @Override
    public ArrayList<TurnStartSigil> getTurnStartSigils()
    {
        return m_turnStartSigils;
    }

    //return the turn end sigils liste
    @Override
    public ArrayList<TurnEndSigil> getTurnEndSigils()
    {
        return m_turnEndSigils;
    }

    @Override
    public ArrayList<DamageTakenSigil> getDamageTakenSigils()
    {
        return m_damageTakenSigils;
    }

    //
    //absorb all sigil from a other animaul, usefull for fusion or somthing like that
    //
    public void absorbSigils(Animal other)
    {
        //add evry sigils from other to this animal, all 6 type
        this.m_attackSigils.addAll(other.getAttackSigils());
        this.m_sacrificeSigils.addAll(other.getSacrificeSigils());
        this.m_damageDealtSigils.addAll(other.getDamageDealtSigils());
        this.m_defenseSigils.addAll(other.getDefenseSigils());
        this.m_turnStartSigils.addAll(other.getTurnStartSigils());
        this.m_turnEndSigils.addAll(other.getTurnEndSigils());
        this.m_damageTakenSigils.addAll(other.getDamageTakenSigils());
    }
}