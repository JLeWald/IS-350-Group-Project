package classicgames.core;

import java.time.Instant;
import java.util.Objects;

/**
 * Represents the final result of a completed game.
 * Records provide immutable data storage and automatically
 * generate accessors, equals(), hashCode(), and toString().
 *
 * @param score the final score
 * @param summary a description of the outcome
 * @param completedAt the time the game was completed
 */
public record GameResult(
        int score,
        String summary,
        Instant completedAt
) {

    /**
     * Validates the values provided when creating a game result.
     *
     * @throws NullPointerException if summary or completedAt is null
     * @throws IllegalArgumentException if summary is blank
     */
    public GameResult {

        Objects.requireNonNull(summary, "Summary cannot be null.");
        Objects.requireNonNull(completedAt, "Completion time cannot be null.");

        if (summary.isBlank()) {
            throw new IllegalArgumentException(
                    "Summary cannot be blank."
            );
        }
    }
}
