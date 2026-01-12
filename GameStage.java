/*
 * Creates an abstract class for general info for all gamblers in texas holdem
 *
 * @author  Michael Bruneau
 * @version 1.0
 * @since   2026-01-05
 */

import java.util.Collections;
import java.util.List;
import ConstantPackage.Constants;

public class GameStage {
    /**
     * Get gamblers for turn order and score.
     */
    private List<Gamblers> gamblerStatus = new ArrayList<>();

    /**
     * Round tunr order.
     */
    private ArrayList<String> roundTurnOrder = new ArrayList<>();

    /**
     * Turn order.
     */
    private ArrayList<String> turnOrder = new ArrayList<>();

    /**
     * Creates list for round stages.
     */
    private ArrayList<Integer> roundStages = new ArrayList<>();

    /**
     * Sets default values
     * 
     * @param setIntialTurnOrder
     * @param gamblers
     */
    public GameStage(final ArrayList<String> setIntialTurnOrder, final List<Gamblers> gamblers) {
        this.roundTurnOrder = setIntialTurnOrder;
        this.turnOrder = setIntialTurnOrder;
        this.gamblerStatus = gamblers;
        this.roundStages = Constants.ROUND_STAGES;
    }

    /**
     * Set round turn order.
     */
    public setRoundTurnOrder() {
        this.roundTurnOrder = this.turnOrder;
    }

    /**
     * Shift turn order after round
     */
    public void shiftTurnOrder() {
        Collections.rotate(turnOrder, -1);
    }

    /**
     * Moves to next gamlers turn.
     * 
     * @return round turn order
     */
    public String nextTurn() {
        return roundTurnOrder.remove(0);
    }

    /**
     * Moves to next gameStage.
     * 
     * @return roundStage
     */
    public ArrayList<Integer> gameStageRound() {
        return Collections.rotate(roundStages, -1);
    }

    /**
     * Gets rid of gamblers who lost.
     */
    public void gamblerLost() {
        for (Gamblers gambler : gamblerStatus) {
            if (gambler.getCash() == 0) {
                gamblerStatus.remove(gambler);
            }
        }
    }

    /**
     * Checks if everyone folded.
     *
     * @param totalPot
     * @return int[]
     */
    public int winByDefault(final int totalPot) {
        int notFoldedCounter = 0;
        int[] cashWon = {0, 0, 0, 0};
        for (Gamblers gambler : gamblerStatus) {
            if (gambler.getFolded() != 1) {
                foldCounter += 1;
            }
        }
        if (foldCounter == 1) {
            for (Gamblers gambler : gamblerStatus) {
                if (gambler.getFolded() != 1) {
                    if (gambler.getName() == Constants.PLAYER_ONE) {
                        cashWon[0] = totalPot;
                    }

                    if (gambler.getName() == Constants.PLAYER_TWO) {
                        cashWon[1] = totalPot;
                    }

                    if (gambler.getName() == Constants.PLAYER_THREE) {
                        cashWon[2] = totalPot;
                    }

                    if (gambler.getName() == Constants.PLAYER_FOUR) {
                        cashWon[3] = totalPot;
                    }
                }
            }
        }
        return cashWon;
    }

    /**
     * This method deterimines who wins what at the end fo the each game.
     * Since this method is bigger I'm using another file to intialize it here.
     * 
     * @return int[]
     */
    public int[] gameOutCome() {

    }
}
