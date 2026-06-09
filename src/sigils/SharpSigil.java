package sigils;
import cardsHierarchy.Card;

public class SharpSigil implements DamageTakenSigil
{
    @Override
    public void onDamageTaken(Card attacker)
    {
        if (attacker != null)
        {
            attacker.takeDamage(1);
        }
    }
}