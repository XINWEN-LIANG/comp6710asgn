package comp1110.ass2;

import java.util.Random;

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

    private Dice[] rollResult;

    /**
     * Roll a set of dice and returns the result.
     *
     * @return An array of Dice representing the result of the roll.
     */
    public Dice[] roll() {
        // 产生一组投骰子结果
        Dice[] result = new Dice[5];
        // 遍历，随机
        return result;
    }

    /**
     * Consumes a certain number of dice of a specific color to select facades.
     *
     * @param colour The color of the dice to be used.
     * @param amount The number of dice of that color to use.
     * @return True if the dice were successfully used; false otherwise.
     */
    public boolean use(Dice colour, int amount) {
        // 根据若干个某颜色骰子，用于选facades
        // 需要记录已消耗的颜色点数
        // return表示是否成功消耗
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
