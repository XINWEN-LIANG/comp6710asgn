package comp1110.ass2.component;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.stream.Collectors;

/**
 * Represents all the results of the dice rolls in the current turn for a
 * player.
 */
public class DiceRolls {

    Dice[] diceArray; //each dice rolled in the current turn
    boolean[] diceSelection; // Boolean indicate whether the dice is selected
    int diceCount; // Number of dice
    private Random randomizer = new Random(); // generate random values

    public DiceRolls(Dice[] dices) { // debug only
        this.diceCount = dices.length;
        this.diceArray = Arrays.copyOf(dices, diceCount);
        this.diceSelection = new boolean[dices.length];
    }

    public DiceRolls(int diceCount) {
        this.diceCount = diceCount;
        this.diceArray = new Dice[diceCount];
        this.diceSelection = new boolean[diceCount];
    }

    public int getDiceCount() {
        return this.diceCount;
    }

    public List<GameColor> getDiceColors() {
        return Arrays.stream(this.diceArray).map(Dice::getColor).collect(Collectors.toUnmodifiableList());
    }

    public boolean[] getDiceSelection() {
        return Arrays.copyOf(this.diceSelection, diceCount);
    }

    public boolean isDiceAllselected() {
        boolean allselected = true;
        for (boolean selection : this.diceSelection) {
            allselected &= selection; // Check if each dice is selected
        }
        return allselected;
    }

    public void setDiceSelection(boolean[] selection) {
        if (selection.length < this.diceCount)
            return;
        for (int i = 0; i < this.diceCount; i++) {
            this.diceSelection[i] = selection[i]; // Set as selected for each dice
        }
    }

    public void setDiceSelection(List<Boolean> selection) {
        if (selection.size() < this.diceCount)
            return;
        for (int i = 0; i < this.diceCount; i++) {
            if (selection.get(i) != null)
                this.diceSelection[i] = selection.get(i);
        }
    }

    /**
     * Analyze the selected dice and count how many of each color have been selected
     * White can be used as any color
     * @return A map of GameColor to the number of selected dice of that color
     */
    public Map<GameColor, Integer> analyzeSelection() {
        int whiteCount = 0;
        HashMap<GameColor, Integer> colorMap = new HashMap<>();
        for (GameColor color : GameColor.values()) {
            if (color == GameColor.WHITE)
                continue; // Skip white, it will handle separately
            colorMap.put(color, 0);
        }

        // Count selected dice
        for (int i = 0; i < this.diceCount; i++) {
            if (this.diceSelection[i]) {
                GameColor diceColor = this.diceArray[i].getColor();
                if (diceColor == GameColor.WHITE)
                    whiteCount++;
                else
                    colorMap.put(diceColor, colorMap.get(diceColor) + 1);
            }
        }

        // Add white to the counted colored dice
        for (GameColor color : GameColor.values()) {
            if (color == GameColor.WHITE)
                continue;
            int colorCount = colorMap.get(color);
            if (colorCount > 0)
                colorMap.put(color, colorCount + whiteCount);
        }

        return colorMap;
    }

    public Map<GameColor, Integer> applySelection(boolean[] selection) {
        this.applySelection(selection);
        return this.analyzeSelection();
    }

    public Map<GameColor, Integer> applySelection(List<Boolean> selection) {
        this.applySelection(selection);
        return this.analyzeSelection();
    }

    public boolean setSelectionByTile(FacadeTile tile) {
        int requiredAmount = tile.getBlockCount();
        boolean[] selection = new boolean[this.diceCount];
        for (int i = 0; i < this.diceCount; i++) {
            if (this.diceArray[i].getColor() == tile.getColor() && requiredAmount > 0) {
                requiredAmount--;
                selection[i] = true;
            }
        }

        if (requiredAmount > 0)
            return false;

        System.arraycopy(selection, 0, this.diceSelection, 0, this.diceCount);
        return true;
    }

    /**
     * Check if there are enough dice to select the selected facade
     *
     * @param color          The color of the facade
     * @param requiredAmount The number of that colored dice required
     * @return
     */
    public boolean checkAmount(GameColor color, int requiredAmount) {
        int colorCount = 0; // The number of dices in the selected color
        // int whiteCount = 0; // The number of dices in white
        for (Dice dice : this.diceArray) {
            // Check if current dice is the same with selected color or white
            if (dice.getColor() == GameColor.WHITE || dice.getColor() == color)
                colorCount++;
        }
        // Check if total available dices are greater than required amount
        return colorCount >= requiredAmount;
    }

    /**
     * Roll a set of dice and returns the result.
     */
    public List<GameColor> roll() {
        for (int i = 0; i < this.diceCount; i++) {
            this.diceArray[i].randomColor(this.randomizer);
            this.diceSelection[i] = false;
        }
        return this.getDiceColors();
    }

    /**
     * Re-rolls a specific dice at the given index and returns the new color of that
     * dice.
     *
     * @param index The index of the dice to be re-rolled in the rollResult array.
     */

    public void reRoll(int index) {
        if (index >= this.diceCount)
            return;
        this.diceArray[index].randomColor(this.randomizer);
    }

    /**
     * Ability: Color Change
     * Changes the color of a specific dice in the roll result.
     *
     * @param originalColor The original color of the dice to be changed.
     * @param targetColor   The new target color player wants to change.
     * @param amount        The amount of dices to change.
     */
    public void changeColour(GameColor originalColor, GameColor targetColor, int amount) {
        for (int i = 0; i < this.diceCount && amount > 0; i++) {
            if (this.diceArray[i].getColor() == originalColor) {
                this.diceArray[i].setColor(targetColor);
                amount--;
            }
        }
    }

    /**
     * Consumes a certain number of dice of a specific color to select facades.
     *
     * @param tile   The tile player want to draw
     * @param colour The color of the dice to be used.
     * @return True if the dice were successfully used; false otherwise.
     */
    @Deprecated
    public boolean use(FacadeTile tile, Dice colour) {
        // 根据若干个某颜色骰子，用于选facades
        // 需要记录已消耗的颜色点数
        // return表示是否成功消耗
        int requiredAmount = tile.getBlockCount();
        int usedDice = 0;
        // Check if there are enough available dices (color + white)
        for (int i = 0; i < 5 && usedDice < requiredAmount; i++) {
            if (diceSelection[i] == false &&
                    (this.diceArray[i] == colour || this.diceArray[i].getColor() == GameColor.WHITE)) {
                diceSelection[i] = true; // Mark the dice as used
                usedDice++;
            }
        }
        return usedDice == requiredAmount;
    }

    /**
     * Allows other players to pick a dice of a specific color.
     *
     * @param colour The color of the dice to be picked.
     * @return True if the dice of the specified color is available; false
     *         otherwise.
     */
    @Deprecated
    public boolean pick(Dice colour) {
        // 回合第三步的 其他玩家选取颜色的行为
        // return表示是否有该颜色
        // Check if there is at least one available dice of the selected color is not
        // used
        for (int i = 0; i < 5; i++) {
            if (!diceSelection[i] && this.diceArray[i] == colour) {
                return true;
            }
        }
        return false;
    }
}