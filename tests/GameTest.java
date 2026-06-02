import engineContext.Game;
import org.junit.Test;
import static org.junit.Assert.*;
import java.util.ArrayList;

public class GameTest
{
    @Test
    public void testInitialisationEtPioche()
    {
        ArrayList<String> deckDeTest = new ArrayList<>();
        deckDeTest.add("ecureuil");
        deckDeTest.add("loup");
        deckDeTest.add("hermine");
        deckDeTest.add("moineau");
        deckDeTest.add("chat");

        Game game = new Game(deckDeTest);

        assertEquals("La main devrait contenir 4 cartes au départ",
                4, game.getHumanPlayer().getHand().getSize());

        boolean aPioche = game.getHumanPlayer().drawCardFromStack();

        assertTrue("Le joueur devrait pouvoir piocher sa 5ème carte", aPioche);
        assertEquals("La main devrait maintenant contenir 5 cartes",
                5, game.getHumanPlayer().getHand().getSize());

        boolean piocheVide = game.getHumanPlayer().drawCardFromStack();
        assertFalse("Le joueur ne devrait pas pouvoir piocher dans une pioche vide", piocheVide);
    }
}