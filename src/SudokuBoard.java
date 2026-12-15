
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import javax.swing.*;

/**
 * Displays and manages the main Sudoku gameplay screen.
 *
 * This class is responsible for drawing the Sudoku board,
 * processing mouse and keyboard input, managing the game
 * timer, handling user selections, and communicating with
 * the NumberGen class to update puzzle values.
 *
 * @author Rain Brown
 */
public class SudokuBoard extends JPanel {

public class SudokuBoard extends JPanel {

    private final int boardSize = 405;
    private final int cellSize = 45;
    private final int buttonWidth = 70;
    private final int buttonHeight = 50;
    private final int buttonSpace = 8;
private Rectangle[] numberButtons = new Rectangle[9];
    private Rectangle backButton;private NumberGen puzzle;
    private int selectedRow = -1;
    private int selectedCol = -1;
    private int selectedNumber = 0;
    private int seconds = 0;
    private Timer timer;

  /**
 * Creates a Sudoku game board using the selected
 * difficulty level.
 *
 * A complete puzzle is generated and numbers are
 * removed based on the chosen difficulty. The game
 * timer begins immediately and event listeners are
 * initialized for player interaction.
 *
 * @param difficulty the number of cells removed
 *                   from the completed puzzle
 */
public SudokuBoard(int difficulty) {

    public SudokuBoard(int difficulty) {

        setBackground(new Color(193, 123, 192));
        setFocusable(true);
 puzzle = new NumberGen();
        puzzle.removeNumbers(difficulty);
        timer = new Timer(1000, e -> {
            seconds++;
            repaint();
        });

        timer.start();

        addMouseListener(new MouseAdapter() {

            @Override
            public void mouseClicked(MouseEvent e) {

                int mouseX = e.getX();
                int mouseY = e.getY();

                Display display =
                        (Display) SwingUtilities.getWindowAncestor(SudokuBoard.this);
                if (backButton != null && backButton.contains(e.getPoint())) {

                    stopTimer();

                    if (display != null) {
                        display.showDifficultyScreen();
                    }

                    return;
                }

        
                for (int i = 0; i < numberButtons.length; i++) {

                    if (numberButtons[i] != null &&
                            numberButtons[i].contains(e.getPoint())) {

                        int clickedNumber = i + 1;

                        if (selectedRow != -1 && selectedCol != -1) {

                            if (selectedNumber == clickedNumber) {
                                selectedNumber = 0;
                            } else {
                                selectedNumber = clickedNumber;
                                enterNumber(clickedNumber);
                                selectedNumber = 0;
                            }

                        } else {
                            if (selectedNumber == clickedNumber) {
                                selectedNumber = 0;
                            } else {
                                selectedNumber = clickedNumber;
                            }
                        }

                        repaint();
                        requestFocusInWindow();
                        return;
                    }
                }
                int startX = (getWidth() - boardSize) / 2;
                int startY = (getHeight() - boardSize) / 2 - 30;

                if (mouseX >= startX &&
                        mouseX < startX + boardSize &&
                        mouseY >= startY &&
                        mouseY < startY + boardSize) {

                    selectedCol = (mouseX - startX) / cellSize;
                    selectedRow = (mouseY - startY) / cellSize;
                    if (selectedNumber != 0) {
                        enterNumber(selectedNumber);
                        selectedNumber = 0;
                    }

                    repaint();
                    requestFocusInWindow();
                }
            }
        });
        addKeyListener(new KeyAdapter() {

            @Override
            public void keyPressed(KeyEvent e) {

                int number = 0;
                if (e.getKeyCode() >= KeyEvent.VK_1 &&
                        e.getKeyCode() <= KeyEvent.VK_9) {

                    number = e.getKeyCode() - KeyEvent.VK_0;
                }

                else if (e.getKeyCode() >= KeyEvent.VK_NUMPAD1 &&
                        e.getKeyCode() <= KeyEvent.VK_NUMPAD9) {

                    number = e.getKeyCode() - KeyEvent.VK_NUMPAD0;
                }
                if (e.getKeyCode() == KeyEvent.VK_BACK_SPACE ||
                        e.getKeyCode() == KeyEvent.VK_DELETE) {

                    if (selectedRow != -1 && selectedCol != -1) {
                        puzzle.clearNumber(selectedRow, selectedCol);
                        repaint();
                    }

                    return;
                }
                if (number >= 1 && number <= 9) {

                    if (selectedRow != -1 && selectedCol != -1) {
                        enterNumber(number);
                    }

                    selectedNumber = 0;
                    repaint();
                }
            }
        });
    }

  
    private void enterNumber(int number) {

        if (selectedRow == -1 || selectedCol == -1) {
            return;
        }
        if (puzzle.isGiven(selectedRow, selectedCol)) {
            return;
        }

        puzzle.setNumber(selectedRow, selectedCol, number);

        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {

        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g;

        int startX = (getWidth() - boardSize) / 2;
        int startY = (getHeight() - boardSize) / 2 - 30;
        int minutes = seconds / 60;
        int remainingSeconds = seconds % 60;

        String time = String.format(
                "%02d:%02d", minutes, remainingSeconds);

        g2.setColor(Color.BLACK);
        g2.setFont(new Font("Century Gothic", Font.BOLD, 25));

        FontMetrics timerFM = g2.getFontMetrics();

        int timerX =
                (getWidth() - timerFM.stringWidth(time)) / 2;

        int timerY = startY - 15;

        g2.drawString(time, timerX, timerY);
        g2.setColor(Color.WHITE);
        g2.fillRect(startX, startY, boardSize, boardSize);
        if (selectedRow != -1 && selectedCol != -1) {

            int selectedX = startX + selectedCol * cellSize;
            int selectedY = startY + selectedRow * cellSize;

            g2.setColor(new Color(220, 205, 235));

            g2.fillRect(
                    selectedX,
                    selectedY,
                    cellSize,
                    cellSize);
        }
        int[][] board = puzzle.getBoard();

        g2.setFont(new Font("Arial", Font.BOLD, 20));

        for (int row = 0; row < 9; row++) {

            for (int col = 0; col < 9; col++) {

                if (board[row][col] != 0) {

                    int x = startX + (col * cellSize) + 17;
                    int y = startY + (row * cellSize) + 30;

                    if (!puzzle.isGiven(row, col) &&
                            !puzzle.isCorrect(row, col, board[row][col])) {

                        g2.setColor(new Color(220, 40, 40));
                    } else {
                        g2.setColor(Color.BLACK);
                    }

                    g2.drawString(
                            String.valueOf(board[row][col]),
                            x,
                            y);
                }
            }
        }

        g2.setColor(Color.BLACK);
        g2.setStroke(new BasicStroke(1));

        for (int i = 0; i <= 9; i++) {

            int position = i * cellSize;

            g2.drawLine(
                    startX + position,
                    startY,
                    startX + position,
                    startY + boardSize);

            g2.drawLine(
                    startX,
                    startY + position,
                    startX + boardSize,
                    startY + position);
        }
        g2.setStroke(new BasicStroke(3));

        for (int i = 0; i <= 9; i += 3) {

            int position = i * cellSize;

            g2.drawLine(
                    startX + position,
                    startY,
                    startX + position,
                    startY + boardSize);

            g2.drawLine(
                    startX,
                    startY + position,
                    startX + boardSize,
                    startY + position);
        }
        int totalWidth =
                (buttonWidth * 5) + (buttonSpace * 4);

        int buttonStartX =
                (getWidth() - totalWidth) / 2;

        int buttonStartY =
                startY + boardSize + 30;

        for (int i = 0; i < 9; i++) {

            int row = i / 5;
            int col = i % 5;

            int x = buttonStartX +
                    col * (buttonWidth + buttonSpace);

            int y = buttonStartY +
                    row * (buttonHeight + buttonSpace);
            if (row == 1) {
                x += (buttonWidth + buttonSpace) / 2;
            }

            numberButtons[i] = new Rectangle(
                    x, y, buttonWidth, buttonHeight);
            if (selectedNumber == i + 1) {
                g2.setColor(new Color(125, 85, 160));
            } else {
                g2.setColor(new Color(159, 123, 193));
            }

            g2.fillRoundRect(
                    x, y,
                    buttonWidth, buttonHeight,
                    8, 8);

            // Number button outline
            g2.setColor(Color.BLACK);
            g2.setStroke(new BasicStroke(2f));

            g2.drawRoundRect(
                    x, y,
                    buttonWidth, buttonHeight,
                    8, 8);
            g2.setColor(Color.BLACK);
            g2.setFont(new Font("Arial", Font.BOLD, 22));

            String number = String.valueOf(i + 1);

            FontMetrics fm = g2.getFontMetrics();

            int textX =
                    x + (buttonWidth - fm.stringWidth(number)) / 2;

            int textY =
                    y + (buttonHeight - fm.getHeight()) / 2
                            + fm.getAscent();

            g2.drawString(number, textX, textY);
        }

        backButton = new Rectangle(20, 20, 120, 50);

        g2.setColor(new Color(159, 123, 193));

        g2.fillRoundRect(
                backButton.x,
                backButton.y,
                backButton.width,
                backButton.height,
                20, 20);

  
        g2.setColor(Color.BLACK);
        g2.setStroke(new BasicStroke(1f));

        g2.drawRoundRect(
                backButton.x,
                backButton.y,
                backButton.width,
                backButton.height,
                20, 20);
        g2.setFont(new Font("Century Gothic", Font.PLAIN, 30));

        FontMetrics backFM = g2.getFontMetrics();

        int backTextX =
                backButton.x +
                        (backButton.width - backFM.stringWidth("Back")) / 2;

        int backTextY =
                backButton.y +
                        (backButton.height - backFM.getHeight()) / 2
                        + backFM.getAscent();

        g2.drawString("Back", backTextX, backTextY);
    }
    public void stopTimer() {

        if (timer != null) {
            timer.stop();
        }
    }
    public int getElapsedSeconds() {
        return seconds;
    }

    @Override
    public void removeNotify() {

        stopTimer();
        super.removeNotify();
    }
}


