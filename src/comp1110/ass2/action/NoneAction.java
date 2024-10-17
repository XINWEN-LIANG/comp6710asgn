package comp1110.ass2.action;

import comp1110.ass2.component.Player;
import comp1110.ass2.component.PlayerSheet;

public class NoneAction implements InstantActionLogic {
    @Override
    public boolean execute(Player player, PlayerSheet playerSheet, UIContext context) {
        return false;
    }

    @Override
    public boolean ableToExecute(Player player, PlayerSheet playerSheet, UIContext context) {
        return false;
    }
}
