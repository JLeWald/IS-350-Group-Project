package classicgames.ui;

import classicgames.core.GameStatus;
import classicgames.game.Card;
import classicgames.game.PictureMatching;
import classicgames.game.PictureMatchingAction;

import javax.imageio.ImageIO;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/**
 * Displays and manages the Swing interface for Picture Matching.
 * Game rules remain inside the PictureMatching class. This panel
 * handles user interaction, image presentation, and visual updates.
 */
public final class PictureMatchingPanel extends JPanel {

    private static final int BOARD_COLUMNS = 4;
    private static final int BOARD_ROWS = 4;

    private static final int CARD_WIDTH = 135;
    private static final int CARD_HEIGHT = 155;

    private static final int IMAGE_WIDTH = 110;
    private static final int IMAGE_HEIGHT = 110;

    private static final int MISMATCH_DELAY_MS = 1000;

    private static final String CARD_BACK_TEXT = "?";

    private final PictureMatching game;

    private final JButton[] cardButtons;
    private final Map<String, BufferedImage> imageCache;

    private final JLabel attemptsLabel;
    private final JLabel matchesLabel;
    private final JLabel mismatchesLabel;
    private final JLabel remainingLabel;
    private final JLabel scoreLabel;
    private final JLabel elapsedLabel;

    private final Timer mismatchTimer;
    private final Timer elapsedTimer;

    /**
     * Creates the Picture Matching interface.
     *
     * @param game the initialized Picture Matching game
     * @throws NullPointerException  if the game is null
     * @throws IllegalStateException if a required image cannot be loaded
     */
    public PictureMatchingPanel(PictureMatching game) {
        this.game = Objects.requireNonNull(game, "Game cannot be null.");

        this.cardButtons = new JButton[game.getCardCount()];
        this.imageCache = new HashMap<>();

        attemptsLabel = new JLabel();
        matchesLabel = new JLabel();
        mismatchesLabel = new JLabel();
        remainingLabel = new JLabel();
        scoreLabel = new JLabel();
        elapsedLabel = new JLabel();

        loadImages();

        setLayout(new BorderLayout(12, 12));
        setBorder(new EmptyBorder(15, 15, 15, 15));

        mismatchTimer = new Timer(MISMATCH_DELAY_MS, event -> {
            game.resolveMismatch();
            refreshBoard();
        });

        mismatchTimer.setRepeats(false);

        elapsedTimer = new Timer(1000, event -> updateStatistics());

        buildInterface();

        if (game.getStatus() == GameStatus.READY) {
            game.start();
        }

        refreshBoard();
        elapsedTimer.start();
    }

    /**
     * Loads all card images from the application's resources.
     *
     * @throws IllegalStateException if an image is missing, unreadable,
     *                               or has invalid dimensions
     */
    private void loadImages() {
        for (int imageNumber = 1; imageNumber <= 8; imageNumber++) {

            String resourcePath =
                    "/images/Card" + imageNumber + ".png";

            try (InputStream imageStream =
                         getClass().getResourceAsStream(resourcePath)) {

                if (imageStream == null) {
                    throw new IllegalStateException(
                            "Missing image resource: " + resourcePath);
                }

                BufferedImage image = ImageIO.read(imageStream);

                if (image == null ||
                        image.getWidth() <= 0 ||
                        image.getHeight() <= 0) {

                    throw new IllegalStateException(
                            "Invalid image file: " + resourcePath);
                }

                imageCache.put(resourcePath, image);

            } catch (IOException exception) {
                throw new IllegalStateException(
                        "Unable to load image: " + resourcePath,
                        exception);
            }
        }
    }

    /**
     * Constructs the header, board, and statistics area.
     */
    private void buildInterface() {
        JPanel headerPanel = new JPanel(new BorderLayout());

        JLabel titleLabel = new JLabel(
                "Picture Matching",
                SwingConstants.CENTER
        );

        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 25));

        headerPanel.add(titleLabel, BorderLayout.CENTER);

        JButton restartButton = new JButton("New Game");
        restartButton.addActionListener(event -> restartGame());

        headerPanel.add(restartButton, BorderLayout.EAST);

        add(headerPanel, BorderLayout.NORTH);

        JPanel boardPanel = new JPanel(
                new GridLayout(BOARD_ROWS, BOARD_COLUMNS, 10, 10)
        );

        boardPanel.setBorder(new EmptyBorder(15, 0, 15, 0));

        for (int index = 0; index < cardButtons.length; index++) {
            final int cardIndex = index;

            JButton cardButton = new JButton(CARD_BACK_TEXT);

            cardButton.setPreferredSize(
                    new Dimension(CARD_WIDTH, CARD_HEIGHT)
            );

            cardButton.setFont(
                    new Font("SansSerif", Font.BOLD, 36)
            );

            cardButton.setFocusPainted(false);

            cardButton.addActionListener(
                    event -> selectCard(cardIndex)
            );

            cardButtons[index] = cardButton;
            boardPanel.add(cardButton);
        }

        add(boardPanel, BorderLayout.CENTER);

        JPanel statisticsPanel = new JPanel(
                new GridLayout(2, 3, 12, 6)
        );

        statisticsPanel.add(attemptsLabel);
        statisticsPanel.add(matchesLabel);
        statisticsPanel.add(mismatchesLabel);
        statisticsPanel.add(remainingLabel);
        statisticsPanel.add(scoreLabel);
        statisticsPanel.add(elapsedLabel);

        add(statisticsPanel, BorderLayout.SOUTH);
    }

    /**
     * Processes a player's card selection.
     *
     * @param cardIndex the index of the selected card
     */
    private void selectCard(int cardIndex) {

        if (mismatchTimer.isRunning()) {
            return;
        }

        if (game.getStatus() != GameStatus.IN_PROGRESS) {
            return;
        }

        Card selectedCard = game.getCard(cardIndex);

        if (selectedCard.isFaceUp() || selectedCard.isMatched()) {
            return;
        }

        try {
            game.submitAction(
                    new PictureMatchingAction(cardIndex)
            );

            refreshBoard();

            if (game.getSelectionState()
                    == PictureMatching.SelectionState.MISMATCH_PENDING) {

                mismatchTimer.start();
            }

            if (game.getStatus() == GameStatus.COMPLETED) {
                elapsedTimer.stop();
                showCompletionMessage();
            }

        } catch (IllegalArgumentException |
                 IllegalStateException exception) {

            JOptionPane.showMessageDialog(
                    this,
                    exception.getMessage(),
                    "Invalid Move",
                    JOptionPane.WARNING_MESSAGE
            );
        }
    }

    /**
     * Updates the visual appearance of every card.
     */
    private void refreshBoard() {

        for (int index = 0; index < cardButtons.length; index++) {

            Card card = game.getCard(index);
            JButton button = cardButtons[index];

            button.setIcon(null);

            if (card.isFaceUp() || card.isMatched()) {

                BufferedImage originalImage =
                        imageCache.get(card.getImagePath());

                if (originalImage == null) {
                    throw new IllegalStateException(
                            "No loaded image exists for card: "
                                    + card.getImagePath()
                    );
                }

                button.setText(null);

                button.setIcon(
                        new ImageIcon(
                                scaleImage(
                                        originalImage,
                                        IMAGE_WIDTH,
                                        IMAGE_HEIGHT
                                )
                        )
                );

                button.setEnabled(!card.isMatched());

            } else {

                button.setText(CARD_BACK_TEXT);
                button.setEnabled(
                        game.getStatus() == GameStatus.IN_PROGRESS
                );
            }
        }

        updateStatistics();
    }

    /**
     * Scales an image proportionally into a fixed-size display area.
     * The original image is never modified or stretched.
     *
     * @param source       the original image
     * @param targetWidth  the display area's width
     * @param targetHeight the display area's height
     * @return a centered, proportionally scaled image
     */
    private BufferedImage scaleImage(
            BufferedImage source,
            int targetWidth,
            int targetHeight) {

        BufferedImage result = new BufferedImage(
                targetWidth,
                targetHeight,
                BufferedImage.TYPE_INT_ARGB
        );

        Graphics2D graphics = result.createGraphics();

        try {
            graphics.setRenderingHint(
                    RenderingHints.KEY_INTERPOLATION,
                    RenderingHints.VALUE_INTERPOLATION_BICUBIC
            );

            graphics.setRenderingHint(
                    RenderingHints.KEY_RENDERING,
                    RenderingHints.VALUE_RENDER_QUALITY
            );

            double scale = Math.min(
                    (double) targetWidth / source.getWidth(),
                    (double) targetHeight / source.getHeight()
            );

            int scaledWidth = Math.max(
                    1,
                    (int) Math.round(source.getWidth() * scale)
            );

            int scaledHeight = Math.max(
                    1,
                    (int) Math.round(source.getHeight() * scale)
            );

            int x = (targetWidth - scaledWidth) / 2;
            int y = (targetHeight - scaledHeight) / 2;

            graphics.drawImage(
                    source,
                    x,
                    y,
                    scaledWidth,
                    scaledHeight,
                    null
            );

        } finally {
            graphics.dispose();
        }

        return result;
    }

    /**
     * Refreshes the displayed game statistics.
     */
    private void updateStatistics() {

        attemptsLabel.setText(
                "Attempts: " + game.getAttempts()
        );

        matchesLabel.setText(
                "Matches: " + game.getMatches()
        );

        mismatchesLabel.setText(
                "Mismatches: " + game.getMismatches()
        );

        remainingLabel.setText(
                "Pairs Remaining: " + game.getRemainingPairs()
        );

        scoreLabel.setText(
                "Score: " + game.getScore()
        );

        elapsedLabel.setText(
                "Time: " + formatElapsedTime()
        );
    }

    /**
     * Formats the elapsed game duration as minutes and seconds.
     *
     * @return formatted elapsed time
     */
    private String formatElapsedTime() {

        long totalSeconds = game.getElapsedTime().toSeconds();

        long minutes = totalSeconds / 60;
        long seconds = totalSeconds % 60;

        return String.format(
                "Time: %02d:%02d",
                minutes,
                seconds
        );
    }

    /**
     * Resets and starts a new game.
     */
    private void restartGame() {

        mismatchTimer.stop();
        elapsedTimer.stop();

        game.reset();
        game.start();

        refreshBoard();
        elapsedTimer.start();
    }

    /**
     * Displays the final game result.
     */
    private void showCompletionMessage() {

        String message =
                "Congratulations! You matched every pair.\n\n"
                        + "Attempts: " + game.getAttempts() + "\n"
                        + "Matches: " + game.getMatches() + "\n"
                        + "Mismatches: " + game.getMismatches() + "\n"
                        + "Final Score: " + game.getScore() + "\n"
                        + formatElapsedTime();

        JOptionPane.showMessageDialog(
                this,
                message,
                "Game Completed",
                JOptionPane.INFORMATION_MESSAGE
        );
        }
    /**
     * Stops the panel's Swing timers when the panel is no longer active.
     * This prevents background timer events from continuing after
     * the player leaves the Picture Matching screen.
     */
    public void stopPanelTimers () {
        mismatchTimer.stop();
        elapsedTimer.stop();
    }
}