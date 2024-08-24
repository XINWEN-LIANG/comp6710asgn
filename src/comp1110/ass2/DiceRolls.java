package comp1110.ass2;

import java.util.Random;

public class DiceRolls {
    /**
     * 表示玩家当前回合骰子的全部结果
     */

    Dice[] rollResult;

    enum Dice {
        Red('R'), Blue('B'), Purple('P'), Green('G'), Yellow('Y'), White('W');
        public final char colour;
        Dice(char colour) {
            this.colour = colour;
        }
    }

    public void roll() {
        // 产生一组投骰子结果
        // 遍历，随机
    }

    public boolean use(Dice colour, int amount) {
        // 根据若干个某颜色骰子，用于选facades
        // 需要记录已消耗的颜色点数
        // return表示是否成功消耗
        return false;
    }

    public boolean pick(Dice colour) {
        // 回合第三步的 其他玩家选取颜色的行为
        // return表示是否有该颜色
        return false;
    }

    public void reRoll(/* */) {

    }

    public void changeColour(/* */) {

    }
}
