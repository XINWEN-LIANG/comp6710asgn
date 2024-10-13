package comp1110.ass2;

import comp1110.ass2.gui.Colour;

import java.util.ArrayList;
import java.util.List;

public class Player {
    int playerNumber;
    int score;
    PlayerSheet playerSheet;
    DiceRolls diceResult;

    public Player(int playerNumber, PlayerSheet playerSheet, DiceRolls diceResult) {
        this.playerNumber = playerNumber;
        this.playerSheet = playerSheet;
        this.diceResult = new DiceRolls();
        this.score = 0;
    }

    public int getPlayerNumber() {
        return playerNumber;
    }

    public int getScore() {
        return score;
    }

    public PlayerSheet getPlayerSheet() {
        return playerSheet;
    }

    /**
     * Choose a tile based on the dice roll results.
     * Phase 1 of the turn: Selects a tile using the given dice results.
     *
     * @return Returns true if a tile was successfully chosen, false otherwise.
     */
    public boolean chooseTile(Tile tile, FacadeSheet facadeSheet ) {
        //Analyze the color of the tile
        Colour colour = tile.getColor();

        //The number of that colored dice required to get the tile
        int requiredAmount = tile.name.charAt(1) - '0';

        //Check if the tile is in finite use area and has already been used
        boolean isFinite = requiredAmount > 3;
        if (isFinite && facadeSheet.isUsed(tile.getX(), tile.getY())) {
            return false;
        }

        //Check if the current player has a sufficient number of dice
        if (diceResult.checkAmount(colour, requiredAmount)) {

            //Check if the tile is in finite use area, mark that position
            if (isFinite) {
                facadeSheet.use(tile.getX(), tile.getY());
            }
            return true;
        }
        return false;
    }

//    public List<String> getAvailableTiles(FacadeSheet facadeSheet) {
//        List<String> availableTiles = new ArrayList<>();
//        for (Tile tile : Tile.values()) {
//            // 获取 Tile 的颜色
//            Colour colour = tile.getColor();
//
//            // 确定所需的骰子数量
//            int requiredAmount = tile.name.charAt(1) - '0';
//
//            // 检查该 Tile 是否在有限使用区域，并且是否已被使用
//            boolean isFinite = requiredAmount > 3;
//            if (isFinite && facadeSheet.isUsed(tile.getX(), tile.getY())) {
//                continue; // 该 Tile 已被使用，无法再选择
//            }
//
//            // 检查当前玩家是否有足够数量的骰子
//            if (diceResult.checkAmount(colour, requiredAmount)) {
//                availableTiles.add(tile.name);
//            }
//        }
//        return availableTiles;
//    }

    /**
     * Draw the selected tile on the player sheet.
     * Phase 2 of the turn: Draws the tile onto the building.
     *
     * @return Returns true if the tile was successfully drawn, false otherwise.
     */
    public boolean draw(Tile tile, int x, int y, int rotateTimes, PlayerSheet playerSheet) {
        // 回合阶段2 绘制tile
        // TODO: D2C-2
        //根据放置的方块旋转，先转再放，以最左下角的点坐标印上去

        // Rotate first and get rotated shape
//        tile.rotateTimes(rotateTimes);
        int[][] shape = tile.rotateTimes(rotateTimes);
        // Get the height and width of tile and building
        int shapeHeight = shape.length;
        int shapeWidth = shape[0].length;
        char[][] building = playerSheet.getBuilding();
        int buildingHeight = building.length;
        int buildingWidth = building[0].length;

        // Check if out of boarder
        if (x < 0 || y < 0
                || x + shapeHeight > buildingHeight
                || y + shapeWidth > buildingWidth) {
            return false;
        }

        boolean support = false;
        // Iterate all grid in the selected tile
        for (int i = 0; i < shapeHeight; i++) {
            for (int j = 0; j < shapeWidth; j++) {
                if (shape[i][j] == 1) { // Only check if the grid has occupied
                    int placeRow = y + i;
                    int placeCol = x + j;

                    // Check of overlapping
                    if (building[placeRow][placeCol] != ' ') {
                        return false;
                    }

                    // Check if the grid has support
                    if (placeRow == 0 || building[placeRow - 1][placeCol] != ' ') {
                        support = true; // At least one has support
                    }
                }
            }
        }

        // If no grid has support, invalid draw
        if (!support) {
            return false;
        }

        // Go through all check, draw the tile on the building
        for (int i = 0; i < shapeHeight; i++) {
            for (int j = 0; j < shapeWidth; j++) {
                if (shape[i][j] == 1) {
                    int boardRow = y + i;
                    int boardCol = x + j;
                    building[boardRow][boardCol] = 'X'; // No need to consider the char at this stage so use 'X'
                }
            }
        }
        return true;
    }

    /**
     * Choose a dice of a specific color to gain additional abilities.
     * Phase 3 of the turn: Other players may choose a dice to enhance their abilities.
     *
     * @param color The color of the dice to choose.
     * @return Returns true if the dice was successfully chosen, false otherwise.
     */
    public boolean chooseDice(char color) {
        // 回合阶段3 其他玩家选择dice增加ability
        return false;
    }

    /**
     * Ability: Bonus
     * The player can use this bonus to temporarily add a specific color dice without modifying the actual dice result.
     * This ability can only be used twice per turn.
     *
     * @param color The color of the virtual dice to add.
     * @param useTimes The number of times the bonus has been used in the current turn.
     * @return True if the bonus was successfully activated, false if the maximum number of uses (2) has been reached.
     */
    public void activateBonus(Colour color, int useTimes) {
    }

    /**
     * Ability: Use Again
     * Allows the player to reuse a tile that has already been marked on their tile block.
     * This can be drawn again in their building.
     *
     * @param tile The tile that the player wishes to use again.
     * @param playerSheet The player's sheet where the tile will be drawn.
     * @param x The x-coordinate on the player sheet where the tile will be placed.
     * @param y The y-coordinate on the player sheet where the tile will be placed.
     * @param rotateTimes The number of 90-degree rotations to apply before placing the tile.
     */
    public void useAgain(Tile tile, PlayerSheet playerSheet, int x, int y, int rotateTimes) {
        // 达到什么条件触发这个特殊能力
        // draw();
    }

    /**
     * Ability: Re-roll
     * Re-rolls a chosen dice to get a new result.
     * This function should be called when a player decides to re-roll one of their dice.
     *
     * @param chosenDice The dice that the player has chosen to re-roll.
     */
    public void reRoll(boolean[] chosenDice) {
        // boolean数组是表示用和不用，用为true，不用为false
    }
}