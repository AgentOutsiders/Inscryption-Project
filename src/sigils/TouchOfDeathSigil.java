package sigils;

public class TouchOfDeathSigil implements DamageDealtSigil
{
    @Override
    public void onDamageDealt(cardsHierarchy.Card target)
    {
        if (target != null && target.isAffectedByPoison())//if target exist and he got poison debuff
        {
            target.takeDamage(999);//one shoot one kill ╾━╤デ╦︻ (▀̿ĺ̯▀̿)
        }
    }
}