package classicgames.game;

import classicgames.core.Game;
import classicgames.core.GameResult;
import classicgames.core.GameType;
import classicgames.core.GameStatus;

import java.time.Duration;
import java.time.Instant;
import java.util.List;
import java.util.Objects;

/**
 * Implements the rules and state management for memory matching.
 * The game creates pairs of identical picture cards.
 * Players select two cards per attempt. Matching cards remain revealed,
 * while mismatched cards remain revealed until the interface
 * requests that the mismatch be resolved.
 * This class contains no Swing components or UI-specific logic.
 */
public final class PictureMatching
        extends Game<PictureMatchingAction> {

    /**
     * Represents the current card-selection phase.
     */
    public enum SelectionState {

        /** Waiting for the player to select the first card. */
        WAITING_FOR_FIRST_CARD,

        /** Waiting for the player to select the second card. */
        WAITING_FOR_SECOND_CARD,

        /** Two mismatched cards are revealed and awaiting resolution. */
        MISMATCH_PENDING
    }

    private final List<String> imagePaths;

    private CardDeck deck;

    private SelectionState selectionState;

    private int firstCardIndex;
    private int secondCardIndex;

    private int attempts;
    private int matchedPairs;
    private int mismatches;

    private Instant startTime;
    private Instant completedAt;

    /**
     * Creates a new game.
     * At least two unique image paths must be provided.
     * Every image path produces two matching cards.
     *
     * @param imagePaths the image resources used to create card pairs
     * @throws NullPointerException if the image list or an entry is null
     * @throws IllegalArgumentException if fewer than two unique
     *         image paths are provided or an entry is blank
     */
    public PictureMatching(List<String> imagePaths) {

        super("Picture Matching", GameType.PICTURE_MATCHING);

        Objects.requireNonNull(
                imagePaths,
                "Image paths cannot be null."
        );

        this.imagePaths = List.copyOf(imagePaths);

        this.deck = new CardDeck(this.imagePaths);

        this.selectionState =
                SelectionState.WAITING_FOR_FIRST_CARD;

        this.firstCardIndex = -1;
        this.secondCardIndex = -1;

        this.attempts = 0;
        this.matchedPairs = 0;
        this.mismatches = 0;
    }

    /**
     * Records and processes a player's card selection.
     * The first selection reveals a card and waits for a second selection.
     * The second selection completes an attempt and
     * determines whether the cards match.
     *
     * @param action the player's card-selection action
     * @throws IllegalArgumentException if the selected card is
     *         unavailable or already revealed
     * @throws IllegalStateException if a mismatch is pending
     *         or another invalid selection state exists
     */
    @Override
    protected void processAction(PictureMatchingAction action) {

        int selectedIndex = action.cardIndex();

        if (selectedIndex >= deck.size()) {
            throw new IllegalArgumentException(
                    "Selected card index is outside the deck."
            );
        }

        if (selectionState == SelectionState.MISMATCH_PENDING) {
            throw new IllegalStateException(
                    "Resolve the current mismatch before selecting another card."
            );
        }

        Card selectedCard = deck.getCard(selectedIndex);

        if (selectedCard.isMatched()) {
            throw new IllegalArgumentException(
                    "This card has already been matched."
            );
        }

        if (selectedCard.isFaceUp()) {
            throw new IllegalArgumentException(
                    "This card is already revealed."
            );
        }

        selectedCard.reveal();

        if (selectionState == SelectionState.WAITING_FOR_FIRST_CARD) {

            firstCardIndex = selectedIndex;

            selectionState =
                    SelectionState.WAITING_FOR_SECOND_CARD;

            return;
        }

        if (selectionState == SelectionState.WAITING_FOR_SECOND_CARD) {

            secondCardIndex = selectedIndex;

            attempts++;

            Card firstCard = deck.getCard(firstCardIndex);

            if (firstCard.getPairId() == selectedCard.getPairId()) {

                firstCard.markMatched();
                selectedCard.markMatched();

                matchedPairs++;

                clearSelection();

                selectionState =
                        SelectionState.WAITING_FOR_FIRST_CARD;

            } else {

                mismatches++;

                selectionState =
                        SelectionState.MISMATCH_PENDING;
            }
        }
    }

    /**
     * Hides both cards involved in the current mismatch.
     * The interface should call this method after its mismatch
     * display delay has finished.
     *
     * @throws IllegalStateException if no mismatch is pending
     *         or the game is not active
     */
    public void resolveMismatch() {

        if (getStatus() != GameStatus.IN_PROGRESS) {
            throw new IllegalStateException(
                    "Mismatches can only be resolved during an active game."
            );
        }

        if (selectionState != SelectionState.MISMATCH_PENDING) {
            throw new IllegalStateException(
                    "There is no pending mismatch to resolve."
            );
        }

        deck.getCard(firstCardIndex).hide();
        deck.getCard(secondCardIndex).hide();

        clearSelection();

        selectionState =
                SelectionState.WAITING_FOR_FIRST_CARD;
    }

    /**
     * Determines whether all matching pairs have been found.
     *
     * @return true if every pair has been matched
     */
    @Override
    protected boolean isGameOver() {
        return matchedPairs == deck.getPairCount();
    }

    /**
     * Creates the final result of the completed game.
     * The score is calculated using the following formula:
     * 100 points per matched pair minus 10 points per mismatch.
     * The final score cannot be negative.
     *
     * @return the completed game result
     */
    @Override
    protected GameResult createResult() {

        completedAt = Instant.now();

        String summary = String.format(
                "Completed Picture Matching: %d pairs matched, "
                        + "%d attempts, %d mismatches, "
                        + "%d seconds elapsed.",
                matchedPairs,
                attempts,
                mismatches,
                getElapsedTime().toSeconds()
        );

        return new GameResult(
                getScore(),
                summary,
                completedAt
        );
    }

    /**
     * Initializes the game timer when a new game starts.
     */
    @Override
    protected void initializeGame() {
        startTime = Instant.now();
        completedAt = null;
    }

    /**
     * Resets the deck, selections, statistics, and timer.
     * A new shuffled deck is created using the original image paths.
     */
    @Override
    protected void resetGameState() {

        deck = new CardDeck(imagePaths);

        selectionState =
                SelectionState.WAITING_FOR_FIRST_CARD;

        firstCardIndex = -1;
        secondCardIndex = -1;

        attempts = 0;
        matchedPairs = 0;
        mismatches = 0;

        startTime = null;
        completedAt = null;
    }

    /**
     * Clears the currently selected card indexes.
     */
    private void clearSelection() {
        firstCardIndex = -1;
        secondCardIndex = -1;
    }

    /**
     * Gets the number of card-selection attempts.
     * An attempt consists of selecting two cards.
     * @return the number of completed attempts
     */
    public int getAttempts() {
        return attempts;
    }

    /**
     * Gets the number of successfully matched pairs.
     *
     * @return the number of matched pairs
     */
    public int getMatches() {
        return matchedPairs;
    }

    /**
     * Gets the number of unsuccessful attempts.
     *
     * @return the number of mismatches
     */
    public int getMismatches() {
        return mismatches;
    }

    /**
     * Gets the number of pairs that remain unmatched.
     *
     * @return the number of remaining pairs
     */
    public int getRemainingPairs() {
        return deck.getPairCount() - matchedPairs;
    }

    /**
     * Gets the current score.
     * The score is calculated as 100 points per matched pair
     * minus 10 points per mismatch, with a minimum of zero.
     *
     * @return the current score
     */
    public int getScore() {

        long calculatedScore =
                (long) matchedPairs * 100L
                        - (long) mismatches * 10L;

        return (int) Math.clamp(calculatedScore, 0L,
                Integer.MAX_VALUE);
    }

    /**
     * Gets the elapsed game time.
     * If the game has not started, the elapsed time is zero.
     * If the game has finished, the final elapsed time is returned.
     *
     * @return the elapsed duration
     */
    public Duration getElapsedTime() {

        if (startTime == null) {
            return Duration.ZERO;
        }

        Instant endTime = completedAt != null
                ? completedAt
                : Instant.now();

        return Duration.between(startTime, endTime);
    }

    /**
     * Gets the current card-selection state.
     *
     * @return the current selection state
     */
    public SelectionState getSelectionState() {
        return selectionState;
    }

    /**
     * Gets the total number of cards in the game.
     *
     * @return the number of cards
     */
    public int getCardCount() {
        return deck.size();
    }

    /**
     * Gets a card at the specified deck position.
     *
     * @param index the zero-based card position
     * @return the requested card
     * @throws IndexOutOfBoundsException if the index is invalid
     */
    public Card getCard(int index) {
        return deck.getCard(index);
    }

    /**
     * Gets a read-only snapshot of the cards in the game.
     *
     * @return an unmodifiable list of the game's cards
     */
    public List<Card> getCards() {
        return deck.getCards();
    }
}