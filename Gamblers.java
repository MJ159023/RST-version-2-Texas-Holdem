/*
 * Creates an abstract class for general info for all gamblers in texas holdem
 *
 * @author  Michael Bruneau
 * @version 1.0
 * @since   2026-01-05
 */

 public abstract class Gamblers {
    /**
     * Holds gambler name.
     */
    private String name;

    /**
     * Holds value for cash.
     */
    private int cash;

    /**
     * Holds folded value.
     */
    private int folded;

    /**
     * Holds option selcted.
     */
    private int optionSelected;

    /**
     * Holds gamblers total bet ammount.
     */
    private int gamblersToatlBetAmmount;

    /**
     * Holds gamblers total score.
     */
    private int score;

    /**
     * Holds cards held.
     */
    private List<Card> cardsHeld = new ArrayList<>();

    /**
     * gets name.
     *
     * @return name
     */
    public String getName() {
        return this.name;
    }

    /**
     * gets cash.
     *
     * @return cash
     */
    public int getCash() {
        return this.cash;
    }

    /**
     * gets folded.
     *
     * @return folded
     */
    public int getFolded() {
        return this.folded;
    }

    /**
     * gets option selected.
     *
     * @return optionSelected
     */
    public int getOptionSelected() {
        return this.optionSelected;
    }

    /**
     * gets gamblers total bet.
     *
     * @return gamblersTotalBetAmmount
     */
    public int getGamblersTotalBetAmmount() {
        return this.gamblersToatlBetAmmount;
    }

    /**
     * gets score.
     *
     * @return score
     */
    public int getScore() {
        return this.score;
    }

    /**
     * gets cards held.
     *
     * @return cardsHeld
     */
    public list<Card> getCardsHeld() {
        return this.cardsHeld;
    }

    /**
     * sets name.
     *
     * @param setName
     */
    public void setName(final String setName) {
        this.name = setName;
    }

    /**
     * sets cash.
     *
     * @param setCash
     */
    public void setCash(final int setCash) {
        this.cash = setCash;
    }

    /**
     * sets folded.
     *
     * @param setFolded
     */
    public void setFolded(final int setFolded) {
        this.folded = setFolded;
    }

    /**
     * sets option selected.
     *
     * @param setOptionSelected
     */
    public void setOptionSelected(final int setOptionSelected) {
        this.optionSelected = setOptionSelected;
    }

    /**
     * sets gamblers total bet ammount.
     *
     * @param setGamblerTotalBetAmmount
     */
    public void setGamblerTotalBetAmmount(final int setGamblerTotalBetAmmount) {
        this.gamblersToatlBetAmmount = setGamblerTotalBetAmmount;
    }

    /**
     * sets score.
     *
     * @param setScore
     */
    public void setScore(final int setScore) {
        this.score = setScore;
    }

    /**
     * sets cards held.
     *
     * @param setCardsHeld
     */
    public void setCardsHeld(final int setCardsHeld) {
        this.cardsHeld = setCardsHeld;
    }
 }
