import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

/**
 * Displays the difficulty selection screen for the Sudoku game.
 *
 * Players can choose between Easy, Medium, and Hard
 * difficulty levels or return to the title screen.
 * Selecting a difficulty launches a new Sudoku puzzle
 * with a predetermined number of removed cells.
 *
 * @author Rain Brown
 *
 */
public class PickDifficulty extends JPanel {

    private Rectangle easyButton;
    private Rectangle mediumButton;
    private Rectangle hardButton;
    private Rectangle backButton;

    /**
     * Creates the difficulty selection screen and
     * initializes the mouse controls used for
     * button interaction.
     */
    public PickDifficulty() {

        addMouseListener(new MouseAdapter() {

            @Override
            public void mouseClicked(MouseEvent e) {

                Display display =
                        (Display) SwingUtilities.getWindowAncestor(PickDifficulty.this);

                if (display == null) {
                    return;
                }

                if (backButton != null && backButton.contains(e.getPoint())) {
                    display.showTitleScreen();
                }
                else if (easyButton != null && easyButton.contains(e.getPoint())) {
                    display.showGameScreen(43);
                }
                else if (mediumButton != null && mediumButton.contains(e.getPoint())) {
                    display.showGameScreen(50);
                }
                else if (hardButton != null && hardButton.contains(e.getPoint())) {
                    display.showGameScreen(63);
                }
            }
        });
    }

    /**
     * Draws the difficulty selection screen.
     *
     * This includes the background, title area,
     * difficulty buttons, and back button.
     *
     * @param g the graphics context used for rendering
     */
    @Override
    protected void paintComponent(Graphics g) {

        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g;
  
        g2.setColor(new Color(193, 123, 192));
        g2.fillRect(0, 0, getWidth(), getHeight());

        Color purple = new Color(159, 123, 193);
      g2.setColor(purple);
        g2.fillRoundRect(20, 150, getWidth() - 40, 150, 20, 20);
        g2.setColor(Color.BLACK);
        g2.setStroke(new BasicStroke(1f));

        g2.drawRoundRect(
                20, 150,
                getWidth() - 40, 150,
                20, 20);

     
     String title = "Choose Difficulty";

        g2.setColor(Color.BLACK);
        g2.setFont(new Font("Century Gothic", Font.BOLD, 40));

        FontMetrics titleFM = g2.getFontMetrics();

        int titleX =
                (getWidth() - titleFM.stringWidth(title)) / 2;

        g2.drawString(title, titleX, 250);
        int buttonWidth = 300;
        int buttonHeight = 70;
        int buttonX = (getWidth() - buttonWidth) / 2;

        easyButton =
                new Rectangle(buttonX, 400, buttonWidth, buttonHeight);

        mediumButton =
                new Rectangle(buttonX, 500, buttonWidth, buttonHeight);

        hardButton =
                new Rectangle(buttonX, 600, buttonWidth, buttonHeight);

        backButton =
                new Rectangle(20, 20, 120, 50);

        drawButton(g2, easyButton, "Easy");
        drawButton(g2, mediumButton, "Medium");
        drawButton(g2, hardButton, "Hard");
        drawButton(g2, backButton, "Back");
    }

    /**
     * Draws a styled button on the screen.
     *
     * The button consists of a rounded rectangle,
     * border, and centered text label.
     *
     * @param g2 the graphics context used for drawing
     * @param button the button's shape and location
     * @param text the text displayed on the button
     */
    private void drawButton(
            Graphics2D g2,
            Rectangle button,
            String text) {

        Color purple = new Color(159, 123, 193);

 //the purple background
        g2.setColor(purple);

        g2.fillRoundRect(
                button.x,
                button.y,
                button.width,
                button.height,
                20,
                20);
        g2.setColor(Color.BLACK);
        g2.setStroke(new BasicStroke(1f));

        g2.drawRoundRect(
                button.x,
                button.y,
                button.width,
                button.height,
                20,
                20);

    
        g2.setColor(Color.BLACK);
        g2.setFont(new Font("Century Gothic", Font.PLAIN, 30));

        FontMetrics fm = g2.getFontMetrics();

        int textX =
                button.x +
                        (button.width - fm.stringWidth(text)) / 2;

        int textY =
                button.y +
                        ((button.height - fm.getHeight()) / 2)
                        + fm.getAscent();

        g2.drawString(text, textX, textY);
    }
}
