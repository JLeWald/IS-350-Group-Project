package classicgames.manager;

import classicgames.core.Game;
import classicgames.core.GameStatus;

import java.util.Objects;
import java.util.Optional;

/**
 * Manages the currently selected game in ClassicGames.
 * The manager handles game selection, starting, resetting,
 * and clearing the active game. Game-specific actions and
 * rules remain the responsibility of individual game classes.
 * This class supports different game action types without
 * requiring unsafe casts or weakening type safety.
 */
public final class GameManager {

    private Game<?> currentGame;

    /**
     * Creates a game manager with no selected game.
     */
    public GameManager() {
        currentGame = null;
    }

    /**
     * Selects a game to manage.
     * A new game cannot replace a game that is currently running.
     * A completed or ready game may be replaced.
     *
     * @param game the game to select
     * @throws NullPointerException if the game is null
     * @throws IllegalStateException if the current game is active
     */
    public void selectGame(Game<?> game) {

        Objects.requireNonNull(game, "Game cannot be null.");

        if (currentGame != null
                && currentGame.getStatus() == GameStatus.IN_PROGRESS) {

            throw new IllegalStateException(
                    "The active game must be completed or reset "
                            + "before selecting another game."
            );
        }

        currentGame = game;
    }

    /**
     * Starts the currently selected game.
     *
     * @throws IllegalStateException if no game is selected
     *         or the selected game cannot be started
     */
    public void startCurrentGame() {

        if (currentGame == null) {
            throw new IllegalStateException(
                    "No game has been selected."
            );
        }

        currentGame.start();
    }

    /**
     * Resets the currently selected game.
     * The game returns to its initial READY state.
     *
     * @throws IllegalStateException if no game is selected
     */
    public void resetCurrentGame() {

        if (currentGame == null) {
            throw new IllegalStateException(
                    "No game has been selected."
            );
        }

        currentGame.reset();
    }

    /**
     * Clears the currently selected game.
     * An active game must be completed or reset before
     * it can be cleared.
     *
     * @throws IllegalStateException if no game is selected
     *         or the selected game is active
     */
    public void clearCurrentGame() {

        if (currentGame == null) {
            throw new IllegalStateException(
                    "There is no selected game to clear."
            );
        }

        if (currentGame.getStatus() == GameStatus.IN_PROGRESS) {
            throw new IllegalStateException(
                    "An active game cannot be cleared."
            );
        }

        currentGame = null;
    }

    /**
     * Gets the currently selected game, if one exists.
     *
     * @return an Optional containing the selected game,
     *         or an empty Optional if no game is selected
     */
    public Optional<Game<?>> getCurrentGame() {
        return Optional.ofNullable(currentGame);
    }

    /**
     * Determines whether a game is currently selected.
     * @return true if a game is selected
     */
    public boolean hasSelectedGame() {
        return currentGame != null;
    }

    /**
     * Determines whether the selected game is currently running.
     * @return true if a selected game is in progress
     */
    public boolean isGameRunning() {
        return currentGame != null
                && currentGame.getStatus() == GameStatus.IN_PROGRESS;
    }
}
