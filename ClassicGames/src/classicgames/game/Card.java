package classicgames.game;

import java.util.Objects;

/**
 * Represents an individual card in the Picture Matching game.
 * Each card has a unique identifier and a pair identifier.
 * Two cards with the same pair identifier represent a match.
 * Card identity is immutable. Visibility and matching state
 * can only be modified by classes in this package.
 */
public final class Card {

    private final long cardId;
    private final long pairId;
    private final String imagePath;

    private boolean faceUp;
    private boolean matched;

    /**
     * Creates a card.
     *
     * @param cardId the unique card identifier
     * @param pairId the identifier shared by matching cards
     * @param imagePath the image resource path
     * @throws IllegalArgumentException if an identifier is negative
     * @throws NullPointerException if imagePath is null
     */
    Card(long cardId, long pairId, String imagePath) {

        Objects.requireNonNull(imagePath, "Image path cannot be null.");

        if (cardId < 0 || pairId < 0) {
            throw new IllegalArgumentException(
                    "Card identifiers cannot be negative."
            );
        }

        if (imagePath.isBlank()) {
            throw new IllegalArgumentException(
                    "Image path cannot be blank."
            );
        }

        this.cardId = cardId;
        this.pairId = pairId;
        this.imagePath = imagePath;

        this.faceUp = false;
        this.matched = false;
    }

    /**
     * Gets the unique card identifier.
     *
     * @return the card identifier
     */
    public long getCardId() {
        return cardId;
    }

    /**
     * Gets the identifier used to determine matching pairs.
     *
     * @return the pair identifier
     */
    public long getPairId() {
        return pairId;
    }

    /**
     * Gets the card's image resource path.
     *
     * @return the image resource path
     */
    public String getImagePath() {
        return imagePath;
    }

    /**
     * Determines whether the card is currently face up.
     *
     * @return true if the card is face up
     */
    public boolean isFaceUp() {
        return faceUp;
    }

    /**
     * Determines whether the card has been matched.
     *
     * @return true if the card has been matched
     */
    public boolean isMatched() {
        return matched;
    }

    /**
     * Reveals the card if it has not already been matched.
     */
    void reveal() {
        if (!matched) {
            faceUp = true;
        }
    }

    /**
     * Hides the card if it has not been matched.
     */
    void hide() {
        if (!matched) {
            faceUp = false;
        }
    }

    /**
     * Marks the card as successfully matched.
     * A card must already be revealed and must not
     * have been previously matched.
     * A matched card always remains face up.
     *
     * @throws IllegalStateException if the card is hidden
     * or already matched
     */
    void markMatched() {
        if (matched || !faceUp) {
            throw new IllegalStateException(
                    "Only an unmatched, revealed card can be marked as matched."
            );
        }
    }

    /**
     * Restores the card to its original state.
     */
    void reset() {
        faceUp = false;
        matched = false;
    }
}
