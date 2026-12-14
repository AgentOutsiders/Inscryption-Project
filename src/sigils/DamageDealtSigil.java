package sigils;

public interface DamageDealtSigil
{
    //method activited immediately after inflicting dmg on target
    void onDamageDealt(cardsHierarchy.Card target);
}