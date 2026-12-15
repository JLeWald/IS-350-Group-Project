
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.*;

/**
 * Creates the title screen for the Sudoku game.
 * 
 * This screen displays the game title and three buttons:
 * Play, Settings, and Exit. The Play button opens the
 * difficulty selection screen, while the Exit button
 * closes the application.
 *
 * @Rain Brown
 * @version 1.0
 */
public class TitleScreen extends JPanel {

    /** Stores the clickable area of the Play button. */
    private Rectangle playButton;

    /** Stores the clickable area of the Settings button. */
    private Rectangle settingsButton;

    /** Stores the clickable area of the Exit button. */
    private Rectangle exitButton;

    /**
     * Creates the title screen and adds mouse interaction
     * for the Play and Exit buttons.
     */
    public TitleScreen() {

        addMouseListener(new MouseAdapter() {

            /**
             * Checks whether the user clicked the Play or Exit button.
             *
             * @param e contains information about the mouse click
             */
            @Override
            public void mouseClicked(MouseEvent e) {

                // Check whether the Play button was clicked
                if (playButton != null &&
                        playButton.contains(e.getPoint())) {

                    Display display =
                            (Display) SwingUtilities.getWindowAncestor(TitleScreen.this);

                    // Make sure the main window exists before changing screens
                    if (display != null) {
                        display.showDifficultyScreen();
                    }
                }

                // Check whether the Exit button was clicked
                if (exitButton != null &&
                        exitButton.contains(e.getPoint())) {

                    // Close the application
                    System.exit(0);
                }
            }
        });
    }

    /**
     * Returns the Play button's clickable area.
     *
     * @return the Play button rectangle
     */
    public Rectangle getPlayButton() {
        return playButton;
    }

    /**
     * Returns the Settings button's clickable area.
     *
     * @return the Settings button rectangle
     */
    public Rectangle getSettingsButton() {
        return settingsButton;
    }

    /**
     * Returns the Exit button's clickable area.
     *
     * @return the Exit button rectangle
     */
    public Rectangle getExitButton() {
        return exitButton;
    }

    /**
     * Draws the title screen, including the background,
     * game title, and three menu buttons.
     *
     * Graphics antialiasing is enabled to make the text
     * and rounded button edges appear smoother.
     *
     * @param g the Graphics object used to draw the screen
     */
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setColor(new Color(193, 123, 192));
        g2.fillRect(0, 0, getWidth(), getHeight());
        Color myPurple = new Color(159, 123, 193);

        g2.setColor(myPurple);
        g2.fillRoundRect(20, 150, getWidth() - 40, 150, 20, 20);
        g2.setColor(Color.BLACK);
        g2.drawRoundRect(20, 150, getWidth() - 40, 150, 20, 20);
        String title = "SuDoKu";

        g2.setColor(Color.BLACK);
        g2.setFont(new Font("Century Gothic", Font.PLAIN, 60));

        FontMetrics titleFM = g2.getFontMetrics();

        int titleX = (getWidth() - titleFM.stringWidth(title)) / 2;
        int titleY = 250;

        g2.drawString(title, titleX, titleY);
        Color buttonColor = new Color(159, 123, 193);

        int buttonWidth = 300;
        int buttonHeight = 70;
        int buttonX = (getWidth() - buttonWidth) / 2;
        int buttonY = 400;

        playButton = new Rectangle(
                buttonX,
                buttonY,
                buttonWidth,
                buttonHeight);

        g2.setColor(buttonColor);
        g2.fillRoundRect(
                buttonX,
                buttonY,
                buttonWidth,
                buttonHeight,
                20,
                20);

        g2.setColor(Color.BLACK);
        g2.drawRoundRect(
                buttonX,
                buttonY,
                buttonWidth,
                buttonHeight,
                20,
                20);

        String playText = "Play";

        g2.setFont(new Font("Century Gothic", Font.PLAIN, 30));

        FontMetrics playFM = g2.getFontMetrics();

        int playX = buttonX +
                (buttonWidth - playFM.stringWidth(playText)) / 2;

        int playY = buttonY +
                ((buttonHeight - playFM.getHeight()) / 2)
                + playFM.getAscent();

        g2.drawString(playText, playX, playY);
        int settingsX = (getWidth() - buttonWidth) / 2;
        int settingsY = 500;

        settingsButton = new Rectangle(
                settingsX,
                settingsY,
                buttonWidth,
                buttonHeight);

        g2.setColor(buttonColor);
        g2.fillRoundRect(
                settingsX,
                settingsY,
                buttonWidth,
                buttonHeight,
                20,
                20);

        g2.setColor(Color.BLACK);
        g2.drawRoundRect(
                settingsX,
                settingsY,
                buttonWidth,
                buttonHeight,
                20,
                20);

        String settingsText = "Settings";

        FontMetrics settingsFM = g2.getFontMetrics();

        int settingsTextX = settingsX +
                (buttonWidth - settingsFM.stringWidth(settingsText)) / 2;

        int settingsTextY = settingsY +
                ((buttonHeight - settingsFM.getHeight()) / 2)
                + settingsFM.getAscent();

        g2.drawString(settingsText, settingsTextX, settingsTextY);
        int exitX = (getWidth() - buttonWidth) / 2;
        int exitY = 600;

        exitButton = new Rectangle(
                exitX,
                exitY,
                buttonWidth,
                buttonHeight);

        g2.setColor(buttonColor);
        g2.fillRoundRect(
                exitX,
                exitY,
                buttonWidth,
                buttonHeight,
                20,
                20);

        g2.setColor(Color.BLACK);
        g2.drawRoundRect(
                exitX,
                exitY,
                buttonWidth,
                buttonHeight,
                20,
                20);

        String exitText = "EXIT";

        FontMetrics exitFM = g2.getFontMetrics();

        int exitTextX = exitX +
                (buttonWidth - exitFM.stringWidth(exitText)) / 2;

        int exitTextY = exitY +
                ((buttonHeight - exitFM.getHeight()) / 2)
                + exitFM.getAscent();

        g2.drawString(exitText, exitTextX, exitTextY);
    }
}
