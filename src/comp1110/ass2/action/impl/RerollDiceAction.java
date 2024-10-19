package comp1110.ass2.action.impl;

import java.util.List;

import comp1110.ass2.Game;
import comp1110.ass2.GameLogger;
import comp1110.ass2.action.SimpleWaitValueAction;
import comp1110.ass2.action.UIContext;
import comp1110.ass2.component.AbilityType;
import comp1110.ass2.component.Player;
import comp1110.ass2.component.PlayerSheet;
import comp1110.ass2.util.Functions;

public class RerollDiceAction extends SimpleWaitValueAction {

    @Override
    public boolean prepare(Game game, Player player, PlayerSheet playerSheet, UIContext context) {
        context.diceColor.setValue(playerSheet.getDiceRolls().getDiceColors());
        context.diceColor.setChanged();
        return true;
    }

    @Override
    public boolean checkValidCondition(Game game, Player player, PlayerSheet playerSheet, UIContext context) {
        return context.diceSelectionIndices.isChanged() && context.diceSelectionIndices.getValue().isPresent()
                && player.getResource().getAbilityAmountMap().get(AbilityType.REROLL) > 0;
    }

    @Override
    public boolean act(Game game, Player player, PlayerSheet playerSheet, UIContext context) {
        List<Integer> diceIndex = context.diceSelectionIndices.getValue().get();

        if (diceIndex.size() < 1)
            return false;
        int selectedDiceIndex = diceIndex.get(0);
        playerSheet.getDiceRolls().reRoll(selectedDiceIndex);
        player.getResource().getAbilityAmountMap().merge(AbilityType.REROLL, 1, Functions.INT_MINUS);

        context.diceColor.setValue(playerSheet.getDiceRolls().getDiceColors());
        context.diceColor.setChanged();
        context.diceSelectionIndices.setUnchanged();

        GameLogger.getLogger().log("Dice rerolled.");
        return true;
    }

}
