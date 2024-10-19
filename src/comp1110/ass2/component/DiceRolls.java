package comp1110.ass2.component;

import java.util.ArrayList;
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

    Dice[] diceArray; // each dice rolled in the current turn
    boolean[] diceSelection; // Boolean indicate whether the dice is selected
    boolean[] diceUsed; // Boolean indicate whether the dice is used
    int diceCount; // Number of dice
    private Random randomizer = new Random(); // generate random values

    public DiceRolls(Dice[] dices) { // debug only
        this.diceCount = dices.length;
        this.diceArray = Arrays.copyOf(dices, diceCount);
        this.diceSelection = new boolean[dices.length];
        this.diceUsed = new boolean[dices.length];
    }

    public DiceRolls(int diceCount) {
        this.diceCount = diceCount;
        this.diceArray = new Dice[diceCount];
        this.diceSelection = new boolean[diceCount];
        this.diceUsed = new boolean[diceCount];
        for (int i = 0; i < this.diceCount; i++) {
            this.diceArray[i] = new Dice();
        }
    }

    public int getDiceCount() {
        return this.diceCount;
    }

    public List<GameColor> getDiceColors() {
        return Arrays.stream(this.diceArray).map(Dice::getColor).collect(Collectors.toUnmodifiableList());
    }

    public List<GameColor> getRemainColors() {
        List<GameColor> diceColors = new ArrayList<>();
        for (int i = 0; i < this.diceCount; i++) {
            if (!this.diceUsed[i])
                diceColors.add(this.diceArray[i].getColor());
        }
        return diceColors;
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
     * 
     * @return A map of GameColor to the number of selected dice of that color
     */
    public Map<GameColor, Integer> analyzeSelection() {
        int whiteCount = 0;
        HashMap<GameColor, Integer> colorMap = new HashMap<>();
        for (GameColor color : GameColor.values()) {
            if (color == GameColor.WHITE || color == GameColor.GRAY)
                continue; // Skip white, it will handle separately
            colorMap.put(color, 0);
        }

        // Count selected dice
        for (int i = 0; i < this.diceCount; i++) {
            if (this.diceSelection[i]) {
                GameColor diceColor = this.diceArray[i].getColor();
                if (diceColor == GameColor.WHITE || diceColor == GameColor.GRAY)
                    whiteCount++;
                else
                    colorMap.put(diceColor, colorMap.get(diceColor) + 1);
            }
        }

        // Add white to the counted colored dice
        for (GameColor color : GameColor.values()) {
            if (color == GameColor.WHITE || color == GameColor.GRAY)
                continue;
            int colorCount = colorMap.get(color);
            if (colorCount > 0)
                colorMap.put(color, colorCount + whiteCount);
        }

        return colorMap;
    }

    public Map<GameColor, Integer> applySelection(boolean[] selection) {
        this.setDiceSelection(selection);
        return this.analyzeSelection();
    }

    public Map<GameColor, Integer> applySelection(List<Boolean> selection) {
        this.setDiceSelection(selection);
        return this.analyzeSelection();
    }

    public boolean usedByTile(FacadeTile tile, int appliedBonus) {
        int requiredAmount = tile.getBlockCount() - appliedBonus;
        boolean[] mask = new boolean[this.diceCount];
        for (int i = 0; i < this.diceCount; i++) {
            GameColor diceColor = this.diceArray[i].getColor();
            if ((diceColor == GameColor.WHITE || diceColor == tile.getColor()) && requiredAmount > 0) {
                requiredAmount--;
                mask[i] = true;
            }
        }
        if (requiredAmount > 0)
            return false;

        System.arraycopy(mask, 0, this.diceSelection, 0, this.diceCount);
        System.arraycopy(mask, 0, this.diceUsed, 0, this.diceCount);
        return true;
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
}