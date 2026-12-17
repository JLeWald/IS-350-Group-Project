package classicgames.game;

import classicgames.core.GameAction;

/**
 * Represents a player's selection of a card in Picture Matching.
 *
 * @param cardIndex the zero-based position of the selected card
 */
public record PictureMatchingAction(int cardIndex)
        implements GameAction {

    /**
     * Validates the selected card index.
     */
    public PictureMatchingAction {
        if (cardIndex < 0) {
            throw new IllegalArgumentException(
                    "Card index cannot be negative."
            );
        }
    }
}