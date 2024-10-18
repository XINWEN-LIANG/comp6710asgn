package comp1110.ass2.action.impl;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Random;

import comp1110.ass2.Game;
import comp1110.ass2.action.SimpleWaitValueAction;
import comp1110.ass2.action.UIContext;
import comp1110.ass2.component.GameColor;
import comp1110.ass2.component.Player;
import comp1110.ass2.component.PlayerSheet;
import comp1110.ass2.component.ResourceTracker;

/**
 * Implements the logic for the "Gain Ability" action
 */
public class GainAbilityAction extends SimpleWaitValueAction {
    Random randomizer = new Random();

    @Override
    public boolean prepare(Game game, Player player, PlayerSheet playerSheet, UIContext context) {
        context.diceColor.setValue(playerSheet.getDiceRolls().getRemainColors());
        context.diceColor.setChanged();
        return true;
    }

    @Override
    public boolean checkValidCondition(Game game, Player player, PlayerSheet playerSheet, UIContext context) {
        return context.diceSelectionIndices.isChanged() && context.diceSelectionIndices.getValue().isPresent();
    }

    @Override
    public boolean act(Game game, Player player, PlayerSheet playerSheet, UIContext context) {
        List<Integer> diceIndex = context.diceSelectionIndices.getValue().get();
        int selectedDiceIndex;
        if (diceIndex.size() > 1) {
            selectedDiceIndex = diceIndex.get(randomizer.nextInt(diceIndex.size()));
        } else if (diceIndex.size() == 1) {
            selectedDiceIndex = diceIndex.get(0);
        } else {
            return false;
        }
        context.diceSelectionIndices.setUnchanged();

        ResourceTracker reward = playerSheet.getAbilitySheet()
                .advanceAbility(playerSheet.getDiceRolls().getDiceColors().get(selectedDiceIndex));
        player.getResource().add(reward);
        return true;
    }

}
