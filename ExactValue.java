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
import java.util.Map;
import java.util.HashMap;
import java.util.Collections;
import java.util.Comparator;
import ConstantPackage.Constants;

public class ExactValue {
    /**
     * Holds score.
     */
    private ArrayList<Integer> score = new ArrayList<>();

    /**
     * Determines exact value of hand.
     *
     * @param setCardsHeld
     * @param setTableCards
     */
    public ExactValue(final List<Card> setCardsHeld,
        final List<Card> setTableCards) {
        boolean pair = true;
        boolean twoPair = true;
        int twoPairCounter = 0;
        boolean threeOfAKind = true;
        boolean straight = false;
        boolean setStriaght = true;
        int straightCounter = 0;
        boolean flush = false;
        boolean setFlush = true;
        boolean fullHouse = true;
        boolean fourOfAkind = true;
        boolean straightFlush = true;
        int tempScore = 0;
        int cardBlockedIfSixCardHand = 0;
        int rank;
        String suit;
        List<Card> fullHand = new ArrayList<>();
        List<Card> hand = new ArrayList<>();

        // creates fullHand
        for (Card card : setCardsHeld) {
            fullHand.add(card);
        }
        for (Card card : setTableCards) {
            fullHand.add(card);
        }

        // generates all 21 hands
        // this for loop only matters if there is exactly 6 cards
        //for (int cardBlockedIfSixCardHand = 0;
            //cardBlockedIfSixCardHand < fullHand.size();
            //cardBlockedIfSixCardHand++) {
            // these loops block two cards if hand is seven cards long
            for (int cardOneBlocked = 0; cardOneBlocked < fullHand.size() - 1;
            cardOneBlocked++) {
                for (int cardTwoBlocked = cardOneBlocked + 1;
                    cardTwoBlocked < fullHand.size();
                    cardTwoBlocked++) {
                    for (int card = 0; card < fullHand.size();
                            card++) {
                            if ((card != cardOneBlocked && card != cardTwoBlocked)
                                || fullHand.size() < Constants.SIX_CARD_FULL_HAND
                            || (fullHand.size() == Constants.SIX_CARD_FULL_HAND
                            && card != cardBlockedIfSixCardHand)) {
                                hand.add(fullHand.get(card));
                            }
                        }

                        // sorts hand from high to low
                        hand.sort(Collections.reverseOrder(Comparator.comparing(Card -> Card.getRank())));
                    
                        // reset
                        Map<Integer, Integer> rankCounter = new HashMap<>();
                        Map<String, Integer> suitCounter = new HashMap<>();
                        twoPairCounter = 0;
                        straightCounter = 0;
                        straight = false;
                        Card highCard = hand.get(0);

                        // counts hand rank after creating hand
                        for (Card cardRank : hand) {
                            rank = cardRank.getRank();
                            rankCounter.put(rank, rankCounter.getOrDefault(rank, 0) + 1);
                        }

                        // checks for pair
                        if (rankCounter.containsValue(2)) {
                            tempScore = 0;
                            // this will be wrong if there is two pair however it value will be overwritten by two pair
                            for (int key : rankCounter.keySet()) {
                                if (rankCounter.get(key) == 2) {
                                    tempScore= tempScore + key;
                                    twoPairCounter += 1;
                                }
                            this.score.add(tempScore + Constants.PAIR_SCORE);
                            pair = false;
                            }
                        }

                        // checks for two pair
                        if (twoPairCounter == 2) {
                            this.score.add(tempScore + Constants.TWO_PAIR_SCORE);
                            twoPair = false;
                        }

                        // checks for a three of a kind
                        if (rankCounter.containsValue(3)) {
                            tempScore = 0;
                            for (int key : rankCounter.keySet()) {
                                if (rankCounter.get(key) == 3) {
                                    tempScore = tempScore + key;
                                }
                            }
                            this.score.add(tempScore + Constants.THREE_OF_A_KIND);
                            threeOfAKind = false;
                        }

                        // checks for straight
                        // checks low straight first
                        if (rankCounter.containsKey(14) && rankCounter.containsKey(2) && rankCounter.containsKey(3) && rankCounter.containsKey(4) && rankCounter.containsKey(5)) {
                            this.score.add(Constants.LOW_STRAIGHT_SCORE);
                            straight = true;
                            setStriaght = false;
                        }

                        // checks for normal striaght
                        for (int straightIndex = 0; straightIndex < hand.size() - 1; straightIndex++) {
                            Card cardRankOne = hand.get(straightIndex);
                            Card cardRankTwo = hand.get(straightIndex + 1);
                            if (cardRankOne.getRank() == (cardRankTwo.getRank() + 1)) {
                                straightCounter += 1;
                            }
                        }

                        if (straightCounter == 4) {
                            this.score.add(Constants.STRAIGHT_SCORE + highCard.getRank());
                            straight = true;
                            setStriaght = false;
                        }

                        // counts suits
                        for (Card cardSuit : hand) {
                            suit = cardSuit.getSuit();
                            suitCounter.put(suit, (suitCounter.getOrDefault(suit, 0) + 1));
                        }

                        // checks for flush
                        if (suitCounter.containsValue(5)) {
                            this.score.add(Constants.FLUSH_SCORE + highCard.getRank());
                            flush = true;
                            setFlush = false;
                        }

                        // checks for full house
                        if (rankCounter.containsValue(3) && rankCounter.containsValue(2)) {
                            this.score.add(Constants.FULL_HOUSE_SCORE + highCard.getRank());
                            fullHouse = false;
                        }

                        // checks for four a kind
                        if (rankCounter.containsValue(4)) {
                            tempScore = 0;
                            for (int key : rankCounter.keySet()) {
                                if (rankCounter.get(key) == 4) {
                                    tempScore = tempScore + key;
                                }
                            }
                            this.score.add(tempScore + Constants.FOUR_OF_A_KIND_SCORE);
                            fourOfAkind = false;
                        }

                        // checks for striaght flush
                        if (straight && flush) {
                            this.score.add(Constants.STRAIGHT_FLUSH_SCORE + highCard.getRank());
                            straightFlush = false;
                        }

                        // high card
                        if (pair && twoPair && threeOfAKind && setStriaght && setFlush && fullHouse && fourOfAkind && straightFlush) {
                            this.score.add(highCard.getRank());
                        }

                    hand.clear();
                    }
                }
        //}
        this.score.sort(Collections.reverseOrder());
    }

    /**
     * get score.
     * 
     * @return score
     */
    public int getScore() {
        return this.score.get(0);
    }
}

