package comp1110.ass2.action.impl;

import java.util.ArrayList;
import java.util.List;

import comp1110.ass2.Game;
import comp1110.ass2.action.InstantActionLogic;
import comp1110.ass2.action.UIContext;
import comp1110.ass2.component.AbilityType;
import comp1110.ass2.component.FacadeTile;
import comp1110.ass2.component.Player;
import comp1110.ass2.component.PlayerSheet;
import comp1110.ass2.util.Functions;

public class OneXAction implements InstantActionLogic {

    @Override
    public boolean ableToExecute(Game game, Player player, PlayerSheet playerSheet, UIContext context) {
        return player.getResource().getAbilityAmountMap().get(AbilityType.ONE_X) > 0;
    }

    @Override
    public boolean execute(Game game, Player player, PlayerSheet playerSheet, UIContext context) {
        if (player.getResource().getAbilityAmountMap().get(AbilityType.ONE_X) <= 0)
            return false;

        player.getResource().getAbilityAmountMap().merge(AbilityType.ONE_X, 1, Functions.INT_MINUS);
        player.setBuildNoCost(true);
        player.setSelectedTile(FacadeTile.S1X);
        List<FacadeTile> tileList = new ArrayList<>();
        tileList.add(FacadeTile.S1X);
        context.availableTiles.setValue(tileList);
        return true;
    }

}
