package comp1110.ass2;

public class Player {
    int playerNumber;
    int score;
    PlayerSheet playerSheet;

    public boolean chooseFacade() {
        // 回合阶段1 根据dice选择facade
        return false;
    }

    public boolean draw(){
        // 回合阶段2 放facade
        return false;
    }

    public boolean chooseDice() {
        // 回合阶段3 其他玩家选择dice增加ability
        return false;
    }

    public void useAgain(){
        // 达到什么条件触发这个特殊能力
        draw();
    }
}
