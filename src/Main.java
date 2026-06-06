import engineContext.Game;
import view.GameView;
import java.util.ArrayList;

public class Main
{
    public static void main(String[] args)
    {
        GameView view = new GameView();

        ArrayList<String> playerDeckIds = new ArrayList<>();
        for(int i = 0; i < 5; i++)
        {
            playerDeckIds.add("ecureuil");
            playerDeckIds.add("louveteau");
        }
        //playerDeckIds.add("grizzly");
        //playerDeckIds.add("chat");
        //playerDeckIds.add("chat");
        //playerDeckIds.add("chat");
        //playerDeckIds.add("chat");

        System.out.println("================================================");
        System.out.println("Bienvenue dans la cabane...");
        System.out.println("Survivez à 3 matchs et gardez votre âme.");

        // La boucle des 3 matchs
        for(int match = 1; match <= 3; match++)
        {
            System.out.println("\n================================================");
            System.out.println("          DÉBUT DU MATCH " + match + " / 3");
            System.out.println("================================================");

            Game game = new Game(playerDeckIds);
            boolean won = view.start(game);

            if (!won)
            {
                System.out.println("\nCampagne terminée. L'adversaire a éteint votre bougie.");
                return;
            }

            if (match == 2)
            {
                String newCard = view.draftNewCard();
                playerDeckIds.add(newCard);
                System.out.println(" -> " + newCard + " ajouté à votre deck !");
            }
        }

        System.out.println("\n================================================");
        System.out.println(" FÉLICITATIONS ! Vous avez remporté les 3 matchs !");
        System.out.println("================================================");
    }
}