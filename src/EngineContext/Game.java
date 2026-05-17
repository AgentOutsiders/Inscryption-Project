package EngineContext;

/**
 * Game — Class
 *
 * Responsabilités :
 *  - supervise the game
 *  - maintine the score
 *  - make victori
 *
 * Dependante
 *  - Board
 *  - HumanPlayer
 *  - BotPlayer
 *  - Animal
 *  - AttackContext
 *  - AttackSigil
 */
public class Game
{
    // constant

    private static final int VICTORY_THRESHOLD = 5;//number of point betwen bot and player to win

    public static final int BOT_ROW   = 0; // index for bot

    public static final int PLAYER_ROW = 1; //index for player

    public static final int COLUMNS = 4;// num cart in bord

    //attribute

    /**
     *
     * > 0 : player winning  |  < 0 : bot wining   |  0 : no winner is win win
     */
    private int m_score;

    private final Board       m_board;//fina cest comme dans CZN
    private final HumanPlayer m_humanPlayer;
    private final BotPlayer   m_botPlayer;

    //constructor

    /**
     * in new parti :
     *  - score 0
     *  - bord null
     *  - create like a god the humanity (player) and object (bot)
     */
    public Game()
    {
        m_score       = 0;
        m_board       = new Board();
        m_humanPlayer = new HumanPlayer();
        m_botPlayer   = new BotPlayer();
    }

    // a lap

    /**
     * whene lap played
     *  enf of player action
     *  "calculation" player action
     *  start of bot action
     *  calculating bot action
     */
    public void playRound()
    {
        //player lap
        m_humanPlayer.playTurn(m_board);
        resolveAttacks(PLAYER_ROW, BOT_ROW, true);

        // player lap
        m_botPlayer.playTurn(m_board);
        resolveAttacks(BOT_ROW, PLAYER_ROW, false);
    }//bruh lap c'est different de trun 0/20 en englai

    //calculating action

    /**
     * Calculating every attack of cart
     *
     * Principe pour chaque colonne :
     *  AttackContext chose dmg and target
     *  AttackSigil modifie le type of attack
     *  if ignoreCards or no cart in front direct dmg on score the bot hp
     *  or the bot cart take the dmg
     * @ param is for parameter
     * @param attackerRow  the cart that attak
     * @param defenderRow  for the cart that take dmg
     * @param benefitsPlayer  true for true dmg or false for false
     */
    private void resolveAttacks(int attackerRow, int defenderRow, boolean benefitsPlayer)
    {
        System.out.println("\n--- Révolution des attak (ligne " + attackerRow + ") ---");

        for (int col = 0; col < COLUMNS; col++) {
            Card attackerCard = m_board.getCardAt(attackerRow, col);

            // verification of the cart
            if (!(attackerCard instanceof Animal)) continue;

            Animal attacker = (Animal) attackerCard;

            // create the attak
            AttackContext context = new AttackContext(attacker.getAd(), col);

            // add the sigl like fly
            for (AttackSigil sigil : attacker.getAttackSigils()) {
                sigil.modifyAttack(context);
            }

            // take the defender cart can be null if no cart in front
            Card defender = m_board.getCardAt(defenderRow, context.getTargetColumn());

            if (context.getIgnoreCards() || defender == null) {
                // dmg dirrect to the score
                applyDirectDamage(context.getDamage(), benefitsPlayer);
                System.out.println("  Colonne " + col + " : " + attacker.getName()
                        + " inflige " + context.getDamage() + " dégât(s) direct(s) au score.");
            } else {
                // dmg to the advesary cart
                defender.takeDamage(context.getDamage());
                System.out.println("  Colonne " + col + " : " + attacker.getName()
                        + " inflige " + context.getDamage() + " dégât(s) à "
                        + defender.getName() + " (PV restants : " + defender.getHp() + ").");

                // if cart die take out the died
                if (defender.isDead()) {
                    System.out.println("  → " + defender.getName() + " est éliminé(e) !");
                    handleCardDeath(defender, defenderRow, context.getTargetColumn(), benefitsPlayer);
                }
            }
        }

        System.out.println("  Score actuel : " + formatScore());
    }

    //when a cart die

    /**
     * if cart die this part handle the job
     *  erase the cart
     *  add bone to the player
     *    bot player handle bone hime self
     *
     * @param dead           the death cart
     * @param row            the line
     * @param col            the colown
     * @param benefitsPlayer true if the bot attak
     */
    private void handleCardDeath(Card dead, int row, int col, boolean benefitsPlayer)
    {
        m_board.removeCard(row, col);

        // if cart die the player won a bone
        if (row == PLAYER_ROW && dead instanceof Animal) {
            m_humanPlayer.addBones(1);
        }
        // maybe m_botPlayer.addBones(1)
    }

    // Score

    /**
     * meke dmg direct to the scor
     *
     * @param damage          num dmg
     * @param benefitsPlayer  true player make dmg
     *                        false bot make dmg like lower the scor
     */
    private void applyDirectDamage(int damage, boolean benefitsPlayer) {
        if (benefitsPlayer) {
            m_score += damage;
        } else {
            m_score -= damage;
        }
    }

    /**
     * verifie if game end
     *
     * @return true if 5 point dif
     */
    public boolean checkVictory() {
        return Math.abs(m_score) >= VICTORY_THRESHOLD;
    }

    /**
     * @return true if player win
     *         work for checkVictory() == true.
     */
    public boolean isPlayerWinning() {
        return m_score >= VICTORY_THRESHOLD;
    }

    //utulitarie

    // log for gameplay
    private String formatScore() {
        if (m_score == 0)        return "0 (égalité)";
        if (m_score > 0)         return "+" + m_score + " (avantage joueur)";
        return m_score + " (avantage bot)";
    }

    // thing for the test cuz this hard carry
    public int   getScore()       { return m_score; }
    public Board getBoard()       { return m_board; }
}
