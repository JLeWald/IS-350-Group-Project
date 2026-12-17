package classicgames.game;

import java.util.*;

/**
 * Creates and manages the deck used by Picture Matching.
 * <p>
 * Each supplied image resource produces two cards with the
 * same pair identifier. The completed deck is shuffled before
 * it is made available to the game.
 */
public final class CardDeck {
    private final List<Card> cards;

    /**
     * Creates a shuffled deck containing matching card pairs.
     *
     * @param imagePaths image resource paths for the card pairs
     * @throws NullPointerException     if the list or an entry is null
     * @throws IllegalArgumentException if fewer than two unique
     *                                  image paths are provided or an entry is blank
     */
    public CardDeck(List<String> imagePaths) {

        Objects.requireNonNull(
                imagePaths,
                "Image paths cannot be null."
        );

        if (imagePaths.size() < 2) {
            throw new IllegalArgumentException(
                    "At least two unique image paths are required."
            );
        }

        List<String> validatedPaths = new ArrayList<>();
        Set<String> uniquePaths = new HashSet<>();

        for (String path : imagePaths) {

            Objects.requireNonNull(
                    path,
                    "Image paths cannot contain null entries."
            );

            if (path.isBlank()) {
                throw new IllegalArgumentException(
                        "Image paths cannot contain blank entries."
                );
            }

            if (!uniquePaths.add(path)) {
                throw new IllegalArgumentException(
                        "Each image path must be unique."
                );
            }

            validatedPaths.add(path);
        }

        List<Card> newCards = new ArrayList<>();

        long cardId = 0;

        for (int pairIndex = 0;
             pairIndex < validatedPaths.size();
             pairIndex++) {

            String imagePath = validatedPaths.get(pairIndex);

            newCards.add(
                    new Card(cardId++, pairIndex, imagePath)
            );

            newCards.add(
                    new Card(cardId++, pairIndex, imagePath)
            );
        }

        Collections.shuffle(newCards);

        this.cards = newCards;
    }

    /**
     * Gets the number of cards in the deck.
     *
     * @return the total number of cards
     */
    public int size() {
        return cards.size();
    }

    /**
     * Gets the number of pairs in the deck.
     *
     * @return the total number of matching pairs
     */
    public int getPairCount() {
        return cards.size() / 2;
    }

    /**
     * Gets a card at the specified position.
     *
     * @param index the card's position in the deck
     * @return the requested card
     * @throws IndexOutOfBoundsException if the index is invalid
     */
    public Card getCard(int index) {
        return cards.get(index);
    }

    /**
     * Provides a read-only snapshot of the deck's card collection.
     *
     * @return an immutable list containing the deck's cards
     */
    public List<Card> getCards() {
        return List.copyOf(cards);
    }
}