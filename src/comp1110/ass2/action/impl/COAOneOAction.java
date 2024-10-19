package comp1110.ass2.action.impl;

import java.util.ArrayList;
import java.util.List;

import comp1110.ass2.Game;
import comp1110.ass2.action.InstantActionLogic;
import comp1110.ass2.action.UIContext;
import comp1110.ass2.component.FacadeTile;
import comp1110.ass2.component.Player;
import comp1110.ass2.component.PlayerSheet;

public class COAOneOAction implements InstantActionLogic {

    @Override
    public boolean ableToExecute(Game game, Player player, PlayerSheet playerSheet, UIContext context) {
        return player.getResource().redeemCOACount > 0;
    }

    @Override
    public boolean execute(Game game, Player player, PlayerSheet playerSheet, UIContext context) {
        if (player.getResource().redeemCOACount <= 0)
            return false;
        player.getResource().redeemCOACount--;
        player.setBuildNoCost(true);
        player.setSelectedTile(FacadeTile.S1O);
        List<FacadeTile> tileList = new ArrayList<>();
        tileList.add(FacadeTile.S1O);
        context.availableTiles.setValue(tileList);
        return true;
    }
}