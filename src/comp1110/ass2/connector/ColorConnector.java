package comp1110.ass2.connector;

import comp1110.ass2.component.GameColor;
import comp1110.ass2.gui.Colour;
import comp1110.ass2.util.BiMap;

public class ColorConnector {
    private static final BiMap<GameColor, Colour> COLOR_BI_MAP = initializeColorMap();

    private static BiMap<GameColor, Colour> initializeColorMap(){
        BiMap<GameColor, Colour> map = new BiMap<>();

        map.put(GameColor.RED, Colour.RED);
        map.put(GameColor.BLUE, Colour.BLUE);
        map.put(GameColor.PURPLE, Colour.PURPLE);
        map.put(GameColor.GREEN, Colour.GREEN);
        map.put(GameColor.YELLOW, Colour.YELLOW);
        map.put(GameColor.WHITE, Colour.WHITE);
        map.put(GameColor.GRAY, Colour.GRAY);

        return map;
    }

    public static GameColor ui2GameColor(Colour colour){
        return COLOR_BI_MAP.getKey(colour);
    }

    public static Colour game2UIColor(GameColor color){
        return COLOR_BI_MAP.get(color);
    }
}
