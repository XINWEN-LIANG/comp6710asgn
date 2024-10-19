package comp1110.ass2.action.impl;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Set;

import comp1110.ass2.Game;
import comp1110.ass2.action.InstantActionLogic;
import comp1110.ass2.action.UIContext;
import comp1110.ass2.component.FacadeTile;
import comp1110.ass2.component.GameColor;
import comp1110.ass2.component.Player;
import comp1110.ass2.component.PlayerSheet;

public class InstantChooseDiceAction implements InstantActionLogic {

    @Override
    public boolean ableToExecute(Game game, Player player, PlayerSheet playerSheet, UIContext context) {
        return context.diceSelectionIndices.isChanged();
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
        context.diceSelectionIndices.setUnchanged();

        playerSheet.getDiceRolls().setDiceSelection(diceSelection);
        List<FacadeTile> availableTiles = InstantChooseDiceAction.getAvailableTilesFromDiceSelection(game, player, playerSheet);
        player.setSelectedTile(null);
        context.availableTiles.setValue(availableTiles);
        context.availableTiles.setChanged();
        return true;
    }

    public static List<FacadeTile> getAvailableTilesFromDiceSelection(Game game, Player player, PlayerSheet playerSheet){
        Map<GameColor, Integer> availableColors = playerSheet.getDiceRolls().analyzeSelection();
        List<FacadeTile> allRemainTiles = new ArrayList<>();
        for (Map.Entry<GameColor, Integer> entry : availableColors.entrySet()) {
            int bonus = player.getAppliedBonusCount(entry.getKey());
            if (entry.getValue() + bonus <= 0)
                continue;
            Set<FacadeTile> availableTiles = playerSheet.getFacadeSheet().findRemainTilesByCost(entry.getKey(),
                    entry.getValue() + bonus);
            allRemainTiles.addAll(availableTiles);
        }
        return allRemainTiles;
    }
}
