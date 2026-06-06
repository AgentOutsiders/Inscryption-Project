import engineContext.Game;
import view.GameView;
import engineContext.CardFactory;
import cardsHierarchy.Animal;
import java.util.ArrayList;

public class Main
{
    public static void main(String[] args)
    {
        GameView view = new GameView();
        CardFactory factory = new CardFactory();

        ArrayList<Animal> playerDeck = new ArrayList<>();
        for(int i = 0; i < 10; i++) playerDeck.add(factory.createAnimal("ecureuil"));
        playerDeck.add(factory.createAnimal("loup"));
        playerDeck.add(factory.createAnimal("loup"));
        playerDeck.add(factory.createAnimal("hermine"));
        playerDeck.add(factory.createAnimal("coyote"));
        playerDeck.add(factory.createAnimal("grizzly"));

        System.out.println("================================================");
        System.out.println("Bienvenue dans la cabane...");
        System.out.println("Survivez à 3 matchs et gardez votre âme.");

        for(int match = 1; match <= 3; match++)
        {
            System.out.println("\n================================================");
            System.out.println("          DÉBUT DU MATCH " + match + " / 3");
            System.out.println("================================================");

            Game game = new Game(playerDeck);
            boolean won = view.start(game);

            if (!won)
            {
                System.out.println("\nCampagne terminée. L'adversaire a éteint votre bougie.");
                return;
            }

            if (match < 3)
            {
                view.visitSacrificeStone(playerDeck);
            }

            if (match == 2)
            {
                String newCardId = view.draftNewCard();
                playerDeck.add(factory.createAnimal(newCardId));
                System.out.println(" -> " + newCardId + " ajouté à votre deck !");
            }
        }

        System.out.println("\n================================================");
        System.out.println(" FÉLICITATIONS ! Vous avez remporté les 3 matchs !");
        System.out.println("================================================");
    }
}