/*
 * The "Hello Word!" program, just proves you can print to terminal.
 *
 * @author  Mr Coxall
 * @version 1.0
 * @since   2026-01-10
 */

// gets constant package
import java.util.ArrayList;
import java.util.List;
import java.util.Collections;

import ConstantPackage.Constants;

public class DeckOfCards {
    /**
     * creates arrayList cards.
     */
    private List<Card> cards = new ArrayList<>();

    /**
     * creates table cards arrayList.
     */
    private List<Card> tableCards = new ArrayList<>();

    /**
     * creates deck.
     */
    public DeckOfCards() {
        for (String suit : Constants.SUITS) {
            for (String rank : Constants.RANK) {
                cards.add(new Card(rank, suit));
            }
        }
    }

    /**
     * gets tableCards.
     *
     * @return tableCards
     */
    public List<Card> getTableCards() {
        return this.tableCards;
    }

    /**
     * deals to table cards.
     */
    public void dealToTableCards() {
        this.tableCards.add(cards.remove(0));
    }

    /**
     * deal card.
     *
     * @return CARD
     */
    public Card dealCard() {
        return cards.remove(0);
    }

    /**
     * shuffles deck.
     */
    public void shuffleDeck() {
        Collections.shuffle(cards);
    }

    /**
     * testing method.
     * 
     * @param card
     * @return Card
     */
    public Card getCard(final int card) {
        return cards.get(card);
    }

    /**
     * testing method.
     * 
     * @param card
     */
    public void setTable(final int card) {
        this.tableCards.add(cards.get(card));
    }
}
