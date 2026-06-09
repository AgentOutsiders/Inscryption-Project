package engineContext;

import cardsHierarchy.Animal;
import cardsHierarchy.Card;
import cardsHierarchy.Obstacle;
import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

public class CardFactoryTest
{
    private CardFactory factory;

    @Before
    public void setUp()
    {
        factory = new CardFactory();
    }

    // ─── createAnimal — cas nominaux ──────────────────────────────────────────

    @Test
    public void testCreateAnimal_loup_isNotNull()
    {
        Animal a = factory.createAnimal("loup");
        assertNotNull(a);
    }

    @Test
    public void testCreateAnimal_loup_hasCorrectName()
    {
        Animal a = factory.createAnimal("loup");
        assertEquals("Loup", a.getName());
    }

    @Test
    public void testCreateAnimal_loup_hasPositiveAttack()
    {
        Animal a = factory.createAnimal("loup");
        assertTrue(a.getAd() > 0);
    }

    @Test
    public void testCreateAnimal_loup_hasPositiveHp()
    {
        Animal a = factory.createAnimal("loup");
        assertTrue(a.getHp() > 0);
    }

    @Test
    public void testCreateAnimal_grizzly_isNotNull()
    {
        Animal a = factory.createAnimal("grizzly");
        assertNotNull(a);
    }

    @Test
    public void testCreateAnimal_grizzly_hasMoreHpThanLoup()
    {
        // Grizzly (6 hp) should tank more than a wolf (2 hp)
        Animal grizzly = factory.createAnimal("grizzly");
        Animal loup    = factory.createAnimal("loup");
        assertTrue(grizzly.getHp() > loup.getHp());
    }

    @Test
    public void testCreateAnimal_hermine_isNotNull()
    {
        assertNotNull(factory.createAnimal("hermine"));
    }

    @Test
    public void testCreateAnimal_coyote_hasBoneCost()
    {
        // Coyote costs bones, not blood
        Animal coyote = factory.createAnimal("coyote");
        assertTrue(coyote.getBoneCost() > 0);
    }

    @Test
    public void testCreateAnimal_ecureuil_hasZeroAttack()
    {
        // Squirrel is a sacrifice target — attack should be 0
        Animal ecureuil = factory.createAnimal("ecureuil");
        assertEquals(0, ecureuil.getAd());
    }

    @Test
    public void testCreateAnimal_caseInsensitive()
    {
        // Factory should accept "LOUP", "Loup", "loup" the same way
        Animal a = factory.createAnimal("LOUP");
        assertNotNull(a);
        assertEquals("Loup", a.getName());
    }

    // ─── createAnimal — copies indépendantes ──────────────────────────────────

    @Test
    public void testCreateAnimal_returnsDifferentInstances()
    {
        // Two calls must return two distinct objects (copy constructor)
        Animal a1 = factory.createAnimal("loup");
        Animal a2 = factory.createAnimal("loup");
        assertNotSame(a1, a2);
    }

    @Test
    public void testCreateAnimal_damagingCopyDoesNotAffectNext()
    {
        // Mutating the first copy must not change the second copy
        Animal a1 = factory.createAnimal("loup");
        Animal a2 = factory.createAnimal("loup");
        int originalHp = a2.getHp();

        a1.takeDamage(1);

        assertEquals(originalHp, a2.getHp());
    }

    // ─── createAnimal — id inconnu ────────────────────────────────────────────

    @Test
    public void testCreateAnimal_unknownId_returnsNullOrThrows()
    {
        // Either null (fallback switch default) or an exception is acceptable
        try
        {
            Animal a = factory.createAnimal("drakon");
            assertNull(a); // fallback path returns null
        }
        catch (IllegalArgumentException e)
        {
            // xml path throws — also acceptable
        }
    }

    // ─── createObstacle — cas nominaux ────────────────────────────────────────

    @Test
    public void testCreateObstacle_rocher_isNotNull()
    {
        Obstacle o = factory.createObstacle("rocher");
        assertNotNull(o);
    }

    @Test
    public void testCreateObstacle_rocher_hasCorrectName()
    {
        Obstacle o = factory.createObstacle("rocher");
        assertEquals("Rocher", o.getName());
    }

    @Test
    public void testCreateObstacle_rocher_hasPositiveHp()
    {
        Obstacle o = factory.createObstacle("rocher");
        assertTrue(o.getHp() > 0);
    }

    @Test
    public void testCreateObstacle_sapin_isNotNull()
    {
        Obstacle o = factory.createObstacle("sapin");
        assertNotNull(o);
    }

    @Test
    public void testCreateObstacle_sapin_hasLessHpThanRocher()
    {
        // Sapin (3 hp) is weaker than Rocher (5 hp)
        Obstacle sapin  = factory.createObstacle("sapin");
        Obstacle rocher = factory.createObstacle("rocher");
        assertTrue(sapin.getHp() < rocher.getHp());
    }

    @Test
    public void testCreateObstacle_caseInsensitive()
    {
        Obstacle o = factory.createObstacle("ROCHER");
        assertNotNull(o);
        assertEquals("Rocher", o.getName());
    }

    // ─── createObstacle — copies indépendantes ────────────────────────────────

    @Test
    public void testCreateObstacle_returnsDifferentInstances()
    {
        Obstacle o1 = factory.createObstacle("rocher");
        Obstacle o2 = factory.createObstacle("rocher");
        assertNotSame(o1, o2);
    }

    @Test
    public void testCreateObstacle_damagingCopyDoesNotAffectNext()
    {
        Obstacle o1 = factory.createObstacle("rocher");
        Obstacle o2 = factory.createObstacle("rocher");
        int originalHp = o2.getHp();

        o1.takeDamage(2);

        assertEquals(originalHp, o2.getHp());
    }

    // ─── createObstacle — id inconnu ──────────────────────────────────────────

    @Test
    public void testCreateObstacle_unknownId_returnsNullOrThrows()
    {
        try
        {
            Obstacle o = factory.createObstacle("volcan");
            assertNull(o);
        }
        catch (IllegalArgumentException e)
        {
            // xml path — acceptable
        }
    }

    // ─── Sigil lists are never null ───────────────────────────────────────────

    @Test
    public void testCreateAnimal_attackSigilListNotNull()
    {
        Animal a = factory.createAnimal("loup");
        assertNotNull(a.getAttackSigils());
    }

    @Test
    public void testCreateAnimal_defenseSigilListNotNull()
    {
        Animal a = factory.createAnimal("loup");
        assertNotNull(a.getDefenseSigils());
    }

    @Test
    public void testCreateAnimal_sacrificeSigilListNotNull()
    {
        Animal a = factory.createAnimal("loup");
        assertNotNull(a.getSacrificeSigils());
    }

    @Test
    public void testCreateAnimal_turnStartSigilListNotNull()
    {
        Animal a = factory.createAnimal("loup");
        assertNotNull(a.getTurnStartSigils());
    }

    @Test
    public void testCreateAnimal_turnEndSigilListNotNull()
    {
        Animal a = factory.createAnimal("loup");
        assertNotNull(a.getTurnEndSigils());
    }
}