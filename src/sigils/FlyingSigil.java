package sigils;

import engineContext.AttackContext;

public class FlyingSigil implements AttackSigil
{
    @Override
    public void modifyAttack(AttackContext context)
    {
        context.setIgnoreCards(true);
    }
}
