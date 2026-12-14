package engineContext;

import playersContainers.BotPlayer;
import playersContainers.HumanPlayer;
import cardsHierarchy.Animal;
import cardsHierarchy.Card;
import playersContainers.Player;
import sigils.AttackSigil;
import sigils.TurnEndSigil;
import sigils.TurnStartSigil;

import java.util.ArrayList;
import java.util.Random;

//the main game class, it handle evry thing that happen in a match
public class Game
{
    //all the stuf the game need to work
    private int               m_score;
    private CardFactory       m_cardFactory;
    private BotPlayer         m_botPlayer;
    private HumanPlayer       m_humanPlayer;
    private ArrayList<String> m_battleLogs;//store all the combat mesage to show later

    //constructer, take the player deck and setup evry thing
    public Game(ArrayList<cardsHierarchy.Animal> masterDeck)
    {
        m_score      = 0;
        m_battleLogs = new java.util.ArrayList<>();
        m_cardFactory = new CardFactory();
        m_botPlayer   = new BotPlayer();
        m_humanPlayer = new HumanPlayer();

        //copie the master deck so we dont modifie the original
        ArrayList<cardsHierarchy.Card> initialDeck = new ArrayList<>();
        for (cardsHierarchy.Animal a : masterDeck)
        {
            initialDeck.add(new cardsHierarchy.Animal(a));
        }
        m_humanPlayer.setupDeck(initialDeck);

        //creat a random bot deck with 15 card from the choices
        ArrayList<Card> botDeck    = new ArrayList<>();
        String[] botChoices = {"loup", "grizzly", "hermine", "corbeau", "coyote", "moineau"};
        Random rand = new Random();
        for (int i = 0; i < 15; i++)
        {
            botDeck.add(m_cardFactory.createAnimal(botChoices[rand.nextInt(botChoices.length)]));
        }
        m_botPlayer.setupDeck(botDeck);

        //draw 4 card at start for the player
        for (int i = 0; i < 4; i++)
        {
            m_humanPlayer.drawCardFromStack();
        }

        placeRandomObstacles();//put some obstacle on the board at start
    }

    //play the full match until somone win
    public boolean playMatch()
    {
        while (!checkVictory())
        {
            playRound();
        }
        return m_score >= 5;//true = player win, false = bot win
    }

    //one round, trigger start sigil then atack then end sigil
    public void playRound()
    {
        triggerTurnStart(m_humanPlayer);
        triggerTurnStart(m_botPlayer);

        //player atack first
        resolvePlayerAttacks();

        //then bot play and atack
        m_botPlayer.playTurn();
        resolveBotAttacks();

        triggerTurnEnd(m_humanPlayer);
        triggerTurnEnd(m_botPlayer);
    }

    //return the human player, used by ui probaly
    public HumanPlayer getHumanPlayer()
    {
        return m_humanPlayer;
    }

    //return the bot player
    public BotPlayer getBotPlayer()
    {
        return m_botPlayer;
    }

    //loop all 4 colum and make player animal atack
    private void resolvePlayerAttacks()
    {
        for (int col = 0; col < 4; col++)
        {
            Card attacker = m_humanPlayer.getCardAt(col);
            if (attacker instanceof Animal)
            {
                executePlayerAttack((Animal) attacker, col);
            }
        }
    }

    //execute one player atack for one animal in one colum
    private void executePlayerAttack(Animal attacker, int col)
    {
        AttackContext context = attacker.triggerAttack();//creat the atack context
        context.setTargetColumn(col);

        //let atack sigils modifie the atack before it land
        for (AttackSigil sigil : attacker.getAttackSigils())
        {
            sigil.modifyAttack(context);
        }

        Card defender = m_botPlayer.getCardAt(context.getTargetColumn());//get who we atacking

        //let defens sigil of the defender modifie the atack
        if (defender != null)
        {
            for (sigils.DefenseSigil sigil : defender.getDefenseSigils())
            {
                sigil.modifyEnemyAttack(context);
            }
        }

        //if we ignore card or no one is there, damage go to score
        if (context.getIgnoreCards() || defender == null)
        {
            m_score += context.getDamage();
            m_battleLogs.add(" -> Votre " + attacker.getName() + " attaque directement et inflige " + context.getDamage() + " points au score !");
        }
        else
        {
            defender.takeDamage(context.getDamage());

            for (sigils.DamageTakenSigil sigil : defender.getDamageTakenSigils())
            {
                sigil.onDamageTaken(attacker);
                m_battleLogs.add("    [*] " + defender.getName() + " riposte et blesse " + attacker.getName() + " !");
            }

            //trigger damage dealed sigil if we actualy did damage
            if (context.getDamage() > 0)
            {
                for (sigils.DamageDealtSigil sigil : attacker.getDamageDealtSigils())
                {
                    sigil.onDamageDealt(defender);
                }
            }

            m_battleLogs.add(" -> Votre " + attacker.getName() + " attaque " + defender.getName() + " et lui inflige " + context.getDamage() + " dégâts.");

            //if defender ded we remove it and give bone to player :)
            if (defender.isDead())
            {
                m_battleLogs.add("    [!] Le " + defender.getName() + " adverse est mort !");
                m_botPlayer.removeCardAt(context.getTargetColumn());
                m_humanPlayer.addBones(1);//player get a bone when he kill somthing
            }
        }
    }

    //loop all 4 colum and make bot animal atack
    private void resolveBotAttacks()
    {
        for (int col = 0; col < 4; col++)
        {
            Card attacker = m_botPlayer.getCardAt(col);
            if (attacker instanceof Animal)
            {
                executeBotAttack((Animal) attacker, col);
            }
        }
    }

    //execute one bot atack, same as player but score go down insted of up
    private void executeBotAttack(Animal attacker, int col)
    {
        AttackContext context = attacker.triggerAttack();//creat the atack context
        context.setTargetColumn(col);

        //let atack sigils modifie the atack
        for (AttackSigil sigil : attacker.getAttackSigils())
        {
            sigil.modifyAttack(context);
        }

        Card defender = m_humanPlayer.getCardAt(context.getTargetColumn());//get who the bot is atacking
        if (defender != null)
        {
            for (sigils.DefenseSigil sigil : defender.getDefenseSigils())
            {
                sigil.modifyEnemyAttack(context);
            }
        }

        //if no one there or ignore card, score go down for player
        if (context.getIgnoreCards() || defender == null)
        {
            m_score -= context.getDamage();
            m_battleLogs.add(" -> Son " + attacker.getName() + " attaque directement et inflige " + context.getDamage() + " points au score !");
        }
        else
        {
            defender.takeDamage(context.getDamage());

            for (sigils.DamageTakenSigil sigil : defender.getDamageTakenSigils())
            {
                sigil.onDamageTaken(attacker);
                m_battleLogs.add("    [*] " + defender.getName() + " riposte et blesse " + attacker.getName() + " !");
            }

            m_battleLogs.add(" -> Son " + attacker.getName() + " attaque " + defender.getName() + " et lui inflige " + context.getDamage() + " dégâts.");
            if (defender.isDead())
            {
                m_battleLogs.add("    [!] Votre " + defender.getName() + " est mort !");
                m_humanPlayer.removeCardAt(context.getTargetColumn());//remove the ded card from player board
            }
        }
    }

    //place 1 or 2 random obstacle on the board at start
    private void placeRandomObstacles()
    {
        java.util.Random rand = new java.util.Random();

        int numObstacles = rand.nextInt(2) + 1;//1 or 2 obstacle, never 0

        for (int i = 0; i < numObstacles; i++)
        {
            String type = rand.nextBoolean() ? "rocher" : "sapin";//random type of obstacle
            cardsHierarchy.Card obstacle = m_cardFactory.createObstacle(type);

            //random side of the board, can go to bot or player
            playersContainers.Player target = rand.nextBoolean() ? m_botPlayer : m_humanPlayer;

            //random colum
            int col = rand.nextInt(4);

            //only place if the slot is emty, we dont overide existing card
            if (target.getCardAt(col) == null)
            {
                target.setCardAt(col, obstacle);
            }
        }
    }

    //game is over when score reach 5 or -5
    public boolean checkVictory()
    {
        return Math.abs(m_score) >= 5;
    }

    //return the current score
    public int getScore()
    {
        return m_score;
    }

    //return the battle log liste
    public java.util.ArrayList<String> getBattleLogs()
    {
        return m_battleLogs;
    }

    //clear the log, probaly use between round
    public void clearBattleLogs()
    {
        m_battleLogs.clear();
    }

    //replace a card on the board by a new one, for sigil that transform card
    public void transformCard(Player player, int col, String newCardId)
    {
        cardsHierarchy.Card newCard = m_cardFactory.createAnimal(newCardId);
        player.setCardAt(col, newCard);
        m_battleLogs.add("Une carte s'est transformée en " + newCard.getName() + " !");
    }

    //trigger all turn start sigil for every card of a player
    private void triggerTurnStart(Player player)
    {
        for (int col = 0; col < 4; col++)
        {
            Card c = player.getCardAt(col);
            if (c != null)
            {
                for (TurnStartSigil sigil : c.getTurnStartSigils())
                {
                    sigil.onTurnStart(c, player, this, col);//pass evry thing the sigil might need
                }
            }
        }
    }

    //trigger all turn end sigil for every card of a player
    private void triggerTurnEnd(Player player)
    {
        ArrayList<cardsHierarchy.Card> alreadyActivated = new ArrayList<>();

        for (int col = 0; col < 4; col++)
        {
            Card c = player.getCardAt(col);
            if (c != null && !alreadyActivated.contains(c))
            {
                alreadyActivated.add(c);

                for (TurnEndSigil sigil : c.getTurnEndSigils())
                {
                    sigil.onTurnEnd(c, player, this, col);
                }
            }
        }
    }
}