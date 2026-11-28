Maze Game
CS 3354 - Team 15

About the game:
The goal of this game is to find the exit while collecting coins
along the way. The player moves using the arrow keys and cannot
move through walls. Each coin gives 5 points and each step takes
away 1 point.

Colors in the game:
Blue - Player
Light gray - Floor
Dark gray - Wall
Yellow - Coin
Magenta - Exit
Black - Hidden area

Custom feature: Visibility radius
The player can see their current tile and one block in each
direction including the diagonal ones. All other tiles are hidden
in black. The visible area moves with the player and does not
remember previously explored tiles. This makes the game a little
more challenging since the player cannot see the whole maze.

How to test:
1. From the project folder, compile the Java files:
   javac -d out *.java

2. Run the game:
   java -cp out MazeGUI

3. Choose Game > Open and select level1.csv, level2.csv,
   or level3.csv.

4. Move with the arrow keys. Check if the visible area follows
   the player and the rest of the maze stays black.

5. Move near the edges and corners of the board. Less blocks
   will be visible since there are no tiles outside the board.

6. Try moving into a wall. The player should not move and
   the steps should remain the same.

7. Collect a yellow coin and check if the coin count increases.

8. Reach the exit and check the final score.
   Score = (coins * 5) - steps

9. To start the same level again before winning, choose
   Game > Reset.

Documentation:
The Javadoc folder contains the HTML documentation for the
Java classes. Open javadoc/index.html in a browser to view it.