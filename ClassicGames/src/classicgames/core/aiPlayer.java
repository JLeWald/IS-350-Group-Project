package classicgames.core;

/**
 * Capability of an artificial intelligence player.
 * Implementations can be created by individual games that support
 * AI opponents. Games that do not support AI do not need to use
 * this interface.
 *
 * @param <A> the type of action the AI can perform
 * @param <V> the type of information the AI is allowed to observe
 */
public interface aiPlayer<A extends GameAction, V> {

    /**
     * Determines the next action using the information available
     * to the AI player.
     * @param observation the information available to the AI
     * @return the action selected by the AI
     */
    A chooseAction(V observation);
}
