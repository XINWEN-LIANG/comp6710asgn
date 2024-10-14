package comp1110.ass2;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import comp1110.ass2.util.Tuple;

public enum FacadeShape {
    BLOCK_1(new byte[][] { { 1 } }),
    BLOCK_2(new byte[][] { { 1, 1 },
                           { 1, 1 } }),

    I_2(new byte[][] { { 1 },
                       { 1 } }),
    I_3(new byte[][] { { 1 },
                       { 1 },
                       { 1 } }),
    I_4(new byte[][] { { 1 },
                       { 1 },
                       { 1 },
                       { 1 } }),
    I_5_H(new byte[][] { { 1, 1, 1, 1, 1 } }),

    L_3_L(new byte[][] { { 0, 1 },
                         { 1, 1 } }),
    L_4_L(new byte[][] { { 0, 1 },
                         { 0, 1 },
                         { 1, 1 } }),
    L_4_R(new byte[][] { { 1, 0 },
                         { 1, 0 },
                         { 1, 1 } }),

    T_4_H_L(new byte[][] { { 0, 1 },
                           { 1, 1 },
                           { 0, 1 } }),
    T_4_H_R(new byte[][] { { 1, 0 },
                           { 1, 1 },
                           { 1, 0 } }),
    T_5_U(new byte[][] { { 0, 1, 0 },
                         { 0, 1, 0 },
                         { 1, 1, 1 } }),

    Z_4_A(new byte[][] { { 0, 1 },
                         { 1, 1 },
                         { 0, 1 } }),
    Z_4_B(new byte[][] { { 1, 0 },
                         { 1, 1 },
                         { 1, 0 } }),
    Z_5(new byte[][] { { 0, 0, 1 }, 
                       { 1, 1, 1 }, 
                       { 1, 0, 0 } }),

    P_5(new byte[][] { { 0, 1, 1 }, 
                       { 1, 1, 1 } }),

    CROSS_5(new byte[][] { { 0, 1, 0 }, 
                           { 1, 1, 1 }, 
                           { 0, 1, 0 } });

    private byte[][] rawShape;
    private int width;
    private int height;
    private int blockCount;

    private ArrayList<Tuple<Integer, Integer>> bakedShape = new ArrayList<>();

    private FacadeShape(byte[][] shape) {
        this.rawShape = shape;
        this.bakeShape();
    }

    private void bakeShape() {
        this.height = this.rawShape.length;
        this.width = 0;
        for (byte[] row : rawShape)
            if (this.width < row.length)
                this.width = row.length;

        for (int index = 0; index < this.rawShape.length; index++) {
            int y = this.height - index - 1;
            if (this.width < this.rawShape[index].length)
                this.width = this.rawShape[index].length;
            for (int x = 0; x < this.rawShape[index].length; x++)
                if (this.rawShape[index][x] > 0) {
                    this.blockCount += 1;
                    this.bakedShape.add(Tuple.of(x, y));
                }
        }
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public int getBlockCount() {
        return blockCount;
    }

    public List<Tuple<Integer, Integer>> getBakedShape() {
        return this.bakedShape.stream().collect(Collectors.toUnmodifiableList());
    }
}
