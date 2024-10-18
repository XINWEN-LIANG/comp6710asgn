package comp1110.ass2.action.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;

import comp1110.ass2.Game;
import comp1110.ass2.action.SimpleWaitValueAction;
import comp1110.ass2.action.UIContext;
import comp1110.ass2.component.FacadeTile;
import comp1110.ass2.component.GameColor;
import comp1110.ass2.component.Player;
import comp1110.ass2.component.PlayerSheet;

/**
 * Implement the logic for the "Choose Tile" action
 */
 public class ChooseFacadeAction extends SimpleWaitValueAction {

    @Override
    public boolean prepare(Game game, Player player, PlayerSheet playerSheet, UIContext context) {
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
        context.availableTiles.setValue(allRemainTiles);
        context.availableTiles.setChanged();
        return true;
    }

    @Override
    public boolean checkValidCondition(Game game, Player player, PlayerSheet playerSheet, UIContext context) {
        return context.selectedTile.isChanged() && context.selectedTile.getValue().isPresent();
    }

    @Override
    public boolean act(Game game, Player player, PlayerSheet playerSheet, UIContext context) {
        player.setSelectedTile(context.selectedTile.getValue().get());
        return true;
    }

    // /**
    // * Choose a tile based on the dice roll results.
    // * Phase 1 of the turn: Selects a tile using the given dice results.
    // *
    // * @return Returns true if a tile was successfully chosen, false otherwise.
    // */
    // public boolean chooseTile(Tile tile, FacadeSheet facadeSheet) {
    // // Analyze the color of the tile
    // Colour colour = tile.getColor();

    // // The number of that colored dice required to get the tile
    // int requiredAmount = tile.name.charAt(1) - '0';

    // // Check if the tile is in finite use area and has already been used
    // boolean isFinite = requiredAmount > 3;
    // if (isFinite && facadeSheet.isUsed(tile.getX(), tile.getY())) {
    // return false;
    // }

    // // Check if the current player has a sufficient number of dice
    // if (diceResult.checkAmount(colour, requiredAmount)) {

    // // Check if the tile is in finite use area, mark that position
    // if (isFinite) {
    // facadeSheet.use(tile.getX(), tile.getY());
    // }
    // return true;
    // }
    // return false;
    // }

}