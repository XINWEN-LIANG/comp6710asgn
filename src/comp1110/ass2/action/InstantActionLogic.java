package comp1110.ass2.action;

import comp1110.ass2.component.Player;
import comp1110.ass2.component.PlayerSheet;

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
