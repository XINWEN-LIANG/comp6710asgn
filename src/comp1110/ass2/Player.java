package comp1110.ass2;

public class Player {
    /**
     * */
    int playerNumber;
    int score;
    PlayerSheet playerSheet;

    /**
     * Round 1
     * According to the dice result, choose a specific facade
     * @return If the facade is chosen successfully
     */
    public boolean chooseFacade(DiceRolls.Dice[] result) {
        // 回合阶段1 根据dice选择facade
        // 剩余的dice形成新数组
        return false;
    }

    /**
     * Round 2
     * Draw the facade shape
     * @return If the facade is drawn successfully
     */
    public boolean draw(){
        // 回合阶段2 绘制facade
        return false;
    }

    /**
     * Round 3
     * According to rest dices, next player(s) choose the color to enhance ability tracks
     * @return If the dice is chosen successfully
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
     * The player may choose a facade shape on the facade block already crossed out to draw in their building
     */
    public void useAgain(){
        // 达到什么条件触发这个特殊能力
        draw();
    }

    public void reRoll(/* chosenDice */) {

    }


}
