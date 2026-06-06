package sigils;
import engineContext.AttackContext;

public interface DefenseSigil
{
    // Modifie l'attaque de l'ennemi (qui est stockée dans le AttackContext)
    void modifyEnemyAttack(AttackContext context);
}