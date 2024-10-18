package comp1110.ass2;

import comp1110.ass2.action.Action;
import comp1110.ass2.action.UIContext;
import comp1110.ass2.component.Player;

public interface GameEventHandler {
    public void handleActionUpdate(Game game, Player player, Action action, UIContext context);

    public void handleRoundBegin(Game game);

    public void handleRoundEnd(Game game);

    public void handleTurnBegin(Game game);

    public void handleTurnEnd(Game game);

    public void handleGameStart(Game game);

    public void handleGameEnd(Game game, boolean endByWin);
}
