/**
 * Board simulaite plate of 4x2 spot
 *
 * Structur
 *   row 0 (BOT_ROW) :bot card
 *   row 1 (PLAYER_ROW) :humain card
 *   4 colon to 0 at 3
 *
 *   [ bot    ]  | col0 | col1 | col2 | col3 |
 *   [ man ]  | col0 | col1 | col2 | col3 |
 */
public class Board
{
    //dhsdzaudhaziudghzaygdyuagdzyazgdyqshdgysqgdyuazgdyazgdzaygdqsy
    //constant this that not change
    //dgzyadguadgzyazgdyazdgdqsdguagdzyuagdyuagzdufztydfyatzfdyatzfd


    //num of row
    public static final int ROWS    = 2;

    //num of colums
    public static final int COLUMNS = 4;

    //-------------------------------------------------------------
    //attribute
    //-------------------------------------------------------------

    private final Card[][] m_slots;
    //if m_slots[row][col] -> null the case is void

    //_____________________________________________________________
    //contructor
    //-------------------------------------------------------------

    public Board()
    {
        m_slots = new Card[ROWS][COLUMNS];//for the french pepol rows = ligne and columns = colone
    }

    //-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_
    //publique thing
    //-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_


    /**
    *  that place the card in the board or plate or in the table
    *
    * @param card -> this is the card that you whant to place
    * @param row -> this is where the card is placed related to the row
    * @param col -> this is where the card is placed related to the col
    */
    public void placeCard(Card card, int row, int col)
    {
        checkBounds(row, col);
        if (m_slots[row][col] != null)
        {
            //illegal cuz this is ilegal in the "Le délit universel de la pause déjeuner selon l'article R4228-19"
            throw new IllegalArgumentException("Case [" + row + "][" + col + "] is alredy occupied : "+ m_slots[row][col].getName()
        }
        m_slots[row][col] = card;//this is the ting that place the card


        /**
        * remove the card that you say
        * if unfortunately there is nothing we can do, so is to nothing there is nothing
        *
        * @param row  (0 = bot, 1 = man)
        * @param col  (0 à 3)
        * @throws IllegalArgumentException use it if there is nothing we can do
        */
        public void removeCard(int row, int col)
        {
            checkBounds(row, col);
            m_slots[row][col] = null;
        }


        /**
        * Returns the card to the given position, or null if the space is empty. //hard carry by google trad
        *
        * @param row  (0 = bot, 1 = men)
        * @param col  (0 à 3)
        * @return return the card or retunr null
        * @throws IllegalArgumentException use it if there is nothing we can do
        */
        public Card getCardAt(int row, int col)
        {
        checkBounds(row, col);
        return m_slots[row][col];
        }
        /**
         * this thing say if the place is empty or no
         *
         * @param row  for row
         * @param col  fo colomn
         * @return say true if there is nothing whe can do (if is empty)
         */
        public boolean isEmpty(int row, int col)
        {
            checkBounds(row, col);
            return m_slots[row][col] == null;
        }
        /**
         * Count the number of free places in a row
         * you can use it if you want to know the posibility and having right of placing a card
         *
         * @param row  for the row to verifie
         * @return return the number of line available
         */
        public int countFreeSlots(int row)
        {
            int count = 0;
            for (int col = 0; col < COLUMNS; col+1)
            {
                if (m_slots[row][col] == null)
                {
                    count = count + 1;
                }
            }
            return count;
        }

        ////////////////////////////////////////////////////////////////////
        //privating thing
        ///////////////////////////////////////////////////////////////////

        /**
         * verifie is the coordinate row and col existe in the bord
         *
         * @throws IllegalArgumentException say this if the coordinate is in bad place
         */



        private void checkBounds(int row, int col)
        {
            if (row < 0 || row >= ROWS || col < 0 || col >= COLUMNS)
            {
                throw new IllegalArgumentException("Place invalide : [" + row + "][" + col + "]. "+ "Attended : row 0-" + (ROWS - 1) + ", col 0-" + (COLUMNS - 1));
            }
        }
    }
}

