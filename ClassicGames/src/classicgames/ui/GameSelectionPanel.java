package classicgames.ui;

import classicgames.core.GameType;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.Objects;
import java.util.function.Consumer;

/**
 * Displays the available games in the ClassicGames application.
 * This panel is responsible for presenting game choices and
 * notifying the application when a game is selected.
 * It does not create or manage individual game instances.
 */
public final class GameSelectionPanel extends JPanel {

    private final Consumer<GameType> gameSelectionHandler;

    /**
     * Creates the game-selection menu.
     *
     * @param gameSelectionHandler receives the selected game type
     * @throws NullPointerException if the selection handler is null
     */
    public GameSelectionPanel(
            Consumer<GameType> gameSelectionHandler) {

        this.gameSelectionHandler = Objects.requireNonNull(
                gameSelectionHandler,
                "Game selection handler cannot be null."
        );

        setLayout(new BorderLayout(15, 20));
        setBorder(new EmptyBorder(35, 40, 35, 40));

        buildInterface();
    }

    /**
     * Builds the title, game choices, and footer.
     */
    private void buildInterface() {

        JPanel headerPanel = new JPanel();
        headerPanel.setLayout(new BoxLayout(
                headerPanel,
                BoxLayout.Y_AXIS
        ));

        JLabel titleLabel = new JLabel(
                "ClassicGames",
                SwingConstants.CENTER
        );

        titleLabel.setFont(
                new Font("SansSerif", Font.BOLD, 34)
        );

        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitleLabel = new JLabel(
                "Select a game to begin.",
                SwingConstants.CENTER
        );

        subtitleLabel.setFont(
                new Font("SansSerif", Font.PLAIN, 16)
        );

        subtitleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        headerPanel.add(titleLabel);
        headerPanel.add(Box.createVerticalStrut(10));
        headerPanel.add(subtitleLabel);

        add(headerPanel, BorderLayout.NORTH);

        JPanel gamesPanel = new JPanel(
                new GridLayout(3, 1, 12, 12)
        );

        gamesPanel.add(createGameButton(
                "Picture Matching",
                "Find all eight pairs of matching pictures.",
                GameType.PICTURE_MATCHING,
                true
        ));

        gamesPanel.add(createGameButton(
                "Tic Tac Toe",
                "Classic two-player strategy game.",
                GameType.TIC_TAC_TOE,
                false
        ));

        gamesPanel.add(createGameButton(
                "Sudoku",
                "Complete the number-placement puzzle.",
                GameType.SUDOKU,
                false
        ));

        add(gamesPanel, BorderLayout.CENTER);

        JLabel footerLabel = new JLabel(
                "More games will become available as they are integrated.",
                SwingConstants.CENTER
        );

        footerLabel.setFont(
                new Font("SansSerif", Font.ITALIC, 12)
        );

        add(footerLabel, BorderLayout.SOUTH);
    }

    /**
     * Creates a button representing one game.
     *
     * @param title the displayed game title
     * @param description a short description of the game
     * @param gameType the corresponding game type
     * @param available whether the game is currently implemented
     * @return the configured game-selection button
     */
    private JButton createGameButton(
            String title,
            String description,
            GameType gameType,
            boolean available) {

        JButton button = new JButton(
                "<html><div style='text-align:center;'>"
                        + "<b>" + title + "</b><br>"
                        + description
                        + "</div></html>"
        );

        button.setEnabled(available);
        button.setFocusPainted(false);
        button.setFont(
                new Font("SansSerif", Font.PLAIN, 15)
        );

        if (available) {
            button.addActionListener(event ->
                    gameSelectionHandler.accept(gameType)
            );
        } else {
            button.setToolTipText(
                    "This game has not been integrated yet."
            );
        }

        return button;
    }
}
