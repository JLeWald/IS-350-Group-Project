import classicgames.ui.MainFrame;

import javax.swing.*;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Provides the entry point for the ClassicGames application.
 * Initializes and launches the desktop application on Swing's
 * Event Dispatch Thread.
 */
public final class Main {

    /**
     * Prevents unnecessary instances of the application entry class.
     */
    private Main() {
    }

    private static final Logger LOGGER =
            Logger.getLogger(Main.class.getName());

    /**
     * Launches the ClassicGames application.
     *
     * @param args command-line arguments
     */
    static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            try {

                MainFrame mainFrame = new MainFrame();

                mainFrame.setVisible(true);

            } catch (RuntimeException exception) {

                LOGGER.log(
                        Level.SEVERE,
                        "ClassicGames failed to start.",
                        exception
                );

                String errorMessage = exception.getMessage() != null
                        ? exception.getMessage()
                        : "An unexpected application error occurred.";

                JOptionPane.showMessageDialog(
                        null,
                        "ClassicGames could not start.\n\n"
                                + errorMessage,
                        "Application Startup Error",
                        JOptionPane.ERROR_MESSAGE
                );
            }
        });
    }
}
