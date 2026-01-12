/*
 * The "Hello Word!" program, just proves you can print to terminal.
 *
 * @author  Mr Coxall
 * @version 1.0
 * @since   2026-01-09
 */

import ConstantPackage.Constants;

public class Card {
    /**
     * holds rank of card.
     */
    private String rank;

    /**
     * holds suit of card.
     */
    private String suit;

    /**
     * creates card by setting suit and rank.
     *
     * @param setRank
     * @param setSuit
     */
    public Card(final String setRank, final String setSuit) {
        this.rank = setRank;
        this.suit = setSuit;
    }

    /**
     * gets rank.
     *
     * @return rank
     */
    public int getRank() {
        switch (this.rank) {
            case "A":
                return Constants.ACE;
            case "➉":
                return Constants.TEN;
            case "J":
                return Constants.JACK;
            case "Q":
                return Constants.QUEEN;
            case "K":
                return Constants.KING;
            default:
                return Integer.parseInt(this.rank);
        }
    }

    /**
     * gets suit.
     *
     * @return suit
     */
    public String getSuit() {
        return this.suit;
    }

    /**
     * string format for when obkject is being printed.
     */
    @Override
    public String toString() {
        return String.format("\n"
                           + "┌───────┐\n"
                           + "│%s      │\n"
                           + "│   %s   │\n"
                           + "│      %s│\n"
                           + "└───────┘\n", this.rank, this.suit, this.rank);
    }

}
