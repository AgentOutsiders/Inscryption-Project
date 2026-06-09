package sigils;

import engineContext.AttackContext;
import org.junit.Test;

import static org.junit.Assert.*;

public class FlyingSigilTest
{

    @Test
    public void testModifyAttack_setsIgnoreCardsToTrue()
    {
        FlyingSigil sigil   = new FlyingSigil();
        AttackContext ctx   = new AttackContext(3, 0);

        sigil.modifyAttack(ctx);

        assertTrue(ctx.getIgnoreCards());
    }

    @Test
    public void testModifyAttack_doesNotChangeDamage()
    {
        FlyingSigil sigil = new FlyingSigil();
        AttackContext ctx  = new AttackContext(5, 2);

        sigil.modifyAttack(ctx);

        assertEquals(5, ctx.getDamage());
    }

    @Test
    public void testModifyAttack_doesNotChangeTargetColumn()
    {
        FlyingSigil sigil = new FlyingSigil();
        AttackContext ctx  = new AttackContext(2, 3);

        sigil.modifyAttack(ctx);

        assertEquals(3, ctx.getTargetColumn());
    }

    @Test
    public void testModifyAttack_alreadyIgnoring_staysTrue()
    {
        FlyingSigil sigil = new FlyingSigil();
        AttackContext ctx  = new AttackContext(1, 0);
        ctx.setIgnoreCards(true);

        sigil.modifyAttack(ctx);

        assertTrue(ctx.getIgnoreCards());
    }

    @Test
    public void testModifyAttack_zeroDamage_ignoreCardsStillTrue()
    {
        // Edge case: a 0-damage flying attack should still ignore cards
        FlyingSigil sigil = new FlyingSigil();
        AttackContext ctx  = new AttackContext(0, 1);

        sigil.modifyAttack(ctx);

        assertTrue(ctx.getIgnoreCards());
        assertEquals(0, ctx.getDamage());
    }

    @Test
    public void testModifyAttack_calledTwice_stillTrue()
    {
        FlyingSigil sigil = new FlyingSigil();
        AttackContext ctx  = new AttackContext(4, 2);

        sigil.modifyAttack(ctx);
        sigil.modifyAttack(ctx);

        assertTrue(ctx.getIgnoreCards());
    }
}