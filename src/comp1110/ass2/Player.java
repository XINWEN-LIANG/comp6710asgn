package comp1110.ass2;

public class Player {
    int playerNumber;
    int score;
    PlayerSheet playerSheet;

    /**
     * Choose a facade based on the dice roll results.
     * Phase 1 of the turn: Selects a facade using the given dice results.
     *
     * @param result An array of Dice objects representing the current dice roll results.
     * @return Returns true if a facade was successfully chosen, false otherwise.
     */
    public boolean chooseFacade(DiceRolls.Dice[] result) {
        // 回合阶段1 根据dice选择facade
        return false;
    }

    /**
     * Draw the selected facade on the player sheet.
     * Phase 2 of the turn: Draws the facade shape onto the building.
     *
     * @return Returns true if the facade was successfully drawn, false otherwise.
     */
    public boolean draw(){
        // 回合阶段2 绘制facade
        return false;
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
    public void useAgain(){
        // 达到什么条件触发这个特殊能力
        draw();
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