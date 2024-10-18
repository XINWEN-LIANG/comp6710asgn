package comp1110.ass2.action.impl;

import java.util.List;

import comp1110.ass2.Game;
import comp1110.ass2.action.InstantActionLogic;
import comp1110.ass2.action.UIContext;
import comp1110.ass2.component.AbilityType;
import comp1110.ass2.component.FacadeTile;
import comp1110.ass2.component.Player;
import comp1110.ass2.component.PlayerSheet;
import comp1110.ass2.util.Functions;

public class UseAgainAction implements InstantActionLogic {

    @Override
    public boolean ableToExecute(Game game, Player player, PlayerSheet playerSheet, UIContext context) {
        return player.getResource().getAbilityAmountMap().get(AbilityType.USE_AGAIN) > 0;
    }

    @Override
    public boolean execute(Game game, Player player, PlayerSheet playerSheet, UIContext context) {
        if (player.getResource().getAbilityAmountMap().get(AbilityType.USE_AGAIN) <= 0)
            return false;
        player.getResource().getAbilityAmountMap().merge(AbilityType.USE_AGAIN, 1, Functions.INT_MINUS);
        List<FacadeTile> usedTiles = playerSheet.getFacadeSheet().getUsedTiles();
        player.setBuildNoCost(true);

        context.availableTiles.setValue(usedTiles);
        context.availableTiles.setChanged();
        return true;
    }
}