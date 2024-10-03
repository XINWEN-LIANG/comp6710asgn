package comp1110.ass2;

import comp1110.ass2.gui.Colour;
import java.util.Random;
import static comp1110.ass2.DiceRolls.Dice.*;

public class DiceRolls {
    /**
     * Represents all the results of the dice rolls in the current turn for a player.
     */

    enum Dice {
        Red('R'), Blue('B'), Purple('P'), Green('G'), Yellow('Y'), White('W');
        public final char color;
        Dice(char color) {
            this.color = color;
        }
    }

    private Player player;
    private Dice[] rollResult;
    private static final Random random = new Random();

    /**
     * Check if there are enough dice to select the selected facade
     * @param colour The color of the facade
     * @param requiredAmount The number of that colored dice required
     * @return
     */
    public boolean checkAmount(Colour colour, int requiredAmount) {
        //TODO: D2C stage
        int colorCount = 0; //The number of dices in the selected color
        int whiteCount = 0; //The number of dices in white

        for (Dice dice : rollResult) {
            // Check if the dice is white
            if (dice == Dice.White) {
                whiteCount++;
            }
            // Check if current dice is the same with selected color
            else if (dice.color == colour.name().charAt(0)) {
                colorCount++;
            }
        }

        //Check if total available dices are greater than required amount
        if (colorCount + whiteCount >= requiredAmount) {
            return true;
        }
        return false;
    }

    /**
     * Roll a set of dice and returns the result.
     *
     * @return An array of Dice representing the result of the roll.
     */
    public Dice[] roll() {
//        // 产生一组投骰子结果
//        Dice[] result = new Dice[5];
//        // 遍历，随机
//        return result;
        Dice[] result = new Dice[5];
        for (int i = 0; i < result.length; i++) {
            result[i] = Dice.values()[random.nextInt(6)];
        }
        rollResult = result;
        return rollResult;
    }

    /**
     * Consumes a certain number of dice of a specific color to select facades.
     *
     * @param colour The color of the dice to be used.
     * @param amount The number of dice of that color to use.
     * @return True if the dice were successfully used; false otherwise.
     */
    public boolean use(Player player, Facade facade,Dice colour, int amount) {
        // 根据若干个某颜色骰子，用于选facades
        // 需要记录已消耗的颜色点数
        // return表示是否成功消耗
        int availableDice = 0;
        if(player.chooseFacade(facade)){
            availableDice = facade.name.charAt(1) - '0';
        }
        return false;
    }

    /**
     * Allows other players to pick a dice of a specific color.
     *
     * @param colour The color of the dice to be picked.
     * @return True if the dice of the specified color is available; false otherwise.
     */
    public boolean pick(Dice colour) {
        // 回合第三步的 其他玩家选取颜色的行为
        // return表示是否有该颜色
        return false;
    }

    /**
     * Re-rolls a specific dice at the given index and returns the new color of that dice.
     *
     * @param index The index of the dice to be re-rolled in the rollResult array.
     * @return The new Dice color after re-rolling.
     */
    public Dice reRoll(int index) {
        return rollResult[index];
    }

    /**
     * Ability: Color Change
     * Changes the color of a specific dice in the roll result.
     *
     * @param originalColor The original color of the dice to be changed.
     * @param targetColor The new target color player wants to change.
     */
    public void changeColour(char originalColor, char targetColor) {

    }
}