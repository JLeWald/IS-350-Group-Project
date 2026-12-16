import java.util.Random;

/**
 *
 * This class creates a complete Sudoku solution using
 * recursive backtracking, stores the solution, removes
 * numbers to create a playable puzzle, and tracks which
 * cells are fixed and cannot be modified by the player.
 *
 * @author Rain Brown
 */
public class NumberGen {

    private int[][] board = new int[9][9];
    private int[][] solution = new int[9][9];

    private boolean[][] fixedCells = new boolean[9][9];

    private Random random = new Random();

    /**
     * Constructs a new Sudoku board and stores the completed
     * solution before any numbers are removed.
     */
    public NumberGen() {
        generateBoard();
        for (int row = 0; row < 9; row++) {
            for (int col = 0; col < 9; col++) {
                solution[row][col] = board[row][col];
            }
        }
    }

    /**
     * Returns the current Sudoku board.
     *
     * @return the current board
     */
    public int[][] getBoard() {
        return board;
    }

    /**
     * Returns the completed Sudoku solution.
     *
     * @return the solved board
     */
    public int[][] getSolution() {
        return solution;
    }

    /**
     * Determines whether a cell is a fixed puzzle cell.
     *
     * Fixed cells are original puzzle values that the
     * player cannot change.
     *
     * @param row the row index
     * @param col the column index
     * @return true if the cell is fixed, false otherwise
     */
    public boolean isGiven(int row, int col) {
        return fixedCells[row][col];
    }

    /**
     * Checks whether a number matches the solution
     * at a specified location.
     *
     * @param row the row index
     * @param col the column index
     * @param number the number being checked
     * @return true if the number is correct,
     *         false otherwise
     */
    public boolean isCorrect(int row, int col, int number) {
        return solution[row][col] == number;
    }

    /**
     * Places a number into a cell if the cell is
     * not fixed and the number is valid.
     *
     * @param row the row index
     * @param col the column index
     * @param number the number to place
     */
    public void setNumber(int row, int col, int number) {
        if (!fixedCells[row][col] && number >= 1 && number <= 9) {
            board[row][col] = number;
        }
    }

    /**
     * Clears a number from a cell if the cell
     * is not fixed.
     *
     * @param row the row index
     * @param col the column index
     */
    public void clearNumber(int row, int col) {
        if (!fixedCells[row][col]) {
            board[row][col] = 0;
        }
    }

    /**
     * Generates a complete Sudoku board using
     * recursive backtracking.
     *
     * The method attempts to place numbers in
     * each empty cell until a valid solution
     * is found.
     *
     * @return true if a valid board is generated,
     *         false otherwise
     */
    private boolean generateBoard() {

        for (int row = 0; row < 9; row++) {

            for (int col = 0; col < 9; col++) {

                if (board[row][col] == 0) {

                    int[] numbers = {1,2,3,4,5,6,7,8,9};

                    shuffle(numbers);

                    for (int number : numbers) {

                        if (isValid(row, col, number)) {

                            board[row][col] = number;

                            if (generateBoard()) {
                                return true;
                            }

                            board[row][col] = 0;
                        }
                    }

                    return false;
                }
            }
        }

        return true;
    }

    /**
     * Determines whether a number can be legally
     * placed at a specified location.
     *
     * Checks the row, column, and 3x3 subgrid
     * for duplicate values.
     *
     * @param row the row index
     * @param col the column index
     * @param number the number being tested
     * @return true if the number can be placed,
     *         false otherwise
     */
    private boolean isValid(int row, int col, int number) {

        for (int i = 0; i < 9; i++) {
            if (board[row][i] == number) {
                return false;
            }
        }

        for (int i = 0; i < 9; i++) {
            if (board[i][col] == number) {
                return false;
            }
        }

        int boxRow = (row / 3) * 3;
        int boxCol = (col / 3) * 3;

        for (int r = boxRow; r < boxRow + 3; r++) {

            for (int c = boxCol; c < boxCol + 3; c++) {

                if (board[r][c] == number) {
                    return false;
                }
            }
        }

        return true;
    }

    /**
     * Randomly shuffles an array of numbers.
     *
     * to create random Sudoku board generation.
     *
     * @param numbers the array to shuffle
     */
    private void shuffle(int[] numbers) {

        for (int i = numbers.length - 1; i > 0; i--) {

            int index = random.nextInt(i + 1);

            int temp = numbers[i];
            numbers[i] = numbers[index];
            numbers[index] = temp;
        }
    }

    /**
     * Removes numbers from the completed Sudoku
     * board to create a playable puzzle.
     *
     * Remaining cells are marked as fixed cells
     * that cannot be modified by the player.
     *
     * @param amount the number of cells to remove
     */
    public void removeNumbers(int amount) {

        for (int i = 0; i < amount; i++) {

            int row = random.nextInt(9);
            int col = random.nextInt(9);

            while (board[row][col] == 0) {
                row = random.nextInt(9);
                col = random.nextInt(9);
            }

            board[row][col] = 0;
        }

  
        for (int row = 0; row < 9; row++) {
            for (int col = 0; col < 9; col++) {
                fixedCells[row][col] = board[row][col] != 0;
            }
        }
    }
}
