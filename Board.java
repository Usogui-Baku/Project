/**
 * This class is used to store the maze board.
 * The board has 6 rows and 10 columns.
 */
public class Board implements Cloneable {
    private final int COLUMNS = 10;
    private final int ROWS = 6;
    private Integer[][] grid;

    /**
     * Keeps track of the steps taken by the player.
     */
    public StepCounter stepCounter;

    /**
     * Creates a board using rows and columns.
     */
    public Board() {
        this.grid = new Integer[ROWS][COLUMNS];
    }

    /**
     * This method creates a new step counter.
     */
    public void setStepCounter() {
        stepCounter = new StepCounter();
    }

    /**
     * This method sets the value of a cell.
     * It only changes the cell if it is inside the board.
     *
     * @param row row of the cell
     * @param col column of the cell
     * @param value value we want to store
     */
    public void setCell(int row, int col, int value) {
        if (row >= 0 && row < ROWS && col >= 0 && col < COLUMNS) {
            grid[row][col] = value;
        }
    }

    /**
     * This method gets the value of the cell.
     * If the cell is outside the board it returns -1.
     *
     * @param row row of the cell
     * @param col column of the cell
     * @return value of the cell or -1 if outside the board
     */
    public int getCell(int row, int col) {
        if (row >= 0 && row < ROWS && col >= 0 && col < COLUMNS) {
            return grid[row][col];
        }
        return -1; // Cell is outside the board
    }

    /**
     * This method makes a copy of the board.
     * It copies all the cells and also creates a new step counter.
     *
     * @return the copied board
     */
    @Override
    public Board clone() {
        Board copy = new Board();
        copy.setStepCounter();
        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLUMNS; c++) {
                copy.setCell(r, c, this.grid[r][c]);
            }
        }
        return copy;
    }
}