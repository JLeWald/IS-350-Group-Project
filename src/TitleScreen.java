import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.*;

public class TitleScreen extends JPanel {

    private Rectangle playButton;
    private Rectangle settingsButton;
    private Rectangle exitButton;

    public TitleScreen() {

        addMouseListener(new MouseAdapter() {

            @Override
            public void mouseClicked(MouseEvent e) {


                if (playButton != null &&
                        playButton.contains(e.getPoint())) {

                    Display display =
                            (Display) SwingUtilities.getWindowAncestor(TitleScreen.this);

                    display.showDifficultyScreen();
                }

                if (exitButton != null &&
                        exitButton.contains(e.getPoint())) {

                    System.exit(0);
                }
            }
        });
    }
    public Rectangle getPlayButton() {
        return playButton;
    }

    public Rectangle getSettingsButton() {
        return settingsButton;
    }

    public Rectangle getExitButton() {
        return exitButton;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g;

        g2.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);

        // Background
        g2.setColor(new Color(193, 123, 192));
        g2.fillRect(0, 0, getWidth(), getHeight());

        // Title box
        Color myPurple = new Color(159, 123, 193);

        g2.setColor(myPurple);
        g2.fillRoundRect(20, 150, getWidth() - 40, 150, 20, 20);

        g2.setColor(Color.BLACK);
        g2.drawRoundRect(20, 150, getWidth() - 40, 150, 20, 20);

        // Title text
        String title = "SuDoKu";

        g2.setColor(Color.BLACK);
        g2.setFont(new Font("Century Gothic", Font.PLAIN, 60));

        FontMetrics titleFM = g2.getFontMetrics();

        int titleX = (getWidth() - titleFM.stringWidth(title)) / 2;
        int titleY = 250;

        g2.drawString(title, titleX, titleY);

        // Button color
        Color buttonColor = new Color(159, 123, 193);

        // PLAY BUTTON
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

        // SETTINGS BUTTON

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


        // EXIT BUTTON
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
