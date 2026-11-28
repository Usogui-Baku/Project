/**
 * Interface for loading the maze from a file.
 */
public interface BoardLoader {

    /**
     * Takes the file name and loads the board from it.
     *
     * @param filename name of the file to load
     * @return loaded maze board
     */
    Board load(String filename);
}