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
    public boolean draw(Facade facade, int row, int col, int rotateTimes, PlayerSheet playerSheet) {
        // 回合阶段2 绘制facade
        // TODO: D2C-2
        //根据放置的方块旋转，先转再放，以最左下角的点坐标印上去

        facade.rotateTimes(rotateTimes);
        int[][] shape = facade.getShape();
        int shapeHeight = shape.length;
        int shapeWidth = shape[0].length;
        char[][] building = playerSheet.getBuilding();
        int buildingHeight = building.length;
        int buildingWidth = building[0].length;

        // 边界检查
        if (row < 0 || col < 0
                || row + shapeHeight > buildingHeight
                || col + shapeWidth > buildingWidth) {
            return false;
        }

        boolean support = false;
        for (int i = shapeHeight - 1; i >= 0; i--) {
            for (int j = 0; j < shapeWidth; j++) {
                if (shape[i][j] == 1) { // 只检查形状中的非空格子
                    int placeRow = row + i;
                    int placeCol = col + j;

                    // 重叠检查
                    if (building[placeRow][placeCol] != ' ') {
                        return false;
                    }

                    // 支撑检查：下缘必须要有支撑
                    if (placeRow == 0 || building[placeRow - 1][placeCol] != ' ') {
                        support = true; // 至少有一个格子满足支撑条件
                    }
                }
            }
        }

        if (!support) {
            return false;
        }

        for (int i = 0; i < shapeHeight; i++) {
            for (int j = 0; j < shapeWidth; j++) {
                if (shape[i][j] == 1) {
                    int boardRow = row + i;
                    int boardCol = col + j;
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
     * The player could use bonus to add a specific color dice
     */
    public void activateBonus() {
    }

    /**
     * Ability: Use Again
     * Allows the player to reuse a facade shape that has already been marked on their facade block.
     * This can be drawn again in their building.
     */
    public void useAgain() {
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