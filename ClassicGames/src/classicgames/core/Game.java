package classicgames.core;

import java.util.Objects;
import java.util.Optional;

/**
 * Provides the shared foundation for all games in ClassicGames.
 * The generic action type allows each game to define its own
 * action class while maintaining compile-time type safety.
 *
 * @param <A> the game-specific action type
 */
public abstract class Game<A extends GameAction> {

    private final String gameName;
    private final GameType gameType;

    private GameStatus status;
    private GameResult result;

    /**
     * Constructs a game with its identifying information.
     *
     * @param gameName the display name of the game
     * @param gameType the type of game
     * @throws IllegalArgumentException if the game name is blank
     * @throws NullPointerException if a required argument is null
     */
    protected Game(String gameName, GameType gameType) {

        Objects.requireNonNull(gameName, "Game name cannot be null.");
        Objects.requireNonNull(gameType, "Game type cannot be null.");

        if (gameName.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Game name cannot be blank."
            );
        }

        this.gameName = gameName;
        this.gameType = gameType;
        this.status = GameStatus.READY;
        this.result = null;
    }

    /**
     * Starts the game and initializes its game-specific state.
     *
     * @throws IllegalStateException if the game is not READY
     */
    public final void start() {

        if (status != GameStatus.READY) {
            throw new IllegalStateException(
                    "Only a ready game can be started."
            );
        }

        initializeGame();
        status = GameStatus.IN_PROGRESS;
    }

    /**
     * Submits an action to the active game.
     * The game checks whether the action ends the game and,
     * if so, creates and stores the final result.
     *
     * @param action the action to process
     * @throws NullPointerException if the action is null
     * @throws IllegalStateException if the game is not active
     */
    public final void submitAction(A action) {

        Objects.requireNonNull(action, "Action cannot be null.");

        if (status != GameStatus.IN_PROGRESS) {
            throw new IllegalStateException(
                    "Actions can only be submitted during an active game."
            );
        }

        processAction(action);

        if (isGameOver()) {
            result = Objects.requireNonNull(
                    createResult(),
                    "A completed game must produce a result."
            );

            status = GameStatus.COMPLETED;
        }
    }

    /**
     * Resets the game to its initial state.
     * Game-specific subclasses must reset their own data
     * through the resetGameState method.
     */
    public final void reset() {

        resetGameState();

        result = null;
        status = GameStatus.READY;
    }

    /**
     * Initializes game-specific data when the game starts.
     * Subclasses may override this method.
     */
    protected void initializeGame() {
        // Default implementation does nothing.
    }

    /**
     * Resets game-specific data.
     * Subclasses may override this method.
     */
    protected void resetGameState() {
        // Default implementation does nothing.
    }

    /**
     * Processes a game-specific player action.
     *
     * @param action the action submitted by the player
     */
    protected abstract void processAction(A action);

    /**
     * Determines whether the game has reached its end condition.
     *
     * @return true if the game is over; otherwise false
     */
    protected abstract boolean isGameOver();

    /**
     * Creates the result after the game has finished.
     *
     * @return the final game result
     */
    protected abstract GameResult createResult();

    /**
     * Gets the game's display name.
     *
     * @return the game name
     */
    public final String getGameName() {
        return gameName;
    }

    /**
     * Gets the game's type.
     *
     * @return the game type
     */
    public final GameType getGameType() {
        return gameType;
    }

    /**
     * Gets the current lifecycle status.
     *
     * @return the game status
     */
    public final GameStatus getStatus() {
        return status;
    }

    /**
     * Gets the result if the game has completed.
     *
     * @return an Optional containing the result, or empty if unfinished
     */
    public final Optional<GameResult> getResult() {
        return Optional.ofNullable(result);
    }
}
