package sigils;
import engineContext.AttackContext;

public class StinkySigil implements DefenseSigil
{
    @Override
    public void modifyEnemyAttack(AttackContext context)
    {
        int newDamage = context.getDamage() - 1;
        if (newDamage < 0)
        {
            newDamage = 0;
        }
        context.setDamage(newDamage);
    }
}