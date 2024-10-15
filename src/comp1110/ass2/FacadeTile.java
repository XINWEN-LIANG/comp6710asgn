package comp1110.ass2;

import java.util.List;

import comp1110.ass2.util.Tuple;

public class FacadeTile {
    public static final FacadeTile R2 = new FacadeTile("R2", FacadeShape.I_2, GameColor.RED);
    public static final FacadeTile R3 = new FacadeTile("R3", FacadeShape.L_3_L, GameColor.RED);
    public static final FacadeTile R4 = new FacadeTile("R4", FacadeShape.BLOCK_2, GameColor.RED); // x2
    public static final FacadeTile R5 = new FacadeTile("R5", FacadeShape.P_5, GameColor.RED);

    public static final FacadeTile B2 = new FacadeTile("B2", FacadeShape.I_2, GameColor.BLUE);
    public static final FacadeTile B3 = new FacadeTile("B3", FacadeShape.L_3_L, GameColor.BLUE);
    public static final FacadeTile B4L = new FacadeTile("B4L", FacadeShape.L_4_L, GameColor.BLUE);
    public static final FacadeTile B4R = new FacadeTile("B4R", FacadeShape.L_4_R, GameColor.BLUE);
    public static final FacadeTile B5 = new FacadeTile("B5", FacadeShape.T_5_U, GameColor.BLUE);

    public static final FacadeTile P2 = new FacadeTile("P2", FacadeShape.I_2, GameColor.PURPLE);
    public static final FacadeTile P3 = new FacadeTile("P3", FacadeShape.I_3, GameColor.PURPLE);
    public static final FacadeTile P4 = new FacadeTile("P4", FacadeShape.I_4, GameColor.PURPLE); // x2
    public static final FacadeTile P5 = new FacadeTile("P5", FacadeShape.I_5_H, GameColor.PURPLE);

    public static final FacadeTile G2 = new FacadeTile("G2", FacadeShape.I_2, GameColor.GREEN);
    public static final FacadeTile G3 = new FacadeTile("G3", FacadeShape.I_3, GameColor.GREEN);
    public static final FacadeTile G4L = new FacadeTile("G4L", FacadeShape.T_4_H_L, GameColor.GREEN);
    public static final FacadeTile G4R = new FacadeTile("G4R", FacadeShape.T_4_H_R, GameColor.GREEN);
    public static final FacadeTile G5 = new FacadeTile("G5", FacadeShape.CROSS_5, GameColor.GREEN);

    public static final FacadeTile Y2 = new FacadeTile("Y2", FacadeShape.I_2, GameColor.YELLOW);
    public static final FacadeTile Y3 = new FacadeTile("Y3", FacadeShape.L_3_L, GameColor.YELLOW);
    public static final FacadeTile Y4L = new FacadeTile("Y4L", FacadeShape.Z_4_A, GameColor.YELLOW);
    public static final FacadeTile Y4R = new FacadeTile("Y4R", FacadeShape.Z_4_B, GameColor.YELLOW);
    public static final FacadeTile Y5 = new FacadeTile("Y5", FacadeShape.Z_5, GameColor.YELLOW);

    public static final FacadeTile S1X = new FacadeTile("S1X", FacadeShape.BLOCK_1, GameColor.WHITE); // [X] fixed
    public static final FacadeTile S1O = new FacadeTile("S1O", FacadeShape.BLOCK_1, GameColor.WHITE); // [O] fixed - bonus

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

    public GameColor getColor(){
        return this.color;
    }

    @Override
    public boolean equals(Object obj) {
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
