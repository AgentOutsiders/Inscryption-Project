package cardsHierarchy;

public class Obstacle extends Card {

    public Obstacle(String name, int hp)
    {
        super(name, hp);
    }

    public Obstacle(Obstacle other)
    {
        super(other.getName(), other.getHp());
    }
}
