package comp1110.ass2.action.impl;

import comp1110.ass2.Game;
import comp1110.ass2.action.InstantActionLogic;
import comp1110.ass2.action.UIContext;
import comp1110.ass2.component.Player;
import comp1110.ass2.component.PlayerSheet;

public class NoneAction implements InstantActionLogic {
    @Override
    public boolean execute(Game game, Player player, PlayerSheet playerSheet, UIContext context) {
        return false;
    }

    @Override
    public boolean ableToExecute(Game game, Player player, PlayerSheet playerSheet, UIContext context) {
        return false;
    }
}
