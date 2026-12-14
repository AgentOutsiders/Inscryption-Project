package cardsHierarchy;

//obstacle card, its a card but it dont do much lol
public class Obstacle extends Card
{
    //normal constructer, just give name and hp to card parent
    public Obstacle(String name, int hp)
    {
        super(name, hp);
    }

    //copy constructer, take a other obstacle and copie the name and hp
    public Obstacle(Obstacle other)
    {
        super(other.getName(), other.getHp());
    }
}