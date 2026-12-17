package classicgames.core;

/**
 * Represents the lifecycle status of a game.
 */
public enum GameStatus {

    /** The game has been created but has not started. */
    READY,

    /** The game is currently being played. */
    IN_PROGRESS,

    /** The game has reached its completion condition. */
    COMPLETED,

    /**
     * A game operation failed and the game requires
     * a successful reset before it can be used again.
     */
    FAILED
}
