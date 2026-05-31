package engineContext;

import cardsHierarchy.Animal;
import cardsHierarchy.Obstacle;
import java.util.ArrayList;

public class CardFactory
{
    public CardFactory()
    {
        // Constructeur vide pour l'instant
    }

    // Méthode temporaire sans le XML
    public Animal createAnimal(String id)
    {
        switch (id.toLowerCase())
        {
            case "loup":
                return new Animal("Loup", 2, 3, 2, 0, new ArrayList<>());

            case "ecureuil":
                return new Animal("Ecureuil", 1, 0, 0, 0, new ArrayList<>());

            case "hermine":
                return new Animal("Hermine", 3, 1, 1, 0, new ArrayList<>());

            case "grizzly":
                return new Animal("Grizzly", 6, 4, 3, 0, new ArrayList<>());

            default:
                return null;
        }
    }

    // Méthode temporaire
    public Obstacle createObstacle(String id)
    {
        switch (id.toLowerCase())
        {
            case "rocher":
                // L'ordre du constructeur : name, hp
                return new Obstacle("Rocher", 5);

            case "sapin":
                return new Obstacle("Sapin", 3);

            default:
                return null;
        }
    }
}