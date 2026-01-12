// Copyright (c) 2025 St. Mother Teresa HS All rights reserved.

// Created by:  Michael bruneau
// Created on: Oct 24 2025
// Thsi program runs aceydu

#include <iostream>
#include <string>
// For rand() and srand()
#include <cstdlib>
// For time()
#include <ctime>

using std::cout;
using std::cin;
using std::string;

int welcomeScreen() {
    /*
     * Get user to choose if they want to start the program, read the-
     * rules or end
     * the program
     * Checks to make sure user input was valid
     * Outputs options to user and returns their choice
     */

    // variables
    string optionSelected = "";

    while (true) {
        // welcome message
        cout << "Welcome! This program runs aceydu a card game.\nSelect";
        cout << " one of the following";
        cout << " options.\n\n1: start game\n2: game rules\n3: end game\n";
        cin >> optionSelected;

        // make sure user inputs a number
        try {
            // tries to convert string to int
            int optionSelectedAsNumber = std::stoi(optionSelected);

            if (optionSelectedAsNumber <= 3 && optionSelectedAsNumber >= 1) {
                return optionSelectedAsNumber;
            } else {
                cout << "\nInvalid input\n\n";
            }
        } catch (const std::invalid_argument &err) {
            cout << "\nInvalid input\n\n";
        }
    }
}

void gameRules() {
    /*
     * outputs rules for the player
     */
    cout << "\nAceydu is card game where";
    cout << " the dealer deals two cards";
    cout << " then you choose to bet or not.";
    cout << " If you place a bet the dealer draws";
    cout << " an additional card if that cards value is";
    cout << " between the previous two cards\n";
    cout << "values then you win back your mopney and more.";
    cout << " If the new card was not within the range of the";
    cout << " other two then you lose your bet. You have $100";
    cout << " to bet and if you run out you lose.\n\nValues";
    cout << " of face cards and ace\n\nAce: 1\nJack: 11\nQueen: 12\nKing: 13";
}

int* firstDeal(int mooney, int deckValues[], string deckOfCards[]) {
    /*
     * Gets user to input there bet
     * determines the first two cards pulled from the deck and removes them
     * ouputs cards pulled and returns changes game values
     */

    // variables
    int cardOne = 0;
    int cardTwo = 0;
    string randomNumberOne = "";
    string randomNumberTwo = "";
    int highCard = 0;
    int lowCard = 0;
    string betAmmount = "";
    string cardNumberDrawn = "";
    bool loopOne = true;
    bool loopTwo = true;
    bool loopThree = true;
    static int returnValues[56];

    // gets cards from deck and removes them
    cout << "\nThe cards drawn are:";

    while (loopOne) {
        randomNumberOne = std::to_string(rand());
        char digitOne = randomNumberOne.at(1);
        char digitTwo = randomNumberOne.at(2);
        cardNumberDrawn = std::string(1, digitOne) + std::string(1, digitTwo);
        int cardNumberDrawnAsNumber = std::stoi(cardNumberDrawn);

        // makes sure random number was between 0 and 51
        if (cardNumberDrawnAsNumber <= 51 && cardNumberDrawnAsNumber >= 0) {
            // checks if card already been selected
            if (deckValues[cardNumberDrawnAsNumber] != 0) {
                cardOne = deckValues[cardNumberDrawnAsNumber];
                cout << "\n" << deckOfCards[cardNumberDrawnAsNumber];

                // removes card
                deckValues[cardNumberDrawnAsNumber] = 0;

                // breaks loop
                loopOne = false;
            }
        }
    }

    while (loopTwo) {
        randomNumberTwo = std::to_string(rand());
        char digitThree = randomNumberTwo.at(1);
        char digitFour = randomNumberTwo.at(2);
        cardNumberDrawn = std::string(1, digitThree)
        + std::string(1, digitFour);
        int cardNumberDrawnAsNumber = std::stoi(cardNumberDrawn);

        // makes sure random number was between 0 and 51
        if (cardNumberDrawnAsNumber <= 51 && cardNumberDrawnAsNumber >= 0) {
            // checks if card already selected
            if (deckValues[cardNumberDrawnAsNumber] != 0) {
                cardTwo = deckValues[cardNumberDrawnAsNumber];
                cout << "\n" << deckOfCards[cardNumberDrawnAsNumber] << "\n";

                // removes card
                deckValues[cardNumberDrawnAsNumber] = 0;

                // breaks loop
                loopTwo = false;
            }
        }
    }

    // figures out withc card is the high card
    if (cardOne > cardTwo) {
        highCard = cardOne;
        lowCard = cardTwo;
    } else {
        highCard = cardTwo;
        lowCard = cardOne;
    }

    // get users bet
    while (loopThree) {
        cout << "\nYou currently have $" << mooney << " to";
        cout << " bet\nInput bet ammount.\n**If you'd";
        cout << " like to not bet then bet 0.\nInput:";
        cin >> betAmmount;

        // makes sure input was a int
        try {
            // converts string to int
            int betAmmountAsNumber = std::stoi(betAmmount);

            // makes sure bet ammount is not over total mooney or below zero
            if (betAmmountAsNumber <= mooney && betAmmountAsNumber >= 0) {
                mooney -= betAmmountAsNumber;
                returnValues[1] = betAmmountAsNumber;

                // breask loop
                loopThree = false;
            } else {
                cout << "\nInvalid input\n";
            }
        } catch (const std::invalid_argument &err) {
            cout << "\nInvalid input\n";
        }
    }
    // return values
    returnValues[0] = mooney;
    returnValues[2] = highCard;
    returnValues[3] = lowCard;

    for (int i = 4; i <= 55; i++) {
        returnValues[i] = deckValues[i - 4];
    }

    return returnValues;
}

int* secondDeal(int mooney, int deckValues[], string deckOfCards[],
    int betAmmountAsNumber, int highCard, int lowCard) {
    /*
     * Gets the users betAmmount
     * Determines the next card pulled and if user wins or loses
     * outputs and returns the money won or lost
     */

    // variables
    int card = 0;
    static int returnValues[53];
    string randomNumber = "";
    bool loop = true;
    string cardDrawnNumber = "";

    // gets card from deck and removes it
    cout << "\nThe card drawn is:";

    while (loop) {
        randomNumber = std::to_string(rand());
        char digitOne = randomNumber.at(1);
        char digitTwo = randomNumber.at(2);
        cardDrawnNumber = std::string(1, digitOne) + std::string(1, digitTwo);
        int cardDrawnNumberAsNumber = std::stoi(cardDrawnNumber);

        // makes sure random number was between 0 and 51
        if (cardDrawnNumberAsNumber <= 51 && cardDrawnNumberAsNumber >= 0) {
            // makes sure card has not already been picked
            if (deckValues[cardDrawnNumberAsNumber] != 0) {
                card = deckValues[cardDrawnNumberAsNumber];
                cout << "\n" << deckOfCards[cardDrawnNumberAsNumber] << "\n";

                // removes card
                deckValues[cardDrawnNumberAsNumber] = 0;

                // breaks loop
                loop = false;
            }
        }
    }

    // checks if user wins or losses
    if (card >= lowCard && card <= highCard) {
        mooney += betAmmountAsNumber * 2;
        cout << "\nYou won $" << (betAmmountAsNumber * 2) << "!\n";
    } else {
        cout << "\nYou lost $" << betAmmountAsNumber << "!\n";
    }
    // return values
    returnValues[0] = mooney;

    for (int i = 1; i <= 52; i++) {
        returnValues[i] = deckValues[i -1];
    }

    return returnValues;
}

int* shuffleDeck(int deckValues[], int cardValues[]) {
    /*
     * Gets current deck with removed cards
     * checks if the deck needs to be reset and resets deck
     * returns reset deck
     */

    // variables
    int emptySlotCounter = 0;
    int shuffleNumber = 50;
    int counter = 0;
    static int returnResults[52];

    // counts numbers of empty slots
    for (int i = 0; i <= 51; i++) {
        if (deckValues[i] == 0) {
            emptySlotCounter += 1;
        }
    }

    // checks if deck shouldbe shuffled
    if (emptySlotCounter >= shuffleNumber) {
        // reset deck
        for (int i = 0; i <= 3; i++) {
            for (int j = 0; j <= 12; j++) {
                deckValues[counter] = cardValues[j];
                counter += 1;
            }
        }
    }

    for (int i = 0; i <= 51; i++) {
        returnResults[i] = deckValues[i];
    }

    // return deck values
    return returnResults;
}

int gameEnd(int mooney) {
    /*
     * gets user mooney
     * checks if mooney has reached 0 and then declares loss
     * outputs that user loss and returns loss value
     */

    // variables
    string endGame = "";
    int restart = 0;

    // checks if user has lost all mooney
    if (mooney == 0) {
        while (true) {
            cout << "\nGame over.\n\nWould you like to play again?\n1: yes\n2:";
            cout << " no\n";
            cin >> endGame;

            // makes sure user input was a number
            try {
                // tries to convert string to int
                int endGameAsNumber = std::stoi(endGame);

                if (endGameAsNumber == 1) {
                    restart = 1;
                    return restart;
                } else {
                    restart = 2;
                    return restart;
                }
            } catch (const std::invalid_argument &err) {
                cout << "\nInvalid input.";
            }
        }

    } else {
        restart = 0;
        return restart;
    }
}

int main() {
    /*
     * runs main program
     */

    // variables
    string cards[52];
    int deckValues[52];
    string suits[] = {"hearts", "diamonds", "clubs", "spades"};
    string cardNames[] = {"ace", "2", "3", "4",
        "5", "6", "7", "8", "9", "10", "jack", "queen", "king"};
    int cardValues[] = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13};
    int optionSelectedAsNumber = 0;
    int mooney = 100;
    int counter = 0;
    int highCard = 0;
    int lowCard = 0;
    int betAmmountAsNumber = 0;
    int* gameStageOneResults;
    int* gameStageTwoResults;
    int* shuffleDeckResults;
    int gameLoss = 0;
    bool loopOne = true;
    bool loopTwo = true;
    srand(time(0));

    while (loopOne) {
        // game reset
        loopTwo = true;
        mooney = 100;
        counter = 0;

        // creates creates card array and deck values array
        for (int i = 0; i <= 3; i++) {
            for (int j = 0; j <= 12; j++) {
                cards[counter] = (cardNames[j] + " of " + suits[i]);
                deckValues[counter] = cardValues[j];
                counter += 1;
            }
        }

        optionSelectedAsNumber = welcomeScreen();

        if (optionSelectedAsNumber == 1) {
            while (loopTwo) {
                gameStageOneResults = firstDeal(mooney, deckValues, cards);

                // updates game values
                mooney = gameStageOneResults[0];
                betAmmountAsNumber = gameStageOneResults[1];
                highCard = gameStageOneResults[2];
                lowCard = gameStageOneResults[3];

                for (int i = 0; i <= 51; i++) {
                    deckValues[i] = gameStageOneResults[i + 4];
                }

                // plays second game stage if user bets
                if (betAmmountAsNumber != 0) {
                    gameStageTwoResults = secondDeal(mooney, deckValues, cards,
                        betAmmountAsNumber, highCard, lowCard);

                    // updates game values
                    mooney = gameStageTwoResults[0];

                    for (int i = 0; i <= 51; i++) {
                        deckValues[i] = gameStageTwoResults[i + 1];
                    }
                }

                // shuffles deck if required
                shuffleDeckResults = shuffleDeck(deckValues, cardValues);

                for (int i = 0; i <= 51; i++) {
                    deckValues[i] = shuffleDeckResults[i];
                }

                // checks if user lost
                gameLoss = gameEnd(mooney);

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

        } else if (optionSelectedAsNumber == 2) {
            gameRules();
        } else {
            loopOne = false;
            loopTwo = false;
        }
    }
}

