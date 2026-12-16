import javax.swing.JFrame;

/**
 * The main application window for the Sudoku game.
 * make sure to have this in main or SRC to run the game
 *
 * This class manages switching between the different
 * screens of the application, including the title
 * screen, difficulty selection screen, and game board.
 *
 * @author Rain Brown
 */
public class Display extends JFrame {

    /**
     * Creates the main game window and displays
     * the title screen when the application starts.
     */
    public Display() {

        setTitle("Sudoku");
        setSize(490, 820);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        setContentPane(new TitleScreen());

        setVisible(true);
    }

    /**
     * Changes the current display to the
     * difficulty selection screen.
     */
    public void showDifficultyScreen() {

        setContentPane(new PickDifficulty());

        revalidate();
        repaint();
    }

    /**
     * Changes the current display to the
     * game's title screen.
     */
    public void showTitleScreen() {

        setContentPane(new TitleScreen());

        revalidate();
        repaint();
    }

    /**
     * Changes the current display to the
     * Sudoku game board.
     *
     * @param difficulty the selected difficulty level
     */
    public void showGameScreen(int difficulty) {

        setContentPane(new SudokuBoard(difficulty));

        revalidate();
        repaint();
    }
}
