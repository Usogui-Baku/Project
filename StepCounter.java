/**
 * Keeps track of how many steps the player has taken.
 */
public class StepCounter {
    private int steps;

    /**
     * Gets the current number of steps.
     *
     * @return total steps taken
     */
    public int getSteps() {
        return steps;
    }

    /**
     * Adds one to the step count.
     */
    public void increaseSteps() {
        steps++;
    }

    /**
     * Resets the number of steps back to 0.
     */
    public void resetSteps() {
        steps = 0;
    }

    /**
     * Creates a new step counter starting from 0.
     */
    public StepCounter() {
        steps = 0;
    }
}
