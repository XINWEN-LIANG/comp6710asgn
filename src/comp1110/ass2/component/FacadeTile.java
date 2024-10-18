package comp1110.ass2.component;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import comp1110.ass2.util.Tuple;

/**
 * Represents a facade tile, including its unique identifier, shape, and color
 * Manages all available facade tiles and provides access to their properties
 */
public class FacadeTile {
    public static final Map<String, FacadeTile> REGISTRY = new HashMap<>();

    public static FacadeTile register(String identifier, FacadeShape shape, GameColor color) {
        FacadeTile tile = new FacadeTile(identifier, shape, color);
        FacadeTile.REGISTRY.put(tile.getId(), tile);
        return tile;
    }

    public static final FacadeTile R2 = FacadeTile.register("R2", FacadeShape.I_2, GameColor.RED);
    public static final FacadeTile R3 = FacadeTile.register("R3", FacadeShape.L_3_L, GameColor.RED);
    public static final FacadeTile R4 = FacadeTile.register("R4", FacadeShape.BLOCK_2, GameColor.RED); // x2
    public static final FacadeTile R5 = FacadeTile.register("R5", FacadeShape.P_5, GameColor.RED);

    public static final FacadeTile B2 = FacadeTile.register("B2", FacadeShape.I_2, GameColor.BLUE);
    public static final FacadeTile B3 = FacadeTile.register("B3", FacadeShape.L_3_L, GameColor.BLUE);
    public static final FacadeTile B4L = FacadeTile.register("B4L", FacadeShape.L_4_L, GameColor.BLUE);
    public static final FacadeTile B4R = FacadeTile.register("B4R", FacadeShape.L_4_R, GameColor.BLUE);
    public static final FacadeTile B5 = FacadeTile.register("B5", FacadeShape.T_5_U, GameColor.BLUE);

    public static final FacadeTile P2 = FacadeTile.register("P2", FacadeShape.I_2, GameColor.PURPLE);
    public static final FacadeTile P3 = FacadeTile.register("P3", FacadeShape.I_3, GameColor.PURPLE);
    public static final FacadeTile P4 = FacadeTile.register("P4", FacadeShape.I_4, GameColor.PURPLE); // x2
    public static final FacadeTile P5 = FacadeTile.register("P5", FacadeShape.I_5_H, GameColor.PURPLE);

    public static final FacadeTile G2 = FacadeTile.register("G2", FacadeShape.I_2, GameColor.GREEN);
    public static final FacadeTile G3 = FacadeTile.register("G3", FacadeShape.I_3, GameColor.GREEN);
    public static final FacadeTile G4L = FacadeTile.register("G4L", FacadeShape.T_4_H_L, GameColor.GREEN);
    public static final FacadeTile G4R = FacadeTile.register("G4R", FacadeShape.T_4_H_R, GameColor.GREEN);
    public static final FacadeTile G5 = FacadeTile.register("G5", FacadeShape.CROSS_5, GameColor.GREEN);

    public static final FacadeTile Y2 = FacadeTile.register("Y2", FacadeShape.I_2, GameColor.YELLOW);
    public static final FacadeTile Y3 = FacadeTile.register("Y3", FacadeShape.L_3_L, GameColor.YELLOW);
    public static final FacadeTile Y4L = FacadeTile.register("Y4L", FacadeShape.Z_4_A, GameColor.YELLOW);
    public static final FacadeTile Y4R = FacadeTile.register("Y4R", FacadeShape.Z_4_B, GameColor.YELLOW);
    public static final FacadeTile Y5 = FacadeTile.register("Y5", FacadeShape.Z_5, GameColor.YELLOW);

    public static final FacadeTile S1X = FacadeTile.register("S1X", FacadeShape.BLOCK_1, GameColor.WHITE);
    // [X] fixed
    public static final FacadeTile S1O = FacadeTile.register("S1O", FacadeShape.BLOCK_1, GameColor.WHITE);
    // [O] fixed-bonus

    String id;
    FacadeShape shape;
    GameColor color;

    public FacadeTile(String identifier, FacadeShape shape, GameColor color) {
        this.id = identifier;
        this.shape = shape;
        this.color = color;
    }

    public String getId() {
        return this.id;
    }

    public int getWidth() {
        return this.shape.getWidth();
    }

    public int getHeight() {
        return this.shape.getHeight();
    }

    public int getBlockCount() {
        return this.shape.getBlockCount();
    }

    public List<Tuple<Integer, Integer>> getBakedShape() {
        return this.shape.getBakedShape();
    }

    public GameColor getColor() {
        return this.color;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof FacadeTile))
            return false;
        return obj.hashCode() == this.hashCode();
    }

    @Override
    public int hashCode() {
        return this.id.hashCode();
    }

    @Override
    public String toString() {
        return this.id;
    }
}
