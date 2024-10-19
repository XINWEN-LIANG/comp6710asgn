package comp1110.ass2.action.impl;

import java.util.List;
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
        context.diceColor.setValue(game.getActivePlayerSheet().getDiceRolls().getRemainColors());
        context.diceColor.setChanged();
        return true;
    }

    @Override
    public boolean checkValidCondition(Game game, Player player, PlayerSheet playerSheet, UIContext context) {
        return player.getResource().gainAbilityChance > 0 && context.diceSelectionIndices.isChanged()
                && context.diceSelectionIndices.getValue().isPresent();
    }

    @Override
    public boolean act(Game game, Player player, PlayerSheet playerSheet, UIContext context) {
        List<Integer> diceIndex = context.diceSelectionIndices.getValue().get();

        if (diceIndex.size() < 1)
            return false;
        int selectedDiceIndex = diceIndex.get(0);
        GameColor remainColor = game.getActivePlayerSheet().getDiceRolls().getRemainColors().get(selectedDiceIndex);
        if (remainColor == GameColor.WHITE)
            remainColor = GameColor.randomColorNoWhite();
        ResourceTracker reward = playerSheet.getAbilitySheet().advanceAbility(remainColor);
        player.getResource().add(reward);
        player.getResource().gainAbilityChance--;

        context.diceSelectionIndices.setUnchanged();
        return true;
    }
}
