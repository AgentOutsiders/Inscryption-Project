package sigils;

import cardsHierarchy.Animal;
import cardsHierarchy.Card;
import cardsHierarchy.Obstacle;
import engineContext.CardFactory;
import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

public class TouchOfDeathSigilTest
{
    private CardFactory factory;

    @Before
    public void setUp()
    {
        factory = new CardFactory();
    }

    @Test
    public void testOnDamageDealt_killsAnimal()
    {
        TouchOfDeathSigil sigil = new TouchOfDeathSigil();
        Animal target = (Animal) factory.createAnimal("loup");

        sigil.onDamageDealt(target);

        assertTrue(target.isDead());
    }

    @Test
    public void testOnDamageDealt_animal_takesExactly999Damage()
    {
        TouchOfDeathSigil sigil = new TouchOfDeathSigil();
        Animal target = (Animal) factory.createAnimal("grizzly");
        int before = target.getHp();

        sigil.onDamageDealt(target);

        assertEquals(before - 999, target.getHp());
    }

    @Test
    public void testOnDamageDealt_nullTarget_doesNotThrow()
    {
        TouchOfDeathSigil sigil = new TouchOfDeathSigil();

        try
        {
            sigil.onDamageDealt(null);
        }
        catch (Exception e)
        {
            fail("onDamageDealt(null) do not luch exeption");
        }
    }

    @Test
    public void testOnDamageDealt_obstacle_notAffectedByPoison_notKilled()
    {
        TouchOfDeathSigil sigil   = new TouchOfDeathSigil();
        Obstacle obstacle         = factory.createObstacle("rocher");

        sigil.onDamageDealt(obstacle);

        assertFalse(obstacle.isDead());
    }

    @Test
    public void testOnDamageDealt_obstacle_hpUnchanged()
    {
        TouchOfDeathSigil sigil = new TouchOfDeathSigil();
        Obstacle obstacle       = factory.createObstacle("rocher");
        int before              = obstacle.getHp();

        sigil.onDamageDealt(obstacle);

        assertEquals(before, obstacle.getHp());
    }

    @Test
    public void testOnDamageDealt_animal_isAffectedByPoison_returnsTrue()
    {
        Animal animal = (Animal) factory.createAnimal("loup");
        assertTrue(animal.isAffectedByPoison());
    }

    @Test
    public void testOnDamageDealt_calledTwice_targetStillDead()
    {
        TouchOfDeathSigil sigil = new TouchOfDeathSigil();
        Animal target = (Animal) factory.createAnimal("grizzly");

        sigil.onDamageDealt(target);
        sigil.onDamageDealt(target);

        assertTrue(target.isDead());
    }
}