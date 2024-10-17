package comp1110.ass2.action.impl;

import comp1110.ass2.Game;
import comp1110.ass2.action.InstantActionLogic;
import comp1110.ass2.action.UIContext;
import comp1110.ass2.component.Player;
import comp1110.ass2.component.PlayerSheet;

public class PassAction implements InstantActionLogic {
    @Override
    public boolean execute(Game game, Player player, PlayerSheet playerSheet, UIContext context) {
        game.toNextPhase();
        return true;
    }

    @Override
    public boolean ableToExecute(Game game, Player player, PlayerSheet playerSheet, UIContext context) {
        return true;
    }

}
