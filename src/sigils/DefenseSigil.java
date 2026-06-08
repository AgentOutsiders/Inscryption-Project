package sigils;
import engineContext.AttackContext;

public interface DefenseSigil
{
    //modifies enemy atk (stored in AttackContext)
    void modifyEnemyAttack(AttackContext context);
}