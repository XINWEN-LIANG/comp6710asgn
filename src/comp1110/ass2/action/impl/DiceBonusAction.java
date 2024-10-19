package comp1110.ass2.action.impl;

import java.util.List;
import java.util.Map;

import comp1110.ass2.Game;
import comp1110.ass2.action.SimpleWaitValueAction;
import comp1110.ass2.action.UIContext;
import comp1110.ass2.component.FacadeTile;
import comp1110.ass2.component.GameColor;
import comp1110.ass2.component.Player;
import comp1110.ass2.component.PlayerSheet;

public class DiceBonusAction extends SimpleWaitValueAction {

    @Override
    public boolean prepare(Game game, Player player, PlayerSheet playerSheet, UIContext context) {
        return true;
    }

    @Override
    public boolean checkValidCondition(Game game, Player player, PlayerSheet playerSheet, UIContext context) {
        return context.abilityTrackSelection.isChanged() && context.abilityTrackSelection.getValue().isPresent()
                && this.haveEnoughBonus(player, context);
    }

    @Override
    public boolean act(Game game, Player player, PlayerSheet playerSheet, UIContext context) {
        GameColor selectedColor = context.abilityTrackSelection.getValue().get();
        Map<GameColor, Integer> bonusMap = player.getResource().getBonusMap();
        int bonusRemainAmount = bonusMap.get(selectedColor);
        if (bonusRemainAmount <= 0)
            return false;
        player.applyBonus(selectedColor);
        bonusMap.put(selectedColor, bonusRemainAmount - 1);
        
        List<FacadeTile> availableTiles = InstantChooseDiceAction.getAvailableTilesFromDiceSelection(game, player, playerSheet);
        player.setSelectedTile(null);
        context.availableTiles.setValue(availableTiles);
        context.availableTiles.setChanged();
        return true;
    }

    protected boolean haveEnoughBonus(Player player, UIContext context) {
        GameColor selectedColor = context.abilityTrackSelection.getValue().get();
        Map<GameColor, Integer> bonusMap = player.getResource().getBonusMap();
        int bonusRemainAmount = bonusMap.get(selectedColor);
        return bonusRemainAmount > 0;
    }
}
