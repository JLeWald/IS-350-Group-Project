import javax.swing.*;
import java.awt.*;

/**
 * Displays and manages the game timer for the Sudoku game.
 *
 * This panel tracks the amount of time a player spends
 * solving a puzzle and updates the displayed time every
 * second using a Swing Timer.
 *
 * @author Rain Brown
 */
public class ScoreHolder extends JPanel {

    private int seconds = 0;
    private Timer timer;
    private JLabel timerLabel;

    /**
     * Constructs the timer panel and starts the timer.
     *
     * The timer updates once per second and displays
     * elapsed time in minutes and seconds format.
     */
    public ScoreHolder() {

        setBackground(new Color(193, 123, 192));

        timerLabel = new JLabel("Time: 00:00");
        timerLabel.setFont(new Font("Arial", Font.BOLD, 24));

        add(timerLabel);

        timer = new Timer(1000, e -> {
            seconds++;

            int minutes = seconds / 60;
            int remainingSeconds = seconds % 60;

            timerLabel.setText(String.format(
                    "Time: %02d:%02d", minutes, remainingSeconds
            ));
        });

        timer.start();
    }

    /**
     * Stops the timer from counting further.
     *
     * This method is typically called when the
     * player completes the Sudoku puzzle.
     */
    public void stopTimer() {
        timer.stop();
    }

    /**
     * Resets the timer back to zero and updates
     * the displayed time.
     */
    public void resetTimer() {
        seconds = 0;
        timerLabel.setText("Time: 00:00");
    }

    /**
     * Returns the number of elapsed seconds.
     *
     * @return the total number of seconds that
     *         have passed since the timer started
     */
    public int getElapsedSeconds() {
        return seconds;
    }
}
