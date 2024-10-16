package comp1110.ass2.action;

import comp1110.ass2.Player;
import comp1110.ass2.PlayerSheet;

public interface InstantActionLogic extends ActionLogic {
    public default boolean ableToStepNext(Player player, PlayerSheet playerSheet, UIContext context) {
        return false;
    }

    public default boolean stepNext(Player player, PlayerSheet playerSheet, UIContext context) {
        return false;
    }

    public default boolean abort(Player player, PlayerSheet playerSheet, UIContext context) {
        return false;
    }
}
