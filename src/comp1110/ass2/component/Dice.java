package comp1110.ass2.component;

import java.util.Random;

public class Dice {
    private boolean initialized = false;
    private GameColor color = GameColor.WHITE;

    public Dice() {
    }

    public GameColor getColor() {
        // if (!this.initialized)
        // throw new IllegalStateException("Color has not been set yet.");
        return color;
    }

    public void setColor(GameColor color) {
        this.color = color;
    }

    public GameColor randomColor(Random randomizer) {
        int colorCount = GameColor.values().length;
        this.color = GameColor.values()[randomizer.nextInt(colorCount)];
        return this.color;
    }
}
