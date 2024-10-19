package comp1110.ass2.action.impl;

import comp1110.ass2.Game;
import comp1110.ass2.action.InstantActionLogic;
import comp1110.ass2.action.UIContext;
import comp1110.ass2.component.FacadeTile;
import comp1110.ass2.component.Player;
import comp1110.ass2.component.PlayerSheet;

public class CancelAction implements InstantActionLogic {

    @Override
    public boolean ableToExecute(Game game, Player player, PlayerSheet playerSheet, UIContext context) {
        // return player.getSelectedTile().isPresent() || (player.getResource().redeemCOACount > 0);
        return true;
    }

    @Override
    public boolean execute(Game game, Player player, PlayerSheet playerSheet, UIContext context) {
        
        if (player.getSelectedTile().isPresent()) {
            FacadeTile tile = player.getSelectedTile().get();
            // if (tile.equals(FacadeTile.S1X) || tile.equals(FacadeTile.S1O)) {
            // } else {
            // }
            player.setSelectedTile(null);
            context.availableTiles.setChanged();
            // TODO: handle resource return, now cancel at your own risk
            return true;
        }
        // } else if (player.getResource().redeemCOACount > 0) {
        //     player.getResource().redeemCOACount -= 1;
        //     return true;
        // } else {
        //     return false;
        return true;
    }
}
