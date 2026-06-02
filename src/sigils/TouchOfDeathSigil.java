package sigils;

public class TouchOfDeathSigil implements DamageDealtSigil
{
    @Override
    public void onDamageDealt(cardsHierarchy.Card target)
    {
        if (target != null && target.isAffectedByPoison())
        {
            target.takeDamage(999);
        }
    }
}