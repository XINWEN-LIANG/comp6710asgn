package comp1110.ass2.component;

import java.util.Random;

public class Dice {
    private boolean initialized = false; // If the dice color has been set or initialized
    private GameColor color = GameColor.WHITE; // Store the color of the dice, default is WHITE.

    public Dice() {
        // No initialization required in the default constructor
    }

    /**
     * Get the current color of the dice
     * @return The current color of the dice
     */
    public GameColor getColor() {
        // if (!this.initialized)
        // throw new IllegalStateException("Color has not been set yet.");
        return color;
    }

    /**
     * Set the color of the dice to a specified value
     * @param color The color to set for the dice
     */
    public void setColor(GameColor color) {
        this.color = color;
    }

    /**
     * Randomly color of the dice
     * @param randomizer A Random instance used to determine the dice color
     * @return The randomly assigned color of the dice
     */
    public GameColor randomColor(Random randomizer) {
        int colorCount = GameColor.values().length - 1;
        this.color = GameColor.values()[randomizer.nextInt(colorCount)];
        return this.color;
    }
}
