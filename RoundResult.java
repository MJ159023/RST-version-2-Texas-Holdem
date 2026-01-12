/*
 * Creates an abstract class for general info for all gamblers in texas holdem
 *
 * @author  Michael Bruneau
 * @version 1.0
 * @since   2026-01-11
 */

import java.util.ArrayList;

public class RoundResult {
    /**
     * hahdjaDHKj.
     */
    public int[] gameOutCome(final int totalPot, final List<Gamblers> gamblerStatus) {
        ArrayList<Integer> pots = new ArrayList<>();
        ArrayList<Integer> playerScores = new ArrayList<>();
        ArrayList<Integer> betAmmounts = new ArrayList<>();
        ArrayList<String> winnerNames = new ArrayList<>();
        ArrayList<String> playerNames = new ArayList<>(); 
        int largestScore = -100;
        int cashWon = 0;
        int[] returnValues;

        // removes folded players from gambles Status
        for (Gamblers player : gamblerStatus) {
            if (playe.getFolded == 1) {
                gamblerStatus.remove(player);
            }
        }

        // determines how many side pots will be needed
        // and gets player scores and names so we know who they belong to
        for (Gamblers player : gamblerStatus) {
            if (betAmmounts.contains(player.getGamblersTotalBetAmmount) == false) {
                pots.add(player.getGamblersTotalBetAmmount());
            }
            betAmmounts.add(player.getGamblersTotalBetAmmount());
            playerScores.add(player.getScore());
        }

        // sort pots form low to high
        pots.sort();

        // normal game
        if (pots.size() == 1) {
            for (int player = 0; player < playerScores.size(); player++) {
                if (playerScores.get(player) >= largestScore) {
                    // checks for ties
                    if (playerScores.get(player) == largestScore) {
                        winnerNames.add(playerNames.get(player));
                    } else {
                        winnerNames.clear();
                        winnerNames.add(playerNames.get(player));
                        largestScore = playerScores.get(player);
                    }
                }
            }
        }
    }
}
