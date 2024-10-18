package comp1110.ass2.action.impl;

import comp1110.ass2.Game;
import comp1110.ass2.action.SimpleWaitValueAction;
import comp1110.ass2.action.UIContext;
import comp1110.ass2.component.GameColor;
import comp1110.ass2.component.Player;
import comp1110.ass2.component.PlayerSheet;
import comp1110.ass2.component.ResourceTracker;

public class COAGainAbility extends SimpleWaitValueAction {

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
        context.abilityTrackSelection.setUnchanged();

        ResourceTracker reward = playerSheet.getAbilitySheet().advanceAbility(selectedColor, 2);
        player.getResource().add(reward);
        return true;
    }
}
