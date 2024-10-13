package comp1110.ass2;

import comp1110.ass2.gui.Colour;

import java.util.List;
import java.util.Random;

public class DiceRolls {
    /**
     * Represents all the results of the dice rolls in the current turn for a player.
     */

    public enum Dice {
        Red(Colour.RED),
        Blue(Colour.BLUE),
        Purple(Colour.PURPLE),
        Green(Colour.GREEN),
        Yellow(Colour.YELLOW),
        White(Colour.WHITE);
        public final Colour color;

        Dice(Colour color) {
            this.color = color;
        }

        public Colour getColor() {
            return this.color;
        }
    }

    private Player player;
    private Dice[] rollResult;
    private boolean[] diceUsed;
    private static final Random random = new Random();

    public DiceRolls() {
        rollResult = new Dice[5];
        diceUsed = new boolean[5];
    }

    public Dice[] getDiceShow() {
        return this.roll();
    }

    /**
     * Check if there are enough dice to select the selected facade
     *
     * @param color          The color of the facade
     * @param requiredAmount The number of that colored dice required
     * @return
     */
    public boolean checkAmount(Colour color, int requiredAmount) {
        int colorCount = 0; //The number of dices in the selected color
        int whiteCount = 0; //The number of dices in white

        for (Dice dice : rollResult) {
            if (dice == null) {
                continue; // 如果 dice 为 null，跳过当前循环，防止空指针异常
            }

            // Check if the dice is white
            if (dice == Dice.White) {
                whiteCount++;
            }
            // Check if current dice is the same with selected color
            else if (dice.getColor() == color) {
                colorCount++;
            }
        }

        // Check if total available dices are greater than required amount
        return colorCount + whiteCount >= requiredAmount;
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
            diceUsed[i] = false;
        }
        rollResult = result;
        return rollResult;
    }

    public Dice[] getRollResult() {
        return rollResult;
    }

    /**
     * Consumes a certain number of dice of a specific color to select facades.
     *
     * @param tile   The tile player want to draw
     * @param colour The color of the dice to be used.
     * @return True if the dice were successfully used; false otherwise.
     */
    public boolean use(Tile tile, Dice colour) {
        // 根据若干个某颜色骰子，用于选facades
        // 需要记录已消耗的颜色点数
        // return表示是否成功消耗
        int requiredAmount = tile.name.charAt(1) - '0';
        int usedDice = 0;
        // Check if there are enough available dices (color + white)
        for (int i = 0; i < 5 && usedDice < requiredAmount; i++) {
            if (diceUsed[i] == false &&
                    (rollResult[i] == colour || rollResult[i] == Dice.White)) {
                diceUsed[i] = true; // Mark the dice as used
                usedDice++;
            }
        }
        return usedDice == requiredAmount;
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
        // Check if there is at least one available dice of the selected color is not used
        for (int i = 0; i < 5; i++) {
            if (!diceUsed[i] && rollResult[i] == colour) {
                return true;
            }
        }
        return false;
    }

    /**
     * Re-rolls a specific dice at the given index and returns the new color of that dice.
     *
     * @param index The index of the dice to be re-rolled in the rollResult array.
     * @return The new Dice color after re-rolling.
     */
    public void reRoll(List<Integer> index) {
        for (int i : index) {
            // 重新投每个指定的骰子
            rollResult[i] = Dice.values()[random.nextInt(6)];
            diceUsed[i] = false;
        }
    }

    /**
     * Ability: Color Change
     * Changes the color of a specific dice in the roll result.
     *
     * @param originalColor The original color of the dice to be changed.
     * @param targetColor   The new target color player wants to change.
     */
    public void changeColour(Colour originalColor, Colour targetColor) {
        for (int i = 0; i < rollResult.length; i++) {
            if (rollResult[i].color == originalColor && !diceUsed[i]) {
                rollResult[i] = Dice.valueOf(String.valueOf(targetColor).toUpperCase());
                break; // Change only one dice
            }
        }
    }
}