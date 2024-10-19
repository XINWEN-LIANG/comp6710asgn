package comp1110.ass2.action.impl;

import comp1110.ass2.Game;
import comp1110.ass2.action.Action;
import comp1110.ass2.action.InstantActionLogic;
import comp1110.ass2.action.UIContext;
import comp1110.ass2.component.Player;
import comp1110.ass2.component.PlayerSheet;

public class PassAction implements InstantActionLogic {
    @Override
    public boolean ableToExecute(Game game, Player player, PlayerSheet playerSheet, UIContext context) {
        return true;
    }

    @Override
    public boolean execute(Game game, Player player, PlayerSheet playerSheet, UIContext context) {
        if (game.getGamePhase() == Game.Phase.CHOOSE_ABILITY) {
            game.toNextPlayerChooseAbility();
        } else {
            game.toNextPhase();
        }
        context.selectedAction.setValue(Action.NONE);
        player.setActiveAction(Action.NONE);
        return true;
    }
}
