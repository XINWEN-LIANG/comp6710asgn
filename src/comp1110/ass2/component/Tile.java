package comp1110.ass2.component;

import comp1110.ass2.gui.Colour;

import java.util.Arrays;

public enum Tile {
    R2("R2", Colour.RED, new int[][]{{1}, {1}}),
    R3("R3", Colour.RED, new int[][]{{0, 1}, {1, 1}}),
    R4a("R4a", Colour.RED, new int[][]{{1, 1}, {1, 1}}, 0, 0),
    R4b("R4b", Colour.RED, new int[][]{{1, 1}, {1, 1}}, 0, 1),
    R5("R5", Colour.RED, new int[][]{{0, 1, 1}, {1, 1, 1}}, 0, 2),
    B2("B2", Colour.BLUE, new int[][]{{1}, {1}}),
    B3("B3", Colour.BLUE, new int[][]{{0, 1}, {1, 1}}),
    B4L("B4L", Colour.BLUE, new int[][]{{0, 1}, {0, 1}, {1, 1}}, 1, 0),
    B4R("B4R", Colour.BLUE, new int[][]{{1, 0}, {1, 0}, {1, 1}}, 1, 1),
    B5("B5", Colour.BLUE, new int[][]{{0, 1, 0}, {0, 1, 0}, {1, 1, 1}}, 1, 2),
    P2("P2", Colour.PURPLE, new int[][]{{1}, {1}}),
    P3("P3", Colour.PURPLE, new int[][]{{1}, {1}, {1}}),
    P4a("P4a", Colour.PURPLE, new int[][]{{1}, {1}, {1}, {1}}, 2, 0),
    P4b("P4b", Colour.PURPLE, new int[][]{{1}, {1}, {1}, {1}}, 2, 1),
    P5("P5", Colour.PURPLE, new int[][]{{1, 1, 1, 1, 1}}, 2, 2),
    G2("G2", Colour.GREEN, new int[][]{{1}, {1}}),
    G3("G3", Colour.GREEN, new int[][]{{1}, {1}, {1}}),
    G4L("G4L", Colour.GREEN, new int[][]{{0, 1}, {1, 1}, {0, 1}}, 3, 0),
    G4R("G4R", Colour.GREEN, new int[][]{{1, 0}, {1, 1}, {1, 0}}, 3, 1),
    G5("G5", Colour.GREEN, new int[][]{{0, 1, 0}, {1, 1, 1}, {0, 1, 0}}, 3, 2),
    Y2("Y2", Colour.YELLOW, new int[][]{{1}, {1}}),
    Y3("Y3", Colour.YELLOW, new int[][]{{0, 1}, {1, 1}}),
    Y4L("Y4L", Colour.YELLOW, new int[][]{{0, 1}, {1, 1}, {1, 0}}, 4, 0),
    Y4R("Y4R", Colour.YELLOW, new int[][]{{1, 0}, {1, 1}, {0, 1}}, 4, 1),
    Y5("Y5", Colour.YELLOW, new int[][]{{0, 0, 1}, {1, 1, 1}, {1, 0, 0}}, 4, 2);


    public final String name; // Name of the tile, represents a specific tile
    public final Colour color; // Color of the tile
    private final int[][] shape; // 2D array representing the shape of the tile

    private final Integer x; // The x-coordinate on facade sheet
    private final Integer y; // The y-coordinate on facade sheet

    /**
     * Constructor to create a Tile with a name and shape.
     *
     * @param name  The name of the tile.
     * @param color The color of the tile
     * @param shape A 2D array representing the shape of the tile.
     */
    Tile(String name, Colour color, int[][] shape) {
        this.name = name;
        this.color = color;
        this.shape = shape;
        this.x = null;
        this.y = null;
    }

    /**
     * Constructor to create a Facade with a name, shape, and optional placement coordinates.
     * x and y coordinate particularly indicates the position on finite facade sheet
     *
     * @param name  The name of the facade.
     * @param color The color of the tile
     * @param shape A 2D array representing the shape of the facade.
     * @param x     The x-coordinate on facade sheet
     * @param y     The x-coordinate on facade sheet
     */
    Tile(String name, Colour color, int[][] shape, Integer x, Integer y) {
        this.name = name;
        this.color = color;
        this.shape = shape;
        this.x = x;
        this.y = y;
    }

    public Colour getColor() {
        return color;
    }

    public int getX() {
        return this.x;
    }

    public int getY() {
        return this.y;
    }

    /**
     * Get the current shape of the facade.
     *
     * @return a copy of the 2D array representing the facade's shape.
     */
    public int[][] getShape() {
        int[][] copy = new int[shape.length][];
        for (int i = 0; i < shape.length; i++) {
            copy[i] = Arrays.copyOf(shape[i], shape[i].length);
        }
        return copy;
    }

    /**
     * Rotates the facade clockwise by 90 degrees.
     *
     * @return
     */
    public int[][] rotate(int[][] shape) {
        //TODO: D2C stage
        int rows = shape.length;
        int cols = shape[0].length;
        int[][] rotatedShape = new int[cols][rows];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                rotatedShape[j][rows - 1 - i] = shape[i][j];
            }
        }
        return rotatedShape;
    }

    /**
     * Rotates the facade multiple times based on the input.
     *
     * @param times the number of 90-degree clockwise rotations to apply.
     */
    public int[][] rotateTimes(int times) {
        int[][] currentShape = getShape();
        for (int i = 0; i < times % 4; i++) {
            currentShape = rotate(currentShape);
        }
        return currentShape;
    }

    public static void main(String[] args) {
        Tile tile = Tile.B5;


        for (int i = 0; i < tile.getShape().length; i++) {
            for (int j = 0; j < tile.getShape()[i].length; j++) {
                System.out.print(tile.getShape()[i][j] + " ");
            }
            System.out.println();  // 换行
        }


        System.out.println("Original shape of tile:");
        for (int[] row : tile.getShape()) {
            System.out.println(Arrays.toString(row));
        }

        tile.rotateTimes(2);

        System.out.println("Shape of tile after rotating:");
        for (int[] row : tile.getShape()) {
            System.out.println(Arrays.toString(row));
        }
    }
}