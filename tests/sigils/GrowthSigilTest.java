package sigils;

import cardsHierarchy.Animal;
import cardsHierarchy.Card;
import engineContext.CardFactory;
import engineContext.Game;
import playersContainers.HumanPlayer;
import org.junit.Before;
import org.junit.Test;

import java.util.ArrayList;

import static org.junit.Assert.*;

public class GrowthSigilTest
{
    private CardFactory factory;
    private Game        game;
    private HumanPlayer human;

    @Before
    public void setUp()
    {
        factory = new CardFactory();
        ArrayList<Animal> deck = new ArrayList<>();
        for (int i = 0; i < 10; i++)
            deck.add((Animal) factory.createAnimal("loup"));
        game  = new Game(deck);
        human = game.getHumanPlayer();
    }

    @Test
    public void testOnTurnStart_cardAgeIncrements()
    {
        GrowthSigil sigil = new GrowthSigil();
        Animal card = (Animal) factory.createAnimal("louveteau");
        int before = card.getAge();

        sigil.onTurnStart(card, human, game, 0);

        assertEquals(before + 1, card.getAge());
    }

    @Test
    public void testOnTurnStart_belowAge2_noTransform()
    {
        GrowthSigil sigil = new GrowthSigil();
        Animal card = (Animal) factory.createAnimal("louveteau");
        human.setCardAt(0, card);

        sigil.onTurnStart(card, human, game, 0);

        assertEquals(card, human.getCardAt(0));
    }

    @Test
    public void testOnTurnStart_atAge2_transformsToLoup()
    {
        GrowthSigil sigil = new GrowthSigil();
        Animal card = (Animal) factory.createAnimal("louveteau");
        human.setCardAt(0, card);

        sigil.onTurnStart(card, human, game, 0);
        sigil.onTurnStart(card, human, game, 0);

        Card transformed = human.getCardAt(0);
        assertNotNull(transformed);
        assertEquals("Loup", transformed.getName());
    }

    @Test
    public void testOnTurnStart_atAge2_replacesOriginalCard()
    {
        GrowthSigil sigil = new GrowthSigil();
        Animal card = (Animal) factory.createAnimal("louveteau");
        human.setCardAt(0, card);

        sigil.onTurnStart(card, human, game, 0);
        sigil.onTurnStart(card, human, game, 0);

        assertNotSame(card, human.getCardAt(0));
    }

    @Test
    public void testOnTurnStart_age1_cardNotYetTransformed()
    {
        GrowthSigil sigil = new GrowthSigil();
        Animal card = (Animal) factory.createAnimal("louveteau");
        human.setCardAt(0, card);

        sigil.onTurnStart(card, human, game, 0);

        assertEquals(1, card.getAge());
        assertEquals(card, human.getCardAt(0));
    }

    @Test
    public void testOnTurnStart_transformAddsLogEntry()
    {
        GrowthSigil sigil = new GrowthSigil();
        Animal card = (Animal) factory.createAnimal("louveteau");
        human.setCardAt(0, card);
        game.clearBattleLogs();

        sigil.onTurnStart(card, human, game, 0);
        sigil.onTurnStart(card, human, game, 0);

        assertFalse(game.getBattleLogs().isEmpty());
    }

    @Test
    public void testOnTurnStart_noTransformNoLogAdded()
    {
        GrowthSigil sigil = new GrowthSigil();
        Animal card = (Animal) factory.createAnimal("louveteau");
        human.setCardAt(0, card);
        game.clearBattleLogs();

        sigil.onTurnStart(card, human, game, 0);

        assertTrue(game.getBattleLogs().isEmpty());
    }

    @Test
    public void testOnTurnStart_differentColumns_onlyCorrectSlotTransformed()
    {
        GrowthSigil sigil = new GrowthSigil();
        Animal card0 = (Animal) factory.createAnimal("louveteau");
        Animal card2 = (Animal) factory.createAnimal("louveteau");
        human.setCardAt(0, card0);
        human.setCardAt(2, card2);

        sigil.onTurnStart(card0, human, game, 0);
        sigil.onTurnStart(card0, human, game, 0);

        assertEquals("Loup", human.getCardAt(0).getName());
        assertEquals(card2,  human.getCardAt(2));
    }
}