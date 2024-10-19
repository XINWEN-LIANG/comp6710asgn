package comp1110.ass2.action;

import comp1110.ass2.Game;
import comp1110.ass2.component.Player;
import comp1110.ass2.component.PlayerSheet;

public interface InstantActionLogic extends ActionLogic {
    // public default boolean isRunning(Game game, Player player, PlayerSheet playerSheet, UIContext context) {
    public default boolean isRunning(Game game) {
        return false;
    }

    public default boolean ableToStepNext(Game game, Player player, PlayerSheet playerSheet, UIContext context) {
        return false;
    }

    public default boolean stepNext(Game game, Player player, PlayerSheet playerSheet, UIContext context) {
        return false;
    }

    public default boolean abort(Game game, Player player, PlayerSheet playerSheet, UIContext context) {
        return true;
    }
}
