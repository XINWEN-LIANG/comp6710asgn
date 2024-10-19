package comp1110.ass2.component;

import java.util.Random;

public enum GameColor {
    RED,
    BLUE,
    PURPLE,
    GREEN,
    YELLOW,
    WHITE,
    GRAY;

    private static final Random RANDOM = new Random();

    public static GameColor randomColorNoWhite() {
        int colorCount = GameColor.values().length;
        return GameColor.values()[RANDOM.nextInt(colorCount - 2)];
    }
}