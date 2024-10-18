package comp1110.ass2.connector;

import comp1110.ass2.component.FacadeTile;
import comp1110.ass2.util.BiMap;

public class TileConnector {
    private static final BiMap<FacadeTile, String> TILE_BI_MAP = initializeTileMap();

    private static BiMap<FacadeTile, String> initializeTileMap() {
        BiMap<FacadeTile, String> map = new BiMap<>();

        map.put(FacadeTile.R2, "R2");
        map.put(FacadeTile.R3, "R3");
        map.put(FacadeTile.R4, "R4");
        map.put(FacadeTile.R5, "R5");
        
        map.put(FacadeTile.B2, "B2");
        map.put(FacadeTile.B3, "B3");
        map.put(FacadeTile.B4L, "B4L");
        map.put(FacadeTile.B4R, "B4R");
        map.put(FacadeTile.B5, "B5");

        map.put(FacadeTile.P2, "P2");
        map.put(FacadeTile.P3, "P3");
        map.put(FacadeTile.P4, "P4");
        map.put(FacadeTile.P5, "P5");

        map.put(FacadeTile.G2, "G2");
        map.put(FacadeTile.G3, "G3");
        map.put(FacadeTile.G4L, "G4L");
        map.put(FacadeTile.G4R, "G4R");
        map.put(FacadeTile.G5, "G5");

        map.put(FacadeTile.Y2, "Y2");
        map.put(FacadeTile.Y3, "Y3");
        map.put(FacadeTile.Y4L, "Y4L");
        map.put(FacadeTile.Y4R, "Y4R");
        map.put(FacadeTile.Y5, "Y5");

        map.put(FacadeTile.S1O, "S1O");
        map.put(FacadeTile.S1X, "S1X");

        return map;
    }

    public static FacadeTile ui2InternalTile(String tileName) {
        return TILE_BI_MAP.getKey(tileName);
    }

    public static String internal2UITile(FacadeTile tile) {
        return TILE_BI_MAP.get(tile);
    }
}
