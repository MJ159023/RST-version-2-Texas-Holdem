/*
 * The "Hello Word!" program, just proves you can print to terminal.
 *
 * @author  Mr Coxall
 * @version 1.0
 * @since   2026-01-07
 */

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * This is the standard "Hello, World!" program.
 */
public final class Main {

    /**
     * Prevent instantiation.
     * Throw an exception IllegalStateException.
     * if this is ever called
     *
     * @throws IllegalStateException if this is ever called
     *
     */
    private Main() {
        throw new IllegalStateException("Cannot be instantiated");
    }

    /**
     * runs main.
     *
     * @param args
     */
    public static void main(final String[] args) {
        DeckOfCards deck = new DeckOfCards();
        List<Card> handHeld = new ArrayList<>();

        System.out.println(deck.getCard(47));
        handHeld.add(deck.getCard(47));
        System.out.println(deck.getCard(29));
        handHeld.add(deck.getCard(29));
        deck.setTable(12);
        deck.setTable(21);
        deck.setTable(40);
        deck.setTable(6);
        deck.setTable(34);
        System.out.println(deck.getTableCards());
        ExactValue value = new ExactValue(handHeld, deck.getTableCards());
        System.out.println(value.getScore());
    }
}
