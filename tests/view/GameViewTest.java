package view;

import cardsHierarchy.Animal;
import engineContext.CardFactory;
import engineContext.Game;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;
import java.util.ArrayList;

import static org.junit.Assert.*;

public class GameViewTest
{
    private final InputStream  originalIn  = System.in;
    private final PrintStream  originalOut = System.out;

    private ByteArrayOutputStream capturedOut;


    /** Redirige System.out vers un buffer lisible dans les assertions. */
    @Before
    public void captureOutput()
    {
        capturedOut = new ByteArrayOutputStream();
        System.setOut(new PrintStream(capturedOut));
    }

    /** Restaure System.in et System.out après chaque test. */
    @After
    public void restoreStreams()
    {
        System.setIn(originalIn);
        System.setOut(originalOut);
    }

    /** Injecte une séquence de lignes comme entrée clavier simulée. */
    private GameView viewWith(String... lines)
    {
        String input = String.join("\n", lines) + "\n";
        System.setIn(new ByteArrayInputStream(input.getBytes()));
        return new GameView();
    }

    /** Construit un deck de n loups. */
    private ArrayList<Animal> buildDeck(int n)
    {
        CardFactory factory = new CardFactory();
        ArrayList<Animal> deck = new ArrayList<>();
        for (int i = 0; i < n; i++)
            deck.add((Animal) factory.createAnimal("loup"));
        return deck;
    }

    /** Crée une partie fraîche avec un deck de loups. */
    private Game newGame()
    {
        return new Game(buildDeck(10));
    }


    @Test
    public void testDraftNewCard_choice1_returnsNonNullString()
    {
        GameView view = viewWith("1");
        String chosen = view.draftNewCard();
        assertNotNull(chosen);
        assertFalse(chosen.isEmpty());
    }

    @Test
    public void testDraftNewCard_choice2_returnsNonNullString()
    {
        GameView view = viewWith("2");
        String chosen = view.draftNewCard();
        assertNotNull(chosen);
        assertFalse(chosen.isEmpty());
    }

    @Test
    public void testDraftNewCard_invalidThenValid_eventuallyReturns()
    {
        //"x" is invalid, then "1" valid
        GameView view = viewWith("x", "1");
        String chosen = view.draftNewCard();
        assertNotNull(chosen);
    }

    @Test
    public void testDraftNewCard_twoDifferentCardsOffered()
    {
        //the view must never offer the same card twice
        //we run 20 drafts and verify each time the two options printed differ
        boolean sawDifferent = false;
        for (int run = 0; run < 20; run++)
        {
            capturedOut.reset();
            GameView view = viewWith("1");
            view.draftNewCard();
            String out = capturedOut.toString();

            //extract the two option lines ("1. xxx" and "2. yyy")
            String[] lines = out.split("\n");
            String opt1 = "", opt2 = "";
            for (String line : lines)
            {
                if (line.trim().startsWith("1. ")) opt1 = line.trim().substring(3).trim();
                if (line.trim().startsWith("2. ")) opt2 = line.trim().substring(3).trim();
            }
            if (!opt1.isEmpty() && !opt2.isEmpty() && !opt1.equals(opt2))
            {
                sawDifferent = true;
                break;
            }
        }
        assertTrue("Les deux cartes proposées au draft doivent être différentes", sawDifferent);
    }

    @Test
    public void testDraftNewCard_outputContainsRewardMessage()
    {
        GameView view = viewWith("1");
        view.draftNewCard();
        assertTrue(capturedOut.toString().contains("RÉCOMPENSE"));
    }


    @Test
    public void testVisitSacrificeStone_skipWithMinusOne_deckUnchanged()
    {
        ArrayList<Animal> deck = buildDeck(3);
        int before = deck.size();

        GameView view = viewWith("-1");
        view.visitSacrificeStone(deck);

        assertEquals(before, deck.size());
    }

    @Test
    public void testVisitSacrificeStone_validSacrifice_deckShrinksByOne()
    {
        ArrayList<Animal> deck = buildDeck(3);

        //sacrifice card 0, give sigils to card 1
        GameView view = viewWith("0", "1");
        view.visitSacrificeStone(deck);

        assertEquals(2, deck.size());
    }

    @Test
    public void testVisitSacrificeStone_invalidReceiverIndex_deckUnchanged()
    {
        ArrayList<Animal> deck = buildDeck(3);

        //sacrifice card 0, receiver = 99 (out of bounds)
        GameView view = viewWith("0", "99");
        view.visitSacrificeStone(deck);

        assertEquals(3, deck.size());
    }

    @Test
    public void testVisitSacrificeStone_sameIndexForBoth_deckUnchanged()
    {
        ArrayList<Animal> deck = buildDeck(3);

        //sacrifice and receiver are the same card — should be rejected
        GameView view = viewWith("1", "1");
        view.visitSacrificeStone(deck);

        assertEquals(3, deck.size());
    }

    @Test
    public void testVisitSacrificeStone_outputContainsRituelMessage()
    {
        ArrayList<Animal> deck = buildDeck(3);

        GameView view = viewWith("0", "1");
        view.visitSacrificeStone(deck);

        assertTrue(capturedOut.toString().contains("Rituel"));
    }

    @Test
    public void testVisitSacrificeStone_outputContainsPierreMessage()
    {
        ArrayList<Animal> deck = buildDeck(2);

        GameView view = viewWith("-1");
        view.visitSacrificeStone(deck);

        assertTrue(capturedOut.toString().contains("PIERRE"));
    }

    @Test
    public void testStart_playerWins_returnsTrue()
    {
        Game game = newGame();
        CardFactory factory = new CardFactory();

        //player place grizly to fast win
        for (int col = 0; col < 4; col++)
            game.getHumanPlayer().setCardAt(col, factory.createAnimal("grizzly"));

        //clear bot hand
        for (int col = 0; col < 4; col++)
            game.getBotPlayer().removeCardAt(col);

        //pioche untile the victori
        //try"piocher\nfin" necesarie (50 round max)
        String[] inputs = new String[100];
        for (int i = 0; i < 100; i += 2) { inputs[i] = "piocher"; inputs[i + 1] = "fin"; }
        GameView view = viewWith(inputs);

        boolean result = view.start(game);
        assertTrue(result);
    }

    @Test
    public void testStart_botWins_returnsFalse()
    {
        Game game = newGame();
        CardFactory factory = new CardFactory();

        //clear board and bot place only bear
        for (int col = 0; col < 4; col++)
        {
            game.getHumanPlayer().removeCardAt(col);
            game.getBotPlayer().removeCardAt(col);
            game.getBotPlayer().setCardAt(col, factory.createAnimal("grizzly"));
        }

        //clear humain hand and no pioche
        int safety = 0;
        while (!game.checkVictory() && safety < 50) { game.playRound(); safety++; }

        //affiche stats page
        GameView view = viewWith("piocher", "fin");
        boolean result = view.start(game);
        assertFalse(result);
    }

    @Test
    public void testStart_outputContainsPartieTerminee()
    {
        //brut force bot win
        Game game = newGame();
        CardFactory factory = new CardFactory();
        for (int col = 0; col < 4; col++)
        {
            game.getHumanPlayer().removeCardAt(col);
            game.getBotPlayer().setCardAt(col, factory.createAnimal("grizzly"));
        }
        int safety = 0;
        while (!game.checkVictory() && safety < 50) { game.playRound(); safety++; }

        GameView view = viewWith("piocher", "fin");
        view.start(game);

        assertTrue(capturedOut.toString().contains("PARTIE TERMINÉE"));
    }


    @Test
    public void testPromptPlayerAction_finWithoutDraw_showsError()
    {
        //end but no pioche
        Game game = newGame();
        CardFactory factory = new CardFactory();
        //place bear every where
        for (int col = 0; col < 4; col++)
            game.getHumanPlayer().setCardAt(col, factory.createAnimal("grizzly"));
        for (int col = 0; col < 4; col++)
            game.getBotPlayer().removeCardAt(col);

        String[] inputs = new String[102];
        inputs[0] = "fin";     // invalide, pas encore pioché
        inputs[1] = "piocher"; // maintenant on pioche
        inputs[2] = "fin";     // valide
        for (int i = 3; i < 102; i += 2) { inputs[i] = "piocher"; inputs[i + 1] = "fin"; }

        GameView view = viewWith(inputs);
        view.start(game);

        assertTrue(capturedOut.toString().contains("devez piocher"));
    }

    @Test
    public void testPromptPlayerAction_doubleDrawShowsError()
    {
        Game game = newGame();
        CardFactory factory = new CardFactory();
        for (int col = 0; col < 4; col++)
            game.getHumanPlayer().setCardAt(col, factory.createAnimal("grizzly"));
        for (int col = 0; col < 4; col++)
            game.getBotPlayer().removeCardAt(col);

        //try pioche 2 time so error pop up
        String[] inputs = new String[104];
        inputs[0] = "piocher"; // premier tirage ok
        inputs[1] = "piocher"; // deuxième tirage → erreur
        inputs[2] = "fin";
        for (int i = 3; i < 104; i += 2) { inputs[i] = "piocher"; inputs[i + 1] = "fin"; }

        GameView view = viewWith(inputs);
        view.start(game);

        assertTrue(capturedOut.toString().contains("déjà pioché"));
    }
}