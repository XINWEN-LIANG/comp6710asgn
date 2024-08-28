package comp1110.ass2;

public enum Facade {
        R2("R2", new int[][]{{1}, {1}}),
        R3("R3", new int[][]{{0, 1}, {1, 1}}),
        R4a("R4a", new int[][]{{1, 1}, {1, 1}}),
        R4b("R4a", new int[][]{{1, 1}, {1, 1}}),
        R5("R5", new int[][]{{0, 1, 1}, {1, 1, 1}});
        //Other facade


        public final String name;
        private int[][] shape;

        private int x;
        private int y;

        Facade(String name, int[][] shape) {
            this.name = name;
            this.shape = shape;
        }

        Facade(String name, int[][] shape, int x, int y) {
            this(name, shape);
            this.x = x;
            this.y = y;
        }

        public int[][] getShape() {
            return shape;
        }

        /**
         * Flip the facade from left to right
         */
        public void flip() {
            int rows = shape.length;
            int cols = shape[0].length;
            if (rows == 1 || cols == 1) {
                return;
            }
            int[][] flippedShape = new int[rows][cols];

            for (int i = 0; i < rows; i++) {
                for (int j = 0; j < cols; j++) {
                    flippedShape[i][cols - 1 - j] = shape[i][j];
                }
            }

            this.shape = flippedShape;
        }

        /**
         * Rotate the facade in clockwise once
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
         * Rotate for multiple times
         *
         * @param times
         */
        public void rotateTimes(int times) {
            for (int i = 0; i < times % 4; i++) {
                rotate();
            }
        }
    }