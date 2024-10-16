package comp1110.ass2.action;

import comp1110.ass2.Player;
import comp1110.ass2.PlayerSheet;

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
