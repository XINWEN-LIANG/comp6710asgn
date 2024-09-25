package comp1110.ass2;

import comp1110.ass2.DiceRolls;
import comp1110.ass2.gui.Colour;

public class Player {
    int playerNumber;
    int score;
    PlayerSheet playerSheet;
    DiceRolls diceResult;

    /**
     * Constructs a Player with the specified player number, initial score, and player sheet.
     *
     * @param playerNumber The unique number identifying the player.
     * @param playerSheet  Each player has one playersheet on own.
     */
    public Player(int playerNumber, PlayerSheet playerSheet) {
        this.playerNumber = playerNumber;
        this.score = 0;
        this.playerSheet = playerSheet;
        this.diceResult = new DiceRolls(); //In D2C stage, dice result is fixed.
    }

    /**
     * Choose a facade based on the dice roll results.
     * Phase 1 of the turn: Selects a facade using the given dice results.
     *
     * @return Returns true if a facade was successfully chosen, false otherwise.
     */
    public boolean chooseFacade(Facade facade /** , facadeSheet facadesheet */) {
        //TODO: D2C-1
        //Analyze the color of the facade
        char colorChar = facade.name.charAt(0);
        Colour colour;
        switch (colorChar) {
            case 'R':
                colour = Colour.RED;
                break;
            case 'B':
                colour = Colour.BLUE;
                break;
            case 'P':
                colour = Colour.PURPLE;
                break;
            case 'G':
                colour = Colour.GREEN;
                break;
            case 'Y':
                colour = Colour.YELLOW;
                break;
            default:
                return false;
        }

        //The number of that colored dice required to get the tile
        int requiredAmount = facade.name.charAt(1) - '0';

//        //Check if the tile is in finite use area and has already been used
//        boolean isFinite = requiredAmount > 3;
//
//        if (isFinite && facadeSheet.isUsed(facade.getX(), facade.getY())) {
//            return false;
//        }

        //Check if the current player has a sufficient number of dice
        if (diceResult.checkAmount(colour, requiredAmount)) {

//            //Check if the tile is in finite use area, mark that position
//            if (isFinite) {
//                facadeSheet.use(facade.getX(), facade.getY());
//            }
//            //FIXME: The finite facades checkout and need to implement relevant function.
//            //Not at this stage

            return true;
        }
        return false;
    }

    /**
     * Draw the selected facade on the player sheet.
     * Phase 2 of the turn: Draws the facade shape onto the building.
     *
     * @return Returns true if the facade was successfully drawn, false otherwise.
     */
    public boolean draw(Facade facade, int x, int y, int rotateTimes, PlayerSheet playerSheet) {
        // 回合阶段2 绘制facade
        // TODO: D2C-2
        //根据放置的方块旋转，先转再放，以最左下角的点坐标印上去

        // Rotate first and get rotated shape
        facade.rotateTimes(rotateTimes);
        int[][] shape = facade.getShape();
        // Get the height and width of facade and building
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
        // Iterate all grid in the selected facade
        for (int i = shapeHeight - 1; i >= 0; i--) {
            for (int j = 0; j < shapeWidth; j++) {
                if (shape[i][j] == 1) { // Only check if the grid has occupied
                    int placeRow = x + i;
                    int placeCol = y + j;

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

        // Go through all check, draw the facade on the building
        for (int i = 0; i < shapeHeight; i++) {
            for (int j = 0; j < shapeWidth; j++) {
                if (shape[i][j] == 1) {
                    int boardRow = x + i;
                    int boardCol = y + j;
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
     * Allows the player to reuse a facade shape that has already been marked on their facade block.
     * This can be drawn again in their building.
     *
     * @param facade The facade that the player wishes to use again.
     * @param playerSheet The player's sheet where the facade will be drawn.
     * @param x The x-coordinate on the player sheet where the facade will be placed.
     * @param y The y-coordinate on the player sheet where the facade will be placed.
     * @param rotateTimes The number of 90-degree rotations to apply before placing the facade.
     */
    public void useAgain(Facade facade, PlayerSheet playerSheet, int x, int y, int rotateTimes) {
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