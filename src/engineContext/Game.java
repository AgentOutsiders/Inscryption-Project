package engineContext;

import playersContainers.BotPlayer;
import playersContainers.HumanPlayer;
import cardsHierarchy.Animal;
import cardsHierarchy.Card;
import sigils.AttackSigil;

import java.util.ArrayList;
import java.util.Random;

public class Game
{
    private int m_score;
    private CardFactory m_cardFactory;
    private BotPlayer m_botPlayer;
    private HumanPlayer m_humanPlayer;
    private ArrayList<String> m_battleLogs;

    public Game(ArrayList<String> playerDeckIds)
    {
        m_score = 0;
        m_battleLogs = new java.util.ArrayList<>();
        m_cardFactory = new CardFactory();
        m_botPlayer = new BotPlayer();
        m_humanPlayer = new HumanPlayer();

        ArrayList<cardsHierarchy.Card> initialDeck = new java.util.ArrayList<>();
        for (String id : playerDeckIds)
        {
            initialDeck.add(m_cardFactory.createAnimal(id));
        }
        m_humanPlayer.setupDeck(initialDeck);

        ArrayList<cardsHierarchy.Card> botDeck = new java.util.ArrayList<>();
        String[] botChoices = {"loup", "grizzly", "hermine", "corbeau", "coyote", "moineau"};
        Random rand = new java.util.Random();
        for (int i = 0; i < 15; i++)
        {
            botDeck.add(m_cardFactory.createAnimal(botChoices[rand.nextInt(botChoices.length)]));
        }
        m_botPlayer.setupDeck(botDeck);

        for(int i = 0; i < 4; i++)
        {
            m_humanPlayer.drawCardFromStack();
        }

        placeRandomObstacles();
    }

    public boolean playMatch()
    {
        while (!checkVictory())
        {
            playRound();
        }
        return m_score >= 5;
    }

    public void playRound()
    {
        // 1. Phase du joueur humain
        resolvePlayerAttacks();

        // 2. Phase du Bot
        m_botPlayer.playTurn();
        resolveBotAttacks();
    }

    public HumanPlayer getHumanPlayer()
    {
        return m_humanPlayer;
    }

    public BotPlayer getBotPlayer()
    {
        return m_botPlayer;
    }

    private void resolvePlayerAttacks()
    {
        for (int col = 0; col < 4; col++) {
            Card attacker = m_humanPlayer.getCardAt(col);
            if (attacker instanceof Animal)
            {
                executePlayerAttack((Animal) attacker, col);
            }
        }
    }

    private void executePlayerAttack(Animal attacker, int col)
    {
        AttackContext context = attacker.triggerAttack();
        context.setTargetColumn(col);

        for (AttackSigil sigil : attacker.getAttackSigils())
        {
            sigil.modifyAttack(context);
        }

        Card defender = m_botPlayer.getCardAt(context.getTargetColumn());

        if (defender != null)
        {
            for (sigils.DefenseSigil sigil : defender.getDefenseSigils())
            {
                sigil.modifyEnemyAttack(context);
            }
        }

        if (context.getIgnoreCards() || defender == null)
        {
            m_score += context.getDamage();
            m_battleLogs.add(" -> Votre " + attacker.getName() + " attaque directement et inflige " + context.getDamage() + " points au score !");
        }
        else
        {
            defender.takeDamage(context.getDamage());

            if (context.getDamage() > 0)
            {
                for (sigils.DamageDealtSigil sigil : attacker.getDamageDealtSigils())
                {
                    sigil.onDamageDealt(defender);
                }
            }

            m_battleLogs.add(" -> Votre " + attacker.getName() + " attaque " + defender.getName() + " et lui inflige " + context.getDamage() + " dégâts.");

            if (defender.isDead())
            {
                m_battleLogs.add("    [!] Le " + defender.getName() + " adverse est mort !");
                m_botPlayer.removeCardAt(context.getTargetColumn());
                m_humanPlayer.addBones(1);
            }
        }
    }

    private void resolveBotAttacks() {
        for (int col = 0; col < 4; col++)
        {
            Card attacker = m_botPlayer.getCardAt(col);
            if (attacker instanceof Animal)
            {
                executeBotAttack((Animal) attacker, col);
            }
        }
    }

    private void executeBotAttack(Animal attacker, int col)
    {
        AttackContext context = attacker.triggerAttack();
        context.setTargetColumn(col);

        for (AttackSigil sigil : attacker.getAttackSigils()) {
            sigil.modifyAttack(context);
        }

        Card defender = m_botPlayer.getCardAt(context.getTargetColumn());
        if (defender != null)
        {
            for (sigils.DefenseSigil sigil : defender.getDefenseSigils())
            {
                sigil.modifyEnemyAttack(context);
            }
        }

        if (context.getIgnoreCards() || defender == null)
        {
            m_score -= context.getDamage();
            m_battleLogs.add(" -> Son " + attacker.getName() + " attaque directement et inflige " + context.getDamage() + " points au score !");
        } else
        {
            defender.takeDamage(context.getDamage());
            m_battleLogs.add(" -> Son " + attacker.getName() + " attaque " + defender.getName() + " et lui inflige " + context.getDamage() + " dégâts.");
            if (defender.isDead())
            {
                m_battleLogs.add("    [!] Votre " + defender.getName() + " est mort !");
                m_humanPlayer.removeCardAt(context.getTargetColumn());
            }
        }
    }

    private void placeRandomObstacles()
    {
        java.util.Random rand = new java.util.Random();

        int numObstacles = rand.nextInt(2) + 1;

        for (int i = 0; i < numObstacles; i++)
        {
            String type = rand.nextBoolean() ? "rocher" : "sapin";
            cardsHierarchy.Card obstacle = m_cardFactory.createObstacle(type);

            // Choix du côté du plateau
            playersContainers.Player target = rand.nextBoolean() ? m_botPlayer : m_humanPlayer;

            // Choix de la colonne
            int col = rand.nextInt(4);

            if (target.getCardAt(col) == null)
            {
                target.setCardAt(col, obstacle);
            }
        }
    }

    public boolean checkVictory()
    {
        return Math.abs(m_score) >= 5;
    }

    public int getScore()
    {
        return m_score;
    }

    public java.util.ArrayList<String> getBattleLogs()
    {
        return m_battleLogs;
    }

    public void clearBattleLogs()
    {
        m_battleLogs.clear();
    }
}