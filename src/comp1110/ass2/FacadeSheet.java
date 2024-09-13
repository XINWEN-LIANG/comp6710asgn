package comp1110.ass2;

import java.util.HashMap;

public class FacadeSheet {
    private boolean[][] finiteFacade = new boolean[5][3];
    // A 2D array representing a facade, use boolean to show that if it has been used

    /**
     * Marks a specific position on the facade as used.
     *
     * @param x The x-coordinate of the finiteFacade position.
     * @param y The y-coordinate of the finiteFacade position.
     * @return True if the position was successfully marked as used; false if it was already used.
     */
    public boolean use(int x, int y){
        //用掉了第几行第几个
        //用掉以后打叉z
        return false;
    }

    /**
     * Checks if a specific position on the facade has already been used.
     *
     * @param x The x-coordinate of the finiteFacade position.
     * @param y The y-coordinate of the finiteFacade position.
     * @return True if the position has been used; false otherwise.
     */
    public boolean isUsed(int x, int y){
        //实际为了useAgain服务
        return true;
    }
}
