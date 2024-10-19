package comp1110.ass2.action.impl;

import java.util.List;

import comp1110.ass2.Game;
import comp1110.ass2.GameLogger;
import comp1110.ass2.action.SimpleWaitValueAction;
import comp1110.ass2.action.UIContext;
import comp1110.ass2.component.AbilityType;
import comp1110.ass2.component.GameColor;
import comp1110.ass2.component.Player;
import comp1110.ass2.component.PlayerSheet;
import comp1110.ass2.util.Functions;

public class ColorChangeAction extends SimpleWaitValueAction {

    @Override
    public boolean prepare(Game game, Player player, PlayerSheet playerSheet, UIContext context) {
        if (player.getResource().choseFacadeChance < 0)
            return false;
        context.diceColor.setValue(playerSheet.getDiceRolls().getDiceColors());
        context.diceColor.setChanged();
        return true;
    }

    @Override
    public boolean checkValidCondition(Game game, Player player, PlayerSheet playerSheet, UIContext context) {
        return context.diceSelectionIndices.isChanged() && context.diceSelectionIndices.getValue().isPresent()
                && context.abilityTrackSelection.isChanged() && context.abilityTrackSelection.getValue().isPresent()
                && player.getResource().getAbilityAmountMap().get(AbilityType.COLOR_CHANGE) > 0;
    }

    @Override
    public boolean act(Game game, Player player, PlayerSheet playerSheet, UIContext context) {
        List<Integer> diceIndex = context.diceSelectionIndices.getValue().get();
        GameColor abilityColor = context.abilityTrackSelection.getValue().get();

        if (diceIndex.size() < 1)
            return false;
        int selectedDiceIndex = diceIndex.get(0);
        GameColor originalDiceColor = playerSheet.getDiceRolls().getDiceColors().get(selectedDiceIndex);
        playerSheet.getDiceRolls().changeColour(originalDiceColor, abilityColor, 1);
        player.getResource().getAbilityAmountMap().merge(AbilityType.COLOR_CHANGE, 1, Functions.INT_MINUS);

        context.diceColor.setValue(playerSheet.getDiceRolls().getDiceColors());
        context.diceColor.setChanged();
        context.diceSelectionIndices.setUnchanged();
        context.abilityTrackSelection.setUnchanged();

        GameLogger.getLogger().log("Color changed.");
        return true;
    }
}
