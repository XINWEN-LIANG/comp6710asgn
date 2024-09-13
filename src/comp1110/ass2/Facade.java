package comp1110.ass2;

public enum Facade {
    R2("R2", new int[][]{{1}, {1}}),
    R3("R3", new int[][]{{0, 1}, {1, 1}}),
    R4a("R4a", new int[][]{{1, 1}, {1, 1}}, 0, 0),
    R4b("R4a", new int[][]{{1, 1}, {1, 1}}, 0, 1),
    R5("R5", new int[][]{{0, 1, 1}, {1, 1, 1}}, 0, 2);
    //Other facade


    public final String name; // Name of the facade, represents a specific facade
    private int[][] shape; // 2D array representing the shape of the facade

    private int x; // The x-coordinate on facade sheet
    private int y; // The y-coordinate on facade sheet

    /**
     * Constructor to create a Facade with a name and shape.
     *
     * @param name  The name of the facade.
     * @param shape A 2D array representing the shape of the facade.
     */
    Facade(String name, int[][] shape) {
        this.name = name;
        this.shape = shape;
    }

    /**
     * Constructor to create a Facade with a name, shape, and optional placement coordinates.
     * x and y coordinate particularly indicates the position on finite facade sheet
     *
     * @param name  The name of the facade.
     * @param shape A 2D array representing the shape of the facade.
     * @param x     The x-coordinate on facade sheet
     * @param y     The x-coordinate on facade sheet
     */
    Facade(String name, int[][] shape, int x, int y) {
        this(name, shape);
        this.x = x;
        this.y = y;
    }

    /**
     * Get the current shape of the facade.
     *
     * @return a copy of the 2D array representing the facade's shape.
     */
    public int[][] getShape() {
        return shape;
    }

//    /**
//     * Flips the facade horizontally.
//     */
//    public void flip() {
//        int rows = shape.length;
//        int cols = shape[0].length;
//        if (rows == 1 || cols == 1) {
//            return;
//        }
//        int[][] flippedShape = new int[rows][cols];
//
//        for (int i = 0; i < rows; i++) {
//            for (int j = 0; j < cols; j++) {
//                flippedShape[i][cols - 1 - j] = shape[i][j];
//            }
//        }
//
//        this.shape = flippedShape;
//    }

    /**
     * Rotates the facade clockwise by 90 degrees.
     */
    public void rotate() {
        int rows = shape.length;
        int cols = shape[0].length;
        int[][] rotatedShape = new int[cols][rows];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                rotatedShape[j][rows - 1 - i] = shape[i][j];
            }
        }

        this.shape = rotatedShape;
    }

    /**
     * Rotates the facade multiple times based on the input.
     *
     * @param times the number of 90-degree clockwise rotations to apply.
     */
    public void rotateTimes(int times) {
        for (int i = 0; i < times % 4; i++) {
            rotate();
        }
    }
}