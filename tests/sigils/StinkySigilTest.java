package sigils;

import engineContext.AttackContext;
import org.junit.Test;

import static org.junit.Assert.*;

public class StinkySigilTest
{
    @Test
    public void testModifyEnemyAttack_reducesDamageByOne()
    {
        StinkySigil sigil  = new StinkySigil();
        AttackContext ctx  = new AttackContext(3, 0);

        sigil.modifyEnemyAttack(ctx);

        assertEquals(2, ctx.getDamage());
    }

    @Test
    public void testModifyEnemyAttack_oneDamage_becomesZero()
    {
        StinkySigil sigil = new StinkySigil();
        AttackContext ctx  = new AttackContext(1, 0);

        sigil.modifyEnemyAttack(ctx);

        assertEquals(0, ctx.getDamage());
    }

    @Test
    public void testModifyEnemyAttack_zeroDamage_staysZero()
    {
        StinkySigil sigil = new StinkySigil();
        AttackContext ctx  = new AttackContext(0, 0);

        sigil.modifyEnemyAttack(ctx);

        assertEquals(0, ctx.getDamage());
    }

    @Test
    public void testModifyEnemyAttack_doesNotGoBelowZero()
    {
        StinkySigil sigil = new StinkySigil();
        AttackContext ctx  = new AttackContext(0, 2);

        sigil.modifyEnemyAttack(ctx);

        assertTrue(ctx.getDamage() >= 0);
    }

    @Test
    public void testModifyEnemyAttack_doesNotChangeTargetColumn()
    {
        StinkySigil sigil = new StinkySigil();
        AttackContext ctx  = new AttackContext(4, 3);

        sigil.modifyEnemyAttack(ctx);

        assertEquals(3, ctx.getTargetColumn());
    }

    @Test
    public void testModifyEnemyAttack_doesNotChangeIgnoreCards()
    {
        StinkySigil sigil = new StinkySigil();
        AttackContext ctx  = new AttackContext(2, 1);

        sigil.modifyEnemyAttack(ctx);

        assertFalse(ctx.getIgnoreCards());
    }

    @Test
    public void testModifyEnemyAttack_calledTwice_reducesByTwo()
    {
        StinkySigil sigil = new StinkySigil();
        AttackContext ctx  = new AttackContext(5, 0);

        sigil.modifyEnemyAttack(ctx);
        sigil.modifyEnemyAttack(ctx);

        assertEquals(3, ctx.getDamage());
    }

    @Test
    public void testModifyEnemyAttack_highDamage_reducedCorrectly()
    {
        StinkySigil sigil = new StinkySigil();
        AttackContext ctx  = new AttackContext(10, 0);

        sigil.modifyEnemyAttack(ctx);

        assertEquals(9, ctx.getDamage());
    }
}