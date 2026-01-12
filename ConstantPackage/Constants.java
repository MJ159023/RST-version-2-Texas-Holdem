/*
 * The "Hello Word!" program, just proves you can print to terminal.
 *
 * @author  Mr Coxall
 * @version 1.0
 * @since   2026-01-10
 */


// File: constants.java
package ConstantPackage;

public class Constants {
    /**
     * ranks
     */
    public static final String[] RANK = {"A", "2", "3", "4", "5", "6", "7", "8", "9", "➉", "J", "Q", "K"};

    /**
     * suits
     */
    public static final String[] SUITS = {"♠", "♥", "♦", "♣"};

    /**
     * Holds constant for ace value.
     */
    public static final int ACE = 14;

    /**
     * Holds constant for ten value.
     */
    public static final int TEN = 10;

    /**
     * Holds constant for jack value.
     */
    public static final int JACK = 11;

    /**
     * Holds constant for queen value.
     */
    public static final int QUEEN = 12;

    /**
     * Holds constant for king value.
     */
    public static final int KING = 13;

    /**
     * Constant for 6 card full hand.
     */
    public static final int SIX_CARD_FULL_HAND = 6;

    /**
     * Creates a constant for pair score.
     */
    public static final int PAIR_SCORE = 15;

    /**
     * Creates a constant for two pair score.
     */
    public static final int TWO_PAIR_SCORE = 190;

    /**
     * Creates a constant for three of a kind score.
     */
    public static final int THREE_OF_A_KIND = 260;

    /**
     * Creates a constant for straight score.
     */
    public static final int STRAIGHT_SCORE = 380;

    /**
     * Creates a constant for low straight score.
     */
    public static final int LOW_STRAIGHT_SCORE = 385;

    /**
     * Creates a constant for flush score.
     */
    public static final int FLUSH_SCORE = 440;

    /**
     * Creates a constant for full house score.
     */
    public static final int FULL_HOUSE_SCORE = 470;

    /**
     * Creates a constant for four of a kind score.
     */
    public static final int FOUR_OF_A_KIND_SCORE = 610;

    /**
     * Creates a constant for straight flush score.
     */
    public static final int STRAIGHT_FLUSH_SCORE = 840;

    /**
     * Creates a constant for round stages.
     */
    public static final ArrayList<Integer> ROUND_STAGES = {0, 1, 2, 3, 4};

    /**
     * Player one name.
     */
    public static final String PLAYER_ONE = "You";

    /**
     * Player two name.
     */
    public static final String PLAYER_TWO = "Player two";

    /**
     * Player three name.
     */
    public static final String PLAYER_THREE = "Player three";

    /**
     * Player four name.
     */
    public static final String PLAYER_FOUR = "Player four";
}
