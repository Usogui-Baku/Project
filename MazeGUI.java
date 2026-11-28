import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.io.File;
import javax.swing.*;

/**
 * Displays the maze and handles player input.
 */
public class MazeGUI extends JFrame {
    private Board originalBoard;
    private Board currentBoard;
    private GameEngine engine;
    private GamePanel gamePanel;
    private InfoPanel infoPanel;
    private JMenuItem resetItem;

    /**
     * Creates the game window and initializes its controls.
     */
    public MazeGUI() {
        setTitle("16-Bit Maze");
        setSize(640, 480); // Sets the size of the game window
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        initMenu();

        infoPanel = new InfoPanel();
        gamePanel = new GamePanel();
        add(infoPanel, BorderLayout.NORTH);
        add(gamePanel, BorderLayout.CENTER);

        // Handle Keyboard Input
        addKeyListener(new KeyAdapter() {
            /**
             * Handles the arrow keys to move the player.
             * Updates the steps and coins, and checks if the player won.
             *
             * @param e key pressed by the player
             */
            @Override
            public void keyPressed(KeyEvent e) {
                if (engine == null)
                    return;

                switch (e.getKeyCode()) {
                    case KeyEvent.VK_UP -> engine.movePlayer(-1, 0);
                    case KeyEvent.VK_DOWN -> engine.movePlayer(1, 0);
                    case KeyEvent.VK_LEFT -> engine.movePlayer(0, -1);
                    case KeyEvent.VK_RIGHT -> engine.movePlayer(0, 1);
                }
                infoPanel.setInfoSteps(currentBoard.stepCounter.getSteps());
                infoPanel.setInfoCoins(engine.getCoins());
                gamePanel.repaint();

                // Check for victory
                if (engine.playerWins()) {
                    JOptionPane.showMessageDialog(MazeGUI.this,
                            "Congratulations! You found the exit.\nYour got "
                                    + (infoPanel.getInfoSteps() * -1 + infoPanel.getInfoCoins() * 5)
                                    + "points",
                            "Level Complete", JOptionPane.INFORMATION_MESSAGE);

                    // Optional: Disable engine to prevent movement after win
                    engine = null;
                    resetItem.setEnabled(false);
                }
            }
        });
    }

    private void initMenu() {
        JMenuBar menuBar = new JMenuBar();
        JMenu gameMenu = new JMenu("Game");

        JMenuItem openItem = new JMenuItem("Open");
        resetItem = new JMenuItem("Reset");
        resetItem.setEnabled(false); // Disabled by default

        openItem.addActionListener(e -> openFile());
        resetItem.addActionListener(e -> resetGame());

        gameMenu.add(openItem);
        gameMenu.add(resetItem);
        menuBar.add(gameMenu);
        setJMenuBar(menuBar);
    }

    private void openFile() {
        JFileChooser fileChooser = new JFileChooser(System.getProperty("user.dir"));
        int result = fileChooser.showOpenDialog(this);

        if (result == JFileChooser.APPROVE_OPTION) {
            File selectedFile = fileChooser.getSelectedFile();
            CSVBoardLoader loader = new CSVBoardLoader();

            // Load and Store
            originalBoard = loader.load(selectedFile.getAbsolutePath());
            currentBoard = originalBoard.clone();
            engine = new GameEngine(currentBoard);

            resetItem.setEnabled(true);
            gamePanel.setBoard(currentBoard);
            infoPanel.setInfoSteps(0);
            infoPanel.setInfoCoins(0);
            gamePanel.repaint();
        }
    }

    private void resetGame() {
        if (originalBoard != null) {
            currentBoard = originalBoard.clone();
            engine = new GameEngine(currentBoard);
            gamePanel.setBoard(currentBoard);
            infoPanel.setInfoSteps(0);
            infoPanel.setInfoCoins(0);
            gamePanel.repaint();
        }
    }

    // Inner class for information panel
    /**
     * Displays the current step and coin counts.
     */
    private class InfoPanel extends JPanel {
        private JLabel infoSteps;
        private JLabel infoCoins;

        /**
         * Creates the information panel with initial counter values.
         */
        public InfoPanel() {
            this.setLayout(new FlowLayout());
            this.add(new JLabel("Steps: "));
            // infoRemainingSteps is a label which value can be changed using its method
            // called
            // setText
            infoSteps = new JLabel("0");
            this.add(infoSteps);
            this.add(new JLabel("Coins: "));
            // infoCoins is a label which value can be changed using its method called
            // setText
            infoCoins = new JLabel("0");
            this.add(infoCoins);
        }

        /**
         * Updates the displayed step count.
         *
         * @param remainingSteps the current number of steps
         */
        public void setInfoSteps(int remainingSteps) {
            this.infoSteps.setText(Integer.toString(remainingSteps));
        }

        /**
         * Returns the displayed step count.
         *
         * @return current step count
         */
        public int getInfoSteps() {
            return Integer.parseInt(this.infoSteps.getText());
        }

        /**
         * Updates the displayed coin count.
         *
         * @param infoCoins the current number of collected coins
         */
        public void setInfoCoins(int infoCoins) {
            this.infoCoins.setText(Integer.toString(infoCoins));
        }

        /**
         * Returns the displayed coin count.
         *
         * @return current coin count
         */
        public int getInfoCoins() {
            return Integer.parseInt(this.infoCoins.getText());
        }
    }

    // Inner class for custom rendering
    /**
     * Renders the maze board.
     */
    private class GamePanel extends JPanel {
        private Board board;
        private final int TILE_SIZE = 64; // Scale up for visibility

        /**
         * Sets the board rendered by this panel.
         *
         * @param board the board to display
         */
        public void setBoard(Board board) {
            this.board = board;
        }

        /**
         * Draws the maze based on where the player is located.
         * Only the player and the surrounding blocks are visible,
         * including the diagonal ones. Rest of the maze stays black.
         *
         * @param g used to draw the maze
         */
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            if (board == null)
                return;

            int playerRow = -1;
            int playerCol = -1;
            for (int r = 0; r < 6; r++) {
                for (int c = 0; c < 10; c++) {
                    if (board.getCell(r, c) == 6) {
                        playerRow = r;
                        playerCol = c;
                        break;
                    }
                }
                if (playerRow != -1) {
                    break;
                }
            }

            for (int r = 0; r < 6; r++) {
                for (int c = 0; c < 10; c++) {
                    int cell = board.getCell(r, c);
                    boolean visible = Math.abs(r - playerRow) <= 1 && Math.abs(c - playerCol) <= 1;
                    drawTile(g, visible ? cell : -1, c * TILE_SIZE, r * TILE_SIZE);
                }
            }
        }

        private void drawTile(Graphics g, int type, int x, int y) {
            // Placeholder colors until you link the sprite loading logic
            switch (type) {
                case 0 -> g.setColor(Color.LIGHT_GRAY); // Floor
                case 1 -> g.setColor(Color.DARK_GRAY); // Wall
                case 2 -> g.setColor(Color.YELLOW); // Coin
                case 5 -> g.setColor(Color.MAGENTA); // Exit
                case 6 -> g.setColor(Color.BLUE); // Player
                default -> g.setColor(Color.BLACK);
            }
            g.fillRect(x, y, TILE_SIZE, TILE_SIZE);
            if (type != -1) {
                g.setColor(Color.WHITE);
                g.drawRect(x, y, TILE_SIZE, TILE_SIZE); // Grid lines
            }
        }
    }

    /**
     * Starts the maze game.
     *
     * @param args command-line arguments
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MazeGUI().setVisible(true));
    }
}