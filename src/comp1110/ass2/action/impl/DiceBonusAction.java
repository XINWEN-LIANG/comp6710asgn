package comp1110.ass2.action.impl;

import java.util.Map;

import comp1110.ass2.Game;
import comp1110.ass2.action.SimpleWaitValueAction;
import comp1110.ass2.action.UIContext;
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
        return context.abilityTrackSelection.isChanged() && context.abilityTrackSelection.getValue().isPresent();
    }

    @Override
    public boolean act(Game game, Player player, PlayerSheet playerSheet, UIContext context) {
        GameColor selectedColor = context.abilityTrackSelection.getValue().get();
        Map<GameColor, Integer> bonusMap = player.getResource().getBonusMap();
        int bonusRemainAmount = bonusMap.get(selectedColor);
        if (bonusRemainAmount > 0) {
            player.applyBonus(selectedColor);
            bonusMap.put(selectedColor, bonusRemainAmount - 1);
            return true;
        } else {
            return false;
        }
    }
}
