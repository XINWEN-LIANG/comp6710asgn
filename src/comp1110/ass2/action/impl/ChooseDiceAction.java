package comp1110.ass2.action.impl;

import java.util.Arrays;
import java.util.List;

import comp1110.ass2.Game;
import comp1110.ass2.action.ActionLogic;
import comp1110.ass2.action.SimpleWaitValueAction.SimpleState;
import comp1110.ass2.action.UIContext;
import comp1110.ass2.component.Player;
import comp1110.ass2.component.PlayerSheet;

/**
 * Implements the logic for the "Choose Dice" action
 * Manages the selection of dice, ensuring that changes are properly applied
 * to the player's dice rolls and handling the action's state transitions
 */
public class ChooseDiceAction implements ActionLogic {
    protected SimpleState state = SimpleState.BEGIN;

    @Override
    public boolean ableToExecute(Game game, Player player, PlayerSheet playerSheet, UIContext context) {
        return this.state == SimpleState.WAIT && context.diceSelectionIndices.isChanged();
    }

    @Override
    public boolean execute(Game game, Player player, PlayerSheet playerSheet, UIContext context) {
        if (!context.diceSelectionIndices.isChanged() || !context.diceSelectionIndices.getValue().isPresent())
            return false;

        List<Integer> diceIndex = context.diceSelectionIndices.getValue().get();
        boolean[] diceSelection = new boolean[playerSheet.getDiceRolls().getDiceCount()];
        Arrays.fill(diceSelection, false);
        for (int b : diceIndex) {
            if (b < diceSelection.length)
                diceSelection[b] = true;
        }
        playerSheet.getDiceRolls().setDiceSelection(diceSelection);

        context.diceSelectionIndices.setUnchanged();
        this.state = SimpleState.END;
        return true;
    }

    @Override
    public boolean isRunning(Game game, Player player, PlayerSheet playerSheet, UIContext context) {
        return this.state == SimpleState.WAIT;
    }

    @Override
    public boolean ableToStepNext(Game game, Player player, PlayerSheet playerSheet, UIContext context) {
        return this.state == SimpleState.BEGIN;
    }

    @Override
    public boolean stepNext(Game game, Player player, PlayerSheet playerSheet, UIContext context) {
        if (this.state != SimpleState.BEGIN)
            return false;

        context.diceColor.setValue(playerSheet.getDiceRolls().getDiceColors());
        context.diceColor.setChanged();

        this.state = SimpleState.WAIT;
        return true;
    }

    @Override
    public boolean abort(Game game, Player player, PlayerSheet playerSheet, UIContext context) {
        return true; // nothing to abort
    }
}
