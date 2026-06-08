package sigils;
import engineContext.AttackContext;

public class StinkySigil implements DefenseSigil
{
    @Override
    public void modifyEnemyAttack(AttackContext context)
    {
        int newDamage = context.getDamage() - 1;//enemy hit but he do less dmg cuz smell bad
        if (newDamage < 0)//cant go below 0 or it become healing
        {
            newDamage = 0;
        }
        context.setDamage(newDamage);//apply the nerf on damage
    }
}