package engineContext;

import org.junit.Test;
import static org.junit.Assert.*;

public class AttackContextTest
{
    //construtor

    @Test
    public void testConstructor_setsCorrectDamage()
    {
        AttackContext ctx = new AttackContext(3, 2);
        assertEquals(3, ctx.getDamage());
    }

    @Test
    public void testConstructor_setsCorrectTargetColumn()
    {
        AttackContext ctx = new AttackContext(3, 2);
        assertEquals(2, ctx.getTargetColumn());
    }

    @Test
    public void testConstructor_ignoreCardsIsFalseByDefault()
    {
        AttackContext ctx = new AttackContext(5, 0);
        assertFalse(ctx.getIgnoreCards());
    }

    //demage
    @Test
    public void testSetDamage_updatesValue()
    {
        AttackContext ctx = new AttackContext(1, 0);
        ctx.setDamage(10);
        assertEquals(10, ctx.getDamage());
    }

    @Test
    public void testSetDamage_zeroDamage()
    {
        AttackContext ctx = new AttackContext(5, 0);
        ctx.setDamage(0);
        assertEquals(0, ctx.getDamage());
    }

    @Test
    public void testSetDamage_negativeDamage()
    {
        // Sigils could heal — negative damage should be stored as-is
        AttackContext ctx = new AttackContext(3, 1);
        ctx.setDamage(-2);
        assertEquals(-2, ctx.getDamage());
    }

    //target colom

    @Test
    public void testSetTargetColumn_updatesValue()
    {
        AttackContext ctx = new AttackContext(2, 0);
        ctx.setTargetColumn(3);
        assertEquals(3, ctx.getTargetColumn());
    }

    @Test
    public void testSetTargetColumn_firstColumn()
    {
        AttackContext ctx = new AttackContext(2, 2);
        ctx.setTargetColumn(0);
        assertEquals(0, ctx.getTargetColumn());
    }

    //ignor card

    @Test
    public void testSetIgnoreCards_trueEnablesFlyBehaviour()
    {
        AttackContext ctx = new AttackContext(4, 1);
        ctx.setIgnoreCards(true);
        assertTrue(ctx.getIgnoreCards());
    }

    @Test
    public void testSetIgnoreCards_falseRestoresNormalBehaviour()
    {
        AttackContext ctx = new AttackContext(4, 1);
        ctx.setIgnoreCards(true);
        ctx.setIgnoreCards(false);
        assertFalse(ctx.getIgnoreCards());
    }

    //combined and chained modification

    @Test
    public void testChainedModifications_allFieldsUpdated()
    {
        AttackContext ctx = new AttackContext(1, 0);
        ctx.setDamage(7);
        ctx.setTargetColumn(2);
        ctx.setIgnoreCards(true);

        assertEquals(7,   ctx.getDamage());
        assertEquals(2,   ctx.getTargetColumn());
        assertTrue(ctx.getIgnoreCards());
    }

    @Test
    public void testMultipleSetDamage_lastValueWins()
    {
        AttackContext ctx = new AttackContext(1, 0);
        ctx.setDamage(5);
        ctx.setDamage(9);
        assertEquals(9, ctx.getDamage());
    }
}