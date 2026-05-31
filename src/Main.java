import engineContext.Game;
import view.GameView;

public class Main
{
    public static void main(String[] args)
    {
        Game game = new Game();

        GameView view = new GameView();

        view.start(game);
    }
}