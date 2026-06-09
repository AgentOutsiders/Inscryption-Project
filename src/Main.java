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
        for(int i = 0; i < 10; i++) playerDeck.add(factory.createAnimal("ecureuil"));//spam squirrel cuz we broke
        for(int i = 0; i < 10; i++) playerDeck.add(factory.createAnimal("elan"));//spam squirrel cuz we broke
        playerDeck.add(factory.createAnimal("loup"));//big boy wolf
        playerDeck.add(factory.createAnimal("loup"));//second wolf cuz why not
        playerDeck.add(factory.createAnimal("hermine"));//small sneaky guy
        playerDeck.add(factory.createAnimal("coyote"));//mid animal
        playerDeck.add(factory.createAnimal("grizzly"));//big scary bear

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
                System.out.println("\nCampagne terminée. L'adversaire a éteint votre bougie.");//you dead bro
                return;
            }

            if (match == 2)
            {
                view.visitSacrificeStone(playerDeck);//free upgrade or death lol
            }

            if (match == 1)
            {
                String newCardId = view.draftNewCard();
                playerDeck.add(factory.createAnimal(newCardId));
                System.out.println(" -> " + newCardId + " ajouté à votre deck !");//new card go brrrr
            }
        }

        System.out.println("\n================================================");
        System.out.println(" FÉLICITATIONS ! Vous avez remporté les 3 matchs !");
        System.out.println("================================================");
        System.out.print("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣀⣀⣀⣀⣀⣀⣀⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀\n" +
                "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣠⠤⠖⠚⠉⠉⠉⠁⠀⠀⠀⠈⠉⠉⠉⠒⠲⠤⣀⡀⠀⠀⠀⠀⠀⠀⠀⠀\n" +
                "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⡤⠚⠉⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠉⠲⢄⡀⠀⠀⠀⠀⠀\n" +
                "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣠⠖⠉⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠙⢦⡀⠀⠀⠀\n" +
                "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⡴⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠙⢆⠀⠀\n" +
                "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⡞⠀⠀⠀⠀⠀⠀⣰⠖⠒⠒⠒⠒⠒⣶⠀⠀⠀⠀⠀⠀⡶⠒⠒⠒⠒⠒⠲⡆⠀⠀⠀⠀⠈⢧⠀\n" +
                "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⡸⠁⠀⠀⠀⠀⠀⠀⣿⠀⠀⠀⠀⠀⠀⣿⠀⠀⠀⠀⠀⢸⡧⠀⠀⠀⠀⠀⠀⣿⠀⠀⠀⠀⠀⠘⡇\n" +
                "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⡇⠀⠀⠀⠀⠀⠀⠀⢻⡄⠀⠀⠀⠀⠀⣿⠀⠀⠀⠀⠀⠀⣧⠀⠀⠀⠀⠀⢰⡇⠀⠀⠀⠀⠀⠀⢳\n" +
                "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⡇⠀⠀⠀⠀⠀⠀⠀⠈⢳⣄⠀⠀⢀⡼⠃⠀⠀⠀⠀⠀⠀⠙⣦⡀⠀⠀⣠⠟⠀⠀⠀⠀⠀⠀⠀⢸\n" +
                "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢧⠀⠀⠀⠀⠀⠀⠀⠀⠀⠈⠉⠋⠉⠀⠀⢀⡀  ⢀⣀⠀⠀⠉⠙⠋⠁⠀⠀⠀⠀⠀⠀⠀⢀⡇\n" +
                "⠀⢀⣀⢀⣀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠘⣆⣀⣤⢠⣤⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠓⠚⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⡼⠁\n" +
                "⢠⠸⣿⣮⡻⣿⣿⣿⣿⣿⣷⣦⣤⣀⣠⣤⣤⣴⣶⣿⣿⣿⣿⣿⣿⡿⣳⣿⡟⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⡼⠁⠀\n" +
                "⠀⠀⢿⣟⢵⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣷⢎⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⡠⠎⠀⠀⠀\n" +
                "⠀⢀⢸⣿⢇⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣧⢻⡿⠀⢦⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣀⡴⠊⠀⠀⠀⠀⠀\n" +
                "⠀⠀⠂⢻⣷⢻⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⢿⣿⣿⣿⣿⣛⣳⡿⠃⠀⣰⠃⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣀⣀⡤⠶⠊⠁⠀⠀⠀⠀⠀⠀⠀\n" +
                "⠀⠀⠀⠌⢿⡿⣿⣿⣿⡟⠁⠻⣿⣿⣿⣿⣿⣿⠇⠀⠙⢿⣿⣿⡿⠋⠀⢀⡴⠁⠀⠀⠀⠀⠀⠀⠀⢀⣀⠤⠖⠒⠒⠒⠒⠚⠉⠉⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀\n" +
                "⠀⠀⠀⠀⠁⢔⣿⣿⡟⠀⠀⠀⠻⣿⣿⣿⣿⣿⠀⠀⠀⠘⣿⢁⡀⠀⢰⣋⣀⣀⣀⣀⣀⠤⠴⠖⠊⠉⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀\n" +
                "⠀⠀⠀⠀⣱⣿⣿⣿⢱⣐⣶⣶⣾⠈⠙⠻⠿⡷⢺⣿⣶⡖⡿⣼⣳⡄⠄⠉⠉⠉⠉⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀\n" +
                "⠀⠀⠀⠸⣿⣻⣻⣿⠀⢿⣿⣿⡿⠀⠀⠀⠀⢹⣿⣿⣿⠃⣧⣾⣿⣿⣆⠠⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀\n" +
                "⠀⠀⠀⠀⠈⢻⣿⣿⡆⠀⠉⠉⠀⠀⠀⠀⠀⠀⠉⠉⠁⣰⡟⢹⣿⣿⠟⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀\n" +
                "⠀⠀⠀⠀⠀⢸⣿⣿⠻⣄⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣰⡟⠀⡼⠟⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀\n" +
                "⠀⠀⠀⠀⠀⠸⣿⣿⠀⡠⢿⡁⠂⠀⠠⠄⠀⠀⠊⡿⠗⠇⠠⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀\n" +
                "⠀⠀⠀⢀⡄⠀⠹⣯⠀⢷⠐⣿⣷⠆⠈⠘⢦⣾⣨⠁⠀⣀⠂⠈⠀⡠⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀\n" +
                "⠀⠀⠀⢚⠀⠀⠀⠈⠀⠀⣷⣿⡏⠀⠀⠀⠀⣿⣿⣄⠀⠀⠀⢀⡌⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀\n" +
                "⠀⠀⠀⠈⢣⡀⠀⠀⢀⣼⣿⣿⣿⣷⣶⣾⣿⣿⣿⣿⣦⣀⣠⠎⠁⠐⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀\n" +
                "⠀⠀⠀⠀⠀⠉⢦⣴⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⢦⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀\n" +
                "⠀⠀⠀⠀⠀⠀⠀⢿⣼⣝⣿⠿⣿⣿⣿⣿⣿⡿⠿⣿⣯⠝⠃⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀\n" +
                "⠀⠀⠀⠀⠀⠀⠂⠀⠐⠩⠉⠛⠶⠿⣷⣶⠿⠛⢏⡅⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀\n" +
                "⠀⠀⠀⠀⠀⠀⠀⣼⣶⣾⣶⣄⠐⠠⠀⠀⠀⠐⢂⣴⣶⣿⣷⡄⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀\n" +
                "⠀⠀⠀⠀⠀⠀⠀⣿⣿⣿⣿⠇⠀⠀⠀⠀⠀⠀⠈⢿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀\n" +
                "⠀⠀⠀⠀⠀⠀⠀⠈⠙⠛⠉⠀⠀⠀⠀⠀⠀⠀⠀⠀⠉⠉⠉⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
    }
}