package sigils;

import cardsHierarchy.Animal;
import engineContext.CardFactory;
import engineContext.Game;
import playersContainers.HumanPlayer;
import org.junit.Before;
import org.junit.Test;

import java.util.ArrayList;

import static org.junit.Assert.*;

public class RunnerSigilTest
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
        for (int col = 0; col < 4; col++) human.removeCardAt(col);
    }

    @Test
    public void testOnTurnEnd_movesRightWhenFree()
    {
        RunnerSigil sigil = new RunnerSigil();
        Animal card = (Animal) factory.createAnimal("loup");
        human.setCardAt(1, card);

        sigil.onTurnEnd(card, human, game, 1);

        assertNull(human.getCardAt(1));
        assertEquals(card, human.getCardAt(2));
    }

    @Test
    public void testOnTurnEnd_movesLeftWhenRightBlocked()
    {
        RunnerSigil sigil = new RunnerSigil();
        Animal card    = (Animal) factory.createAnimal("loup");
        Animal blocker = (Animal) factory.createAnimal("loup");
        human.setCardAt(1, card);
        human.setCardAt(2, blocker);

        sigil.onTurnEnd(card, human, game, 1);

        assertNull(human.getCardAt(1));
        assertEquals(card, human.getCardAt(0));
    }

    @Test
    public void testOnTurnEnd_doesNotMoveWhenBothSidesBlocked()
    {
        RunnerSigil sigil = new RunnerSigil();
        Animal card  = (Animal) factory.createAnimal("loup");
        Animal left  = (Animal) factory.createAnimal("loup");
        Animal right = (Animal) factory.createAnimal("loup");
        human.setCardAt(1, card);
        human.setCardAt(0, left);
        human.setCardAt(2, right);

        sigil.onTurnEnd(card, human, game, 1);

        assertEquals(card, human.getCardAt(1));
    }

    @Test
    public void testOnTurnEnd_fromCol0_movesRight()
    {
        RunnerSigil sigil = new RunnerSigil();
        Animal card = (Animal) factory.createAnimal("loup");
        human.setCardAt(0, card);

        sigil.onTurnEnd(card, human, game, 0);

        assertNull(human.getCardAt(0));
        assertEquals(card, human.getCardAt(1));
    }

    @Test
    public void testOnTurnEnd_fromCol3_rightUnavailable_movesLeft()
    {
        RunnerSigil sigil = new RunnerSigil();
        Animal card = (Animal) factory.createAnimal("loup");
        human.setCardAt(3, card);

        sigil.onTurnEnd(card, human, game, 3);

        assertNull(human.getCardAt(3));
        assertEquals(card, human.getCardAt(2));
    }

    @Test
    public void testOnTurnEnd_moveRight_addsLogEntry()
    {
        RunnerSigil sigil = new RunnerSigil();
        Animal card = (Animal) factory.createAnimal("loup");
        human.setCardAt(0, card);
        game.clearBattleLogs();

        sigil.onTurnEnd(card, human, game, 0);

        assertFalse(game.getBattleLogs().isEmpty());
        assertTrue(game.getBattleLogs().get(0).contains("droite"));
    }

    @Test
    public void testOnTurnEnd_moveLeft_addsLogEntry()
    {
        RunnerSigil sigil = new RunnerSigil();
        Animal card    = (Animal) factory.createAnimal("loup");
        Animal blocker = (Animal) factory.createAnimal("loup");
        human.setCardAt(1, card);
        human.setCardAt(2, blocker);
        game.clearBattleLogs();

        sigil.onTurnEnd(card, human, game, 1);

        assertFalse(game.getBattleLogs().isEmpty());
        assertTrue(game.getBattleLogs().get(0).contains("gauche"));
    }

    @Test
    public void testOnTurnEnd_noMove_noLogAdded()
    {
        RunnerSigil sigil = new RunnerSigil();
        Animal card  = (Animal) factory.createAnimal("loup");
        Animal left  = (Animal) factory.createAnimal("loup");
        Animal right = (Animal) factory.createAnimal("loup");
        human.setCardAt(1, card);
        human.setCardAt(0, left);
        human.setCardAt(2, right);
        game.clearBattleLogs();

        sigil.onTurnEnd(card, human, game, 1);

        assertTrue(game.getBattleLogs().isEmpty());
    }
}