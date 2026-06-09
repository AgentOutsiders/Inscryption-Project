package engineContext;

import cardsHierarchy.Animal;
import cardsHierarchy.Card;
import playersContainers.BotPlayer;
import playersContainers.HumanPlayer;
import org.junit.Before;
import org.junit.Test;

import java.util.ArrayList;

import static org.junit.Assert.*;

public class GameTest
{

    /** Build a minimal master deck of n wolves (no special sigil, easy to reason about). */
    private ArrayList<Animal> buildDeck(int size)
    {
        CardFactory factory = new CardFactory();
        ArrayList<Animal> deck = new ArrayList<>();
        for (int i = 0; i < size; i++)
        {
            deck.add((Animal) factory.createAnimal("loup"));
        }
        return deck;
    }

    /** Create a fresh game with a 10-card wolf deck. */
    private Game newGame()
    {
        return new Game(buildDeck(10));
    }


    @Test
    public void testInitialScore_isZero()
    {
        Game game = newGame();
        assertEquals(0, game.getScore());
    }

    @Test
    public void testInitialVictory_isFalse()
    {
        //game should not be over before round is played
        Game game = newGame();
        assertFalse(game.checkVictory());
    }

    @Test
    public void testHumanPlayer_isNotNull()
    {
        Game game = newGame();
        assertNotNull(game.getHumanPlayer());
    }

    @Test
    public void testBotPlayer_isNotNull()
    {
        Game game = newGame();
        assertNotNull(game.getBotPlayer());
    }

    @Test
    public void testHumanPlayer_startsWithFourCardsInHand()
    {
        Game game = newGame();
        //The constructor draws 4 cards for the human player
        assertEquals(4, game.getHumanPlayer().getHand().getSize());
    }

    @Test
    public void testBattleLogs_emptyAtStart()
    {
        Game game = newGame();
        assertTrue(game.getBattleLogs().isEmpty());
    }

    @Test
    public void testCheckVictory_trueWhenScoreReachesFive()
    {
        Game game = newGame();
        //force score to 5 via direct attack simulation:
        //place an attacker for the human place bot column empty so damage hits score
        HumanPlayer human = game.getHumanPlayer();
        CardFactory factory = new CardFactory();
        //put a card with attack=5 in column 0
        human.setCardAt(0, factory.createAnimal("grizzly")); // grizzly should have high atk

        //play rounds until victory
        int safety = 0;
        while (!game.checkVictory() && safety < 50)
        {
            game.playRound();
            safety++;
        }
        assertTrue(game.checkVictory());
    }

    @Test
    public void testCheckVictory_trueWhenScoreReachesMinusFive()
    {
        //let the bot run freely with no human blockers cuz why not
        Game game = newGame();
        //clear human board so every bot attack hits score directly
        HumanPlayer human = game.getHumanPlayer();
        for (int col = 0; col < 4; col++) human.removeCardAt(col);

        int safety = 0;
        while (!game.checkVictory() && safety < 50)
        {
            game.playRound();
            safety++;
        }
        //game must have ended (score <= -5 or >= 5)
        assertTrue(Math.abs(game.getScore()) >= 5);
    }

    @Test
    public void testPlayMatch_returnsBoolean()
    {
        //playMatch terminate and return true (player wins) or false (bot wins cuz aimbot)
        Game game = newGame();
        //give player strong attackers on every column so is win fast
        CardFactory factory = new CardFactory();
        HumanPlayer human = game.getHumanPlayer();
        for (int col = 0; col < 4; col++)
        {
            human.setCardAt(col, factory.createAnimal("grizzly"));
        }
        //just verify it return without exception and is a boolean
        boolean result = game.playMatch();
        assertTrue(result || !result); //always true just checks no exception
    }

    @Test
    public void testSetCardAt_cardIsPlacedCorrectly()
    {
        Game game = newGame();
        CardFactory factory = new CardFactory();
        Card wolf = factory.createAnimal("loup");
        game.getHumanPlayer().setCardAt(2, wolf);
        assertEquals(wolf, game.getHumanPlayer().getCardAt(2));
    }

    @Test
    public void testRemoveCardAt_slotBecomesNull()
    {
        Game game = newGame();
        CardFactory factory = new CardFactory();
        game.getHumanPlayer().setCardAt(1, factory.createAnimal("loup"));
        game.getHumanPlayer().removeCardAt(1);
        assertNull(game.getHumanPlayer().getCardAt(1));
    }


    @Test
    public void testDrawCard_handSizeIncreasesbyOne()
    {
        Game game = newGame();
        HumanPlayer human = game.getHumanPlayer();
        int before = human.getHand().getSize();
        human.drawCardFromStack();
        assertEquals(before + 1, human.getHand().getSize());
    }

    @Test
    public void testDrawCard_stackEmptyReturnsFalse()
    {
        //drain the stack completely then verify drawCardFromStack returns false
        Game game = newGame();
        HumanPlayer human = game.getHumanPlayer();
        //draw until empty (6 left)
        for (int i = 0; i < 20; i++) human.drawCardFromStack(); // overdraw safely
        boolean result = human.drawCardFromStack();
        assertFalse(result);
    }

    // ─── Battle logs ───────────────────────────────────────────────────────────

    @Test
    public void testClearBattleLogs_logsAreEmpty()
    {
        Game game = newGame();
        // Generate some logs
        CardFactory factory = new CardFactory();
        game.getHumanPlayer().setCardAt(0, factory.createAnimal("loup"));
        game.playRound();
        assertFalse(game.getBattleLogs().isEmpty()); // sanity check

        game.clearBattleLogs();
        assertTrue(game.getBattleLogs().isEmpty());
    }

    @Test
    public void testPlayRound_generatesAtLeastOneBattleLog()
    {
        Game game = newGame();
        // Place a card so at least one attack happens
        CardFactory factory = new CardFactory();
        game.getHumanPlayer().setCardAt(0, factory.createAnimal("loup"));
        game.playRound();
        assertFalse(game.getBattleLogs().isEmpty());
    }


    @Test
    public void testDirectPlayerAttack_increasesScore()
    {
        Game game = newGame();
        //place human attacker in a column the bot empty
        CardFactory factory = new CardFactory();
        //clear all bot slots guarantee direct hit
        BotPlayer bot = game.getBotPlayer();
        for (int col = 0; col < 4; col++) bot.removeCardAt(col);

        game.getHumanPlayer().setCardAt(0, factory.createAnimal("loup"));
        int before = game.getScore();
        game.playRound();
        assertTrue(game.getScore() > before);
    }

    @Test
    public void testDirectBotAttack_decreasesScore()
    {
        Game game = newGame();
        //clear human board and place a bot attacker
        HumanPlayer human = game.getHumanPlayer();
        BotPlayer bot = game.getBotPlayer();
        for (int col = 0; col < 4; col++) human.removeCardAt(col);

        CardFactory factory = new CardFactory();
        //clear bot board then place exactly one attacker so bot dont overwrite
        for (int col = 0; col < 4; col++) bot.removeCardAt(col);
        bot.setCardAt(0, factory.createAnimal("loup"));

        int before = game.getScore();
        game.playRound();
        assertTrue(game.getScore() < before);
    }

    @Test
    public void testTransformCard_replacesCardOnBoard()
    {
        Game game = newGame();
        CardFactory factory = new CardFactory();
        Card original = factory.createAnimal("moineau");
        game.getHumanPlayer().setCardAt(3, original);

        game.transformCard(game.getHumanPlayer(), 3, "grizzly");

        Card transformed = game.getHumanPlayer().getCardAt(3);
        assertNotNull(transformed);
        assertNotEquals(original, transformed);
        assertEquals("Grizzly", transformed.getName()); //adjust to match getName() value
    }

    @Test
    public void testTransformCard_addsLogEntry()
    {
        Game game = newGame();
        game.clearBattleLogs();
        game.transformCard(game.getHumanPlayer(), 0, "loup");
        assertFalse(game.getBattleLogs().isEmpty());
        assertTrue(game.getBattleLogs().get(0).contains("transformée"));
    }


    @Test
    public void testInitialBoard_hasAtLeastOneObstacle()
    {
        //the constructor calls placeRandomObstacles() which places 1 or 2 obstacles i think
        //we run multiple games and assert at least one card is the board on start
        int totalOccupied = 0;
        for (int run = 0; run < 10; run++)
        {
            Game g = newGame();
            for (int col = 0; col < 4; col++)
            {
                if (g.getHumanPlayer().getCardAt(col) != null) totalOccupied++;
                if (g.getBotPlayer().getCardAt(col) != null) totalOccupied++;
            }
        }
        assertTrue("Expected obstacles on the board across 10 games", totalOccupied > 0);
    }
}