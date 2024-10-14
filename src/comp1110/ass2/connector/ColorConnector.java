package comp1110.ass2.connector;

import comp1110.ass2.Dice;
import comp1110.ass2.gui.Colour;

public class ColorConnector {
    private static final BiMap<Dice.GameColor, Colour> COLOR_BI_MAP = initializeColorMap();

    private static BiMap<Dice.GameColor, Colour> initializeColorMap(){
        BiMap<Dice.GameColor, Colour> map = new BiMap<>();

        map.put(Dice.Color.RED, Colour.RED);
        map.put(Dice.Color.BLUE, Colour.BLUE);
        map.put(Dice.Color.PURPLE, Colour.PURPLE);
        map.put(Dice.Color.GREEN, Colour.GREEN);
        map.put(Dice.Color.YELLOW, Colour.YELLOW);
        map.put(Dice.Color.WHITE, Colour.WHITE);

        return map;
    }

    public static Dice.GameColor UI2DiceColor(Colour colour){
        return COLOR_BI_MAP.getKey(colour);
    }

    public static Colour Dice2UIColor(Dice.GameColor color){
        return COLOR_BI_MAP.get(color);
    }
}
