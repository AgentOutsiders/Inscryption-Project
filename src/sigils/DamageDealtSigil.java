package sigils;

public interface DamageDealtSigil
{
    // Méthode appelée juste après avoir infligé des dégâts à une cible
    void onDamageDealt(cardsHierarchy.Card target);
}