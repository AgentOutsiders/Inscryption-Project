package sigils;

import cardsHierarchy.Animal;
import engineContext.CardFactory;
import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

public class SharpSigilTest
{
    private CardFactory factory;

    @Before
    public void setUp()
    {
        factory = new CardFactory();
    }

    @Test
    public void testOnDamageTaken_dealsDamageToAttacker()
    {
        SharpSigil sigil   = new SharpSigil();
        Animal attacker    = (Animal) factory.createAnimal("loup");
        int before         = attacker.getHp();

        sigil.onDamageTaken(attacker);

        assertEquals(before - 1, attacker.getHp());
    }

    @Test
    public void testOnDamageTaken_dealsPreciselyOneDamage()
    {
        SharpSigil sigil = new SharpSigil();
        Animal attacker  = (Animal) factory.createAnimal("grizzly");
        int before       = attacker.getHp();

        sigil.onDamageTaken(attacker);

        assertEquals(before - 1, attacker.getHp());
    }

    @Test
    public void testOnDamageTaken_nullAttacker_doesNotThrow()
    {
        SharpSigil sigil = new SharpSigil();

        try
        {
            sigil.onDamageTaken(null);
        }
        catch (Exception e)
        {
            fail("onDamageTaken(null) ne doit pas lancer d'exception");
        }
    }

    @Test
    public void testOnDamageTaken_calledTwice_dealsTwoDamage()
    {
        SharpSigil sigil = new SharpSigil();
        Animal attacker  = (Animal) factory.createAnimal("grizzly");
        int before       = attacker.getHp();

        sigil.onDamageTaken(attacker);
        sigil.onDamageTaken(attacker);

        assertEquals(before - 2, attacker.getHp());
    }

    @Test
    public void testOnDamageTaken_weakAttacker_canKill()
    {
        SharpSigil sigil = new SharpSigil();
        Animal attacker  = (Animal) factory.createAnimal("louveteau");

        for (int i = 0; i < attacker.getHp(); i++)
            sigil.onDamageTaken(attacker);

        assertTrue(attacker.isDead());
    }
}