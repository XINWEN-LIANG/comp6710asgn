package comp1110.ass2;

import comp1110.ass2.action.Action;
import comp1110.ass2.action.UIContext;
import comp1110.ass2.component.Player;

public interface GameEventHandler {
    public void handleActionUpdate(Player player, Action action, UIContext context);

    public void handleRoundBegin();

    public void handleRoundEnd();

    public void handleTurnBegin();

    public void handleTurnEnd();

    public void handleGameStart();

    public void handleGameEnd(boolean endByWin);

    public void handleGameWin();
}
