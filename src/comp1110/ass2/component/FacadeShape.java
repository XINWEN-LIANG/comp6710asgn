package comp1110.ass2.component;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import comp1110.ass2.util.Tuple;

public enum FacadeShape {
    // Different shapes of facade tiles
    // Square
    BLOCK_1(new byte[][] { { 1 } }),
    BLOCK_2(new byte[][] { { 1, 1 },
                           { 1, 1 } }),
    // "I" shape
    I_2(new byte[][] { { 1 },
                       { 1 } }),
    I_3(new byte[][] { { 1 },
                       { 1 },
                       { 1 } }),
    I_4(new byte[][] { { 1 },
                       { 1 },
                       { 1 },
                       { 1 } }),
    // Horizontal "I" shape
    I_5_H(new byte[][] { { 1, 1, 1, 1, 1 } }),
    // "L" shape
    L_3_L(new byte[][] { { 0, 1 },
                         { 1, 1 } }),
    L_4_L(new byte[][] { { 0, 1 },
                         { 0, 1 },
                         { 1, 1 } }),
    L_4_R(new byte[][] { { 1, 0 },
                         { 1, 0 },
                         { 1, 1 } }),
    // "T" shape
    T_4_H_L(new byte[][] { { 0, 1 },
                           { 1, 1 },
                           { 0, 1 } }),
    T_4_H_R(new byte[][] { { 1, 0 },
                           { 1, 1 },
                           { 1, 0 } }),
    T_5_U(new byte[][] { { 0, 1, 0 },
                         { 0, 1, 0 },
                         { 1, 1, 1 } }),
    // "Z" shape
    Z_4_A(new byte[][] { { 0, 1 },
                         { 1, 1 },
                         { 1, 0 } }),
    Z_4_B(new byte[][] { { 1, 0 },
                         { 1, 1 },
                         { 0, 1 } }),
    Z_5(new byte[][] { { 0, 0, 1 }, 
                       { 1, 1, 1 }, 
                       { 1, 0, 0 } }),
    // "P" shape
    P_5(new byte[][] { { 0, 1, 1 }, 
                       { 1, 1, 1 } }),
    // Cross shape
    CROSS_5(new byte[][] { { 0, 1, 0 }, 
                           { 1, 1, 1 }, 
                           { 0, 1, 0 } });

    private byte[][] rawShape; // 2D array representing the shape of the facade
    private int width;
    private int height;
    private int blockCount; // Total number of blocks in the shape

    private ArrayList<Tuple<Integer, Integer>> bakedShape = new ArrayList<>();

    private FacadeShape(byte[][] shape) {
        this.rawShape = shape;
        this.bakeShape();
    }

    /**
     * Generate (x, y) coordinates for each block by the shape
     */
    private void bakeShape() {
        this.height = this.rawShape.length;
        this.width = 0;
        // Find the width of the shape based on the longest row
        for (byte[] row : rawShape)
            if (this.width < row.length)
                this.width = row.length;

        // Calculate the positions of blocks and count total blocks
        for (int index = 0; index < this.rawShape.length; index++) {
            int y = this.height - index - 1; // Calculate y-coordinate from bottom to top
            if (this.width < this.rawShape[index].length)
                this.width = this.rawShape[index].length;
            for (int x = 0; x < this.rawShape[index].length; x++)
                if (this.rawShape[index][x] > 0) {
                    this.blockCount += 1; // Count the block
                    this.bakedShape.add(Tuple.of(x, y)); // Store the (x, y) position of the block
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

    // Getter for the positions of blocks in the shape as an unmodifiable list
    public List<Tuple<Integer, Integer>> getBakedShape() {
        return this.bakedShape.stream().collect(Collectors.toUnmodifiableList());
    }
}
