package classicgames.ui;

import classicgames.core.GameType;
import classicgames.game.PictureMatching;

import javax.swing.*;
import java.awt.*;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Represents the main application window for ClassicGames.
 * Manages navigation between the game-selection menu and
 * individual game interfaces. Game rules remain outside this class.
 */
public final class MainFrame extends JFrame {

    private static final Logger LOGGER =
            Logger.getLogger(MainFrame.class.getName());

    private static final int WINDOW_WIDTH = 760;
    private static final int WINDOW_HEIGHT = 850;

    private static final String MENU_SCREEN = "GAME_SELECTION";
    private static final String GAME_SCREEN = "ACTIVE_GAME";

    /**
     * Image resources used by Picture Matching.
     * Each image produces two matching cards.
     */
    private static final List<String> IMAGE_PATHS = List.of(
            "/images/Card1.png",
            "/images/Card2.png",
            "/images/Card3.png",
            "/images/Card4.png",
            "/images/Card5.png",
            "/images/Card6.png",
            "/images/Card7.png",
            "/images/Card8.png"
    );

    private final CardLayout cardLayout;
    private final JPanel contentPanel;

    private final JMenuItem returnToMenuItem;

    private PictureMatchingPanel activeGamePanel;

    /**
     * Constructs the main application window.
     */
    public MainFrame() {

        super("ClassicGames");

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setMinimumSize(
                new Dimension(WINDOW_WIDTH, WINDOW_HEIGHT)
        );

        cardLayout = new CardLayout();
        contentPanel = new JPanel(cardLayout);

        GameSelectionPanel selectionPanel =
                new GameSelectionPanel(this::launchGame);

        returnToMenuItem =
                new JMenuItem("Return to Game Selection");

        returnToMenuItem.setEnabled(false);

        configureNavigationMenu();

        contentPanel.add(selectionPanel, MENU_SCREEN);

        setContentPane(contentPanel);

        cardLayout.show(contentPanel, MENU_SCREEN);

        setSize(WINDOW_WIDTH, WINDOW_HEIGHT);
        setLocationRelativeTo(null);
    }

    /**
     * Configures the application's navigation menu.
     */
    private void configureNavigationMenu() {

        JMenuBar menuBar = new JMenuBar();

        JMenu navigationMenu = new JMenu("Navigation");

        returnToMenuItem.addActionListener(
                event -> showGameSelection()
        );

        JMenuItem exitItem = new JMenuItem("Exit");

        exitItem.addActionListener(
                event -> dispose()
        );

        navigationMenu.add(returnToMenuItem);
        navigationMenu.addSeparator();
        navigationMenu.add(exitItem);

        menuBar.add(navigationMenu);

        setJMenuBar(menuBar);
    }

    /**
     * Launches the selected game.
     *
     * @param gameType the type of game selected by the player
     */
    private void launchGame(GameType gameType) {

        if (gameType == null) {
            return;
        }

        if (gameType != GameType.PICTURE_MATCHING) {

            JOptionPane.showMessageDialog(
                    this,
                    "This game has not been integrated yet.",
                    "Game Unavailable",
                    JOptionPane.INFORMATION_MESSAGE
            );

            return;
        }

        startPictureMatching();
    }

    /**
     * Creates and displays a new Picture Matching game.
     * If initialization fails, the application remains on the
     * game-selection screen.
     */
    private void startPictureMatching() {

        try {

            PictureMatching game =
                    new PictureMatching(IMAGE_PATHS);

            PictureMatchingPanel newGamePanel =
                    new PictureMatchingPanel(game);

            if (activeGamePanel != null) {
                activeGamePanel.stopPanelTimers();
                contentPanel.remove(activeGamePanel);
            }

            activeGamePanel = newGamePanel;

            contentPanel.add(activeGamePanel, GAME_SCREEN);

            returnToMenuItem.setEnabled(true);

            cardLayout.show(contentPanel, GAME_SCREEN);

            contentPanel.revalidate();
            contentPanel.repaint();

        } catch (RuntimeException exception) {

            LOGGER.log(
                    Level.SEVERE,
                    "Unable to initialize Picture Matching.",
                    exception
            );

            JOptionPane.showMessageDialog(
                    this,
                    "Picture Matching could not be started.\n\n"
                            + exception.getMessage(),
                    "Game Initialization Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    /**
     * Returns to the game-selection menu.
     * Stops the active game's Swing timers before removing its panel.
     */
    private void showGameSelection() {

        if (activeGamePanel != null) {

            activeGamePanel.stopPanelTimers();

            contentPanel.remove(activeGamePanel);

            activeGamePanel = null;
        }

        returnToMenuItem.setEnabled(false);

        cardLayout.show(contentPanel, MENU_SCREEN);

        contentPanel.revalidate();
        contentPanel.repaint();
    }
}
