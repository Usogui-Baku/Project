import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

/**
 * Loads the maze levels from CSV files.
 * Each number in the file represents a cell in the board.
 */
public class CSVBoardLoader implements BoardLoader {

    /**
     * Reads the file line by line and puts the values
     * into the board. Also creates a new step counter.
     * If there is a problem reading the file it prints an error message.
     *
     * @param filename name of the CSV file
     * @return the board with the values read so far
     */
    @Override
    public Board load(String filename) {
        Board board = new Board();
        board.setStepCounter();
        String line;
        int row = 0;

        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            while ((line = br.readLine()) != null && row < 6) {
                String[] values = line.split(",");
                for (int col = 0; col < values.length && col < 10; col++) {
                    int cellType = Integer.parseInt(values[col].trim());
                    board.setCell(row, col, cellType);
                }
                row++;
            }
        } catch (IOException | NumberFormatException e) {
            System.err.println("Error loading level: " + e.getMessage());
        }
        return board;
    }
}