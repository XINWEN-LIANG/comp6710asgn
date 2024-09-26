package comp1110.ass2;

import java.util.HashMap;

public class FacadeSheet {
    private boolean[][] finiteFacade;
    // A 2D array representing a facade, use boolean to show that if it has been used

    /**
     * Constructor for the FacadeSheet.
     * The element in boolean array defaults to false so the constructor can be empty
     */
    public FacadeSheet() {
        finiteFacade = new boolean[5][3];
    }

    /**
     * Marks a specific position on the facade as used.
     *
     * @param x The x-coordinate of the finiteFacade position.
     * @param y The y-coordinate of the finiteFacade position.
     * @return True if the position was successfully marked as used; false if it was already used.
     */
    public boolean use(int x, int y){
        //用掉了第几行第几个
        //用掉以后打叉

        if (x < 0 || x >= 3 || y < 0 || y >= 5) { // Check the boarder
            return false;
        }

        if (finiteFacade[x][y]) {
            return false;
        }

        finiteFacade[x][y] = true; // Mark the position as used
        return finiteFacade[x][y];
    }

    /**
     * Checks if a specific position on the facade has already been used.
     *
     * @param x The x-coordinate of the finiteFacade position.
     * @param y The y-coordinate of the finiteFacade position.
     * @return True if the position is used
     */
    public boolean isUsed(int x, int y){
        //实际为了useAgain服务
        if (x < 0 || x >= 3 || y < 0 || y >= 5) {
            return false;
        }

        // Return the state of the specified position
        return finiteFacade[x][y];
    }
}