/*
 * This program runs aceydu game
 *
 * @author  Michael Bruneau
 * @version 1.0
 * @since   2025-10-24
 */

// setup
import java.util.Scanner;
import java.util.Random;


/**
 * This is the game Aceydu program.
 */
public final class Aceydu {

    /**
     * Standard set of numbers in a deck.
     */
    private static final int[] CARD_VALUES = {
            1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13};

    /**
     * Standard set of names of card values.
     */
    private static final String[] CARD_NAMES = {"ace", "2", "3", "4", "5",
            "6", "7", "8", "9", "10", "jack", "queen", "king"};

    /**
     * Standard set of card suits.
     */
    private static final String[] SUITS = {"hearts", "diamonds",
            "clubs", "spades"};

    /**
     * creates constant for number of deck indexes.
     */
    private static final int DECK_INDEXES = 51;

    /**
     * creates constant for number of second Deal return indexes.
     */
    private static final int SECOND_DEAL_RETURN_INDEXES = 52;

    /**
     * Creates constant for number of first deal indexes.
     */
    private static final int FIRST_DEAL_RETURN_INDEXES = 55;

    /**
     * Creates constant for length of number of return values for first deal.
     */
    private static final int FIRST_DEAL_RETURN_VALUES_LENGTH = 56;

    /**
     * Creates constant for second deal return values length.
     */
    private static final int SECOND_DEAL_RETURN_VALUES_LENGTH = 53;

    /**
     * creates constant for INDEX_THREE.
     */
    private static final int INDEX_THREE = 3;

    /**
     * creates constant for shuffle number.
     */
    private static final int SHUFFLE_NUMBER = 50;

    /**
     * creates constant for list offset by 4.
     */
    private static final int LIST_OFFSET_BY_FOUR = 4;

    /**
     * creates constant for list offset by 3.
     */
    private static final int LIST_OFFSET_BY_THREE = 3;

    /**
     * creates constant for length of card lists.
     */
    private static final int CARD_LIST_LENGTH = 52;

    /**
     * creates constant for list offset by 1.
     */
    private static final int LIST_OFFSET_BY_ONE = 1;

    /**
     * creates constant for mreset money.
     */
    private static final int RESET_MONEY = 100;

    /**
     * creates constant for no money.
     */
    private static final int NO_MOONEY = 0;

    /**
     * creates constnat for index of suits.
     */
    private static final int SUIT_INDEXES = 3;

    /**
     * creates constnat for index of suits.
     */
    private static final int CARD_VALUE_INDEXES = 12;

    /**
     * Prevent instantiation.
     * Throw an exception IllegalStateException.
     * if this is ever called
     *
     * @throws IllegalStateException if this is ever called
     *
     */
    private Aceydu() {
        throw new IllegalStateException("Cannot be instantiated");
    }

    private static int welcomeScreen() {
        /*
         * Get user to choose if they want to start-
         * the program, read the rules or end
         * the program
         * Checks to make sure user input was valid
         * Outputs options to user and returns their choice
         */

        // variables
        Scanner userInput = new Scanner(System.in);
        String optionSelect = "";

        while (true) {
            // welcome message
            System.out.println(
                    "Welcome! this program runs Aceydu a card game"
                            + ".\nSelect one of the following options.\n\n1:"
                            + " start game\n2: game rules\n3: End program");
            optionSelect = userInput.nextLine();

            // makes sure input is a number
            try {
                // tries to converts string to int
                int optionSelectAsNumber = Integer.parseInt(optionSelect);

                if (optionSelectAsNumber <= LIST_OFFSET_BY_THREE
                        && optionSelectAsNumber >= 1) {
                    return optionSelectAsNumber;
                } else {
                    System.out.println("Invalid Input");
                }

            } catch (NumberFormatException e) {
                System.out.println("Invalid Input");
            }
        }
    }

    static void gameRules() {
        /*
         * outputs rules for the player
         */

        // prints game rules
        System.out.println(
                "\nAceydu is a card game where the dealer deals "
                        + "two cards then you choose to bet or not."
                        + " If you place a bet the dealer "
                        + "draws an additional card if that "
                        + "card's value is between the previous two cards\n"
                        + "values then you win back your money and more. If the"
                        + " new card was not within the range of the"
                        + " other two then you lose your bet."
                        + " You have 100$ to bet and if run out you lose."
                        + "\n\nValues of face cards"
                        + "and ace\n\nAce: 1\nJack: 11\nQueen: 12\nKing: 13\n");
    }

    private static int[] firstDeal(final int mooney,
            final int[] deckValues, final String[] deckOfCards) {
        /*
         * Gets user to input there bet
         * determines the first two cards pulled from the deck and removes them
         * ouputs cards pulled and returns changes game values
         */

        // variables
        Scanner userInput = new Scanner(System.in);

        int localMoney = mooney;
        int cardOne = 0;
        int cardTwo = 0;
        int randomNumberOne = 0;
        int randomNumberTwo = 0;
        int highCard = 0;
        int lowCard = 0;
        String betAmmount = "";
        Random random = new Random();
        boolean loopOne = true;
        boolean loopTwo = true;
        boolean loopThree = true;
        // order mooney, betAmmount. highCard, lowCard, cardValues ...
        int[] returnValues = new int[FIRST_DEAL_RETURN_VALUES_LENGTH];

        // gets cards from deck and removes them
        System.out.println("\nThe cards drawn are:");

        while (loopOne) {
            // picks number from 0 to 51
            randomNumberOne = (random.nextInt(DECK_INDEXES) + 0);

            /*
             * checks first if card has already been picked
             * 0 reprsenting an empty slot
             */
            if (deckValues[randomNumberOne] != 0) {
                cardOne = deckValues[randomNumberOne];
                System.out.println(deckOfCards[randomNumberOne]);

                // removes card
                deckValues[randomNumberOne] = 0;

                // break loop
                loopOne = false;
            }
        }

        while (loopTwo) {
            // picks number from 0 to 51
            randomNumberTwo = (random.nextInt(DECK_INDEXES) + 0);

            /*
             * checks first if card has already been picked
             * 0 representing an empty slot
             */
            if (deckValues[randomNumberTwo] != 0) {
                cardTwo = deckValues[randomNumberTwo];
                System.out.println(deckOfCards[randomNumberTwo]);

                // removes card
                deckValues[randomNumberTwo] = 0;

                // break loop
                loopTwo = false;
            }
        }

        // finds out which is the highCard and lowCard
        if (cardOne >= cardTwo) {
            highCard = cardOne;
            lowCard = cardTwo;
        } else {
            highCard = cardTwo;
            lowCard = cardOne;
        }

        System.out.println(highCard);
        System.out.println(lowCard);

        // get users bet
        while (loopThree) {
            System.out.printf(
                    "\nYou currently have $%d to bet\nInput"
                            + " bet annount.\n**if you'd"
                            + " like to not bet then bet 0.\nInput:",
                    localMoney);
            betAmmount = userInput.nextLine();

            // makes sure input was a string and is not over users mooney
            try {
                // converts string to int
                int betAmmountAsNumber = Integer.parseInt(betAmmount);

                // makes sure number isn't over total mooney
                if (betAmmountAsNumber <= mooney && betAmmountAsNumber >= 0) {
                    localMoney -= betAmmountAsNumber;
                    returnValues[1] = betAmmountAsNumber;

                    // break loop
                    loopThree = false;
                } else {
                    System.out.println("\nInvalid Input");
                }

            } catch (NumberFormatException e) {
                System.out.println("\nInvalid Input");
            }
        }

        // returns values
        returnValues[0] = localMoney;
        returnValues[2] = highCard;
        returnValues[INDEX_THREE] = lowCard;

        for (int card = LIST_OFFSET_BY_FOUR; card <= FIRST_DEAL_RETURN_INDEXES;
        card++) {
            returnValues[card] = deckValues[card - LIST_OFFSET_BY_FOUR];
        }
        return returnValues;
    }

    private static int[] secondDeal(final int mooney, final int[] deckValues,
            final String[] deckOfCards, final int betAmmountAsNumber,
            final int highCard, final int lowCard) {
        /*
         * Gets the users betAmmount
         * Determines the next card pulled and if user wins or loses
         * outputs and returns the money won or lost
         */

        // variables
        Random random = new Random();
        int localMoney = mooney;
        int card = 0;
        int[] returnValues = new int[SECOND_DEAL_RETURN_VALUES_LENGTH];
        int randomNumber = 0;
        boolean loopOne = true;

        // gets cards from deck and removes them
        System.out.println("\nThe card drawn is:");

        while (loopOne) {
            // picks number from 0 to 51
            randomNumber = (random.nextInt(DECK_INDEXES) + 0);

            /*
             * checks first if card has already been picked
             * 0 reprsenting an empty slot
             */
            if (deckValues[randomNumber] != 0) {
                card = deckValues[randomNumber];
                System.out.println(deckOfCards[randomNumber]);

                // removes card
                deckValues[randomNumber] = 0;

                // break loop
                loopOne = false;
            }
        }

        // checks if user wins or loses
        if (card >= lowCard && card <= highCard) {
            localMoney += betAmmountAsNumber * 2;
            System.out.printf("\nYou won $%d!\n", (betAmmountAsNumber * 2));
        } else {
            System.out.printf("\nYou lost $%d!\n", betAmmountAsNumber);
        }

        // returns values
        returnValues[0] = localMoney;

        for (int cardReturned = 1; cardReturned <= SECOND_DEAL_RETURN_INDEXES;
        cardReturned++) {
            returnValues[cardReturned] = deckValues[cardReturned - 1];
        }
        return returnValues;
    }

    static int[] shuffleDeck(final int[] deckValues) {
        /*
         * Gets current deck with removed cards
         * checks if the deck needs to be reset and resets deck
         * returns reset deck
         */

        // variables
        int emptySlotCounter = 0;
        int counter = 0;

        // counts number of empty slots
        for (int card = 0; card <= DECK_INDEXES; card++) {
            if (deckValues[card] == 0) {
                emptySlotCounter += 1;
            }
        }

        // checks if deck should be shuffled
        if (emptySlotCounter >= SHUFFLE_NUMBER) {
            // resets deck
            for (int suit = 0; suit <= SUIT_INDEXES; suit++) {
                for (int card = 0; card <= CARD_VALUE_INDEXES; card++) {
                    deckValues[counter] = CARD_VALUES[card];
                    counter += 1;
                }
            }
        }

        // returns deck values
        return deckValues;
    }

    static int gameEnd(final int mooney) {
        /*
         * gets user mooney
         * checks if mooney has reached 0 and then declares loss
         * outputs that user loss and returns loss value
         */

        // variables
        Scanner userInput = new Scanner(System.in);
        String endGame = "";
        int restart = 0;

        // checks if user has lost all mooney
        if (mooney == 0) {
            while (true) {
                System.out.println("Game over.\n\nWould you"
                        + " like to play again\n1: yes\n2: no");
                endGame = userInput.nextLine();

                // makes sure input was an int
                try {
                    int endGameAsNumber = Integer.parseInt(endGame);

                    if (endGameAsNumber == 1) {
                        restart = 1;
                        return restart;
                    } else {
                        restart = 2;
                        return restart;
                    }

                } catch (NumberFormatException e) {
                    System.out.println("\nInvalid Input");
                }
            }

        } else {
            return 0;
        }
    }

    /**
     * Runs main program.
     *
     * @param args
     */
    public static void main(final String[] args) {
        // variables
        String[] cards = new String[CARD_LIST_LENGTH];
        int[] deckValues = new int[CARD_LIST_LENGTH];
        int optionSelected = 0;
        int mooney = RESET_MONEY;
        int counter = 0;
        int highCard = 0;
        int lowCard = 0;
        int betAmmountAsNumber = 0;
        int[] gameStageOneResults;
        int[] gameStageTwoResults;
        int gameLoss = 0;
        boolean loopOne = true;
        boolean loopTwo = true;

        while (loopOne) {
            // game reset
            loopTwo = true;
            mooney = RESET_MONEY;
            counter = 0;

            // creates card array and deck values array
            for (int suit = 0; suit <= SUIT_INDEXES; suit++) {
                for (int card = 0; card <= CARD_VALUE_INDEXES; card++) {
                    cards[counter] = (CARD_NAMES[card] + " of "
                            + SUITS[suit]);
                    deckValues[counter] = CARD_VALUES[card];
                    // System.out.println(deckValues[counter]);
                    counter += 1;
                }
            }

            optionSelected = welcomeScreen();

            // picks option selected
            if (optionSelected == 1) {
                while (loopTwo) {
                    gameStageOneResults = firstDeal(mooney, deckValues, cards);

                    // updates game values
                    mooney = gameStageOneResults[0];
                    betAmmountAsNumber = gameStageOneResults[1];
                    highCard = gameStageOneResults[2];
                    lowCard = gameStageOneResults[INDEX_THREE];

                    for (int card = 0; card <= DECK_INDEXES; card++) {
                        deckValues[card] = gameStageOneResults[card
                                + LIST_OFFSET_BY_FOUR];
                    }

                    // plays second game stage if user bets mooney
                    if (betAmmountAsNumber != NO_MOONEY) {
                        gameStageTwoResults = secondDeal(mooney, deckValues,
                                cards, betAmmountAsNumber, highCard, lowCard);

                        // updates game values
                        mooney = gameStageTwoResults[0];

                        for (int card = 0; card <= DECK_INDEXES; card++) {
                            deckValues[card] = gameStageTwoResults[card
                                    + LIST_OFFSET_BY_ONE];
                        }
                    }

                    // shuffles deck if needed
                    deckValues = shuffleDeck(deckValues);

                    gameLoss = gameEnd(mooney);

                    // checks if user lost
                    if (gameLoss > 0) {
                        // checks if user choose to restart
                        if (gameLoss == 1) {
                            loopTwo = false;
                        } else {
                            loopOne = false;
                            loopTwo = false;
                        }
                    }
                }

            } else if (optionSelected == 2) {
                gameRules();
            } else {
                loopOne = false;
                loopTwo = false;
            }
        }
    }
}
