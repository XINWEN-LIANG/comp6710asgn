package comp1110.ass2.action;

import comp1110.ass2.Game;
import comp1110.ass2.component.FacadeSheet;
import comp1110.ass2.component.Player;
import comp1110.ass2.component.PlayerSheet;
import comp1110.ass2.component.Tile;
import comp1110.ass2.gui.Colour;

public class ChooseFacadeAction implements ActionLogic {

    @Override
    public boolean execute(Game game, Player player, PlayerSheet playerSheet, UIContext context) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'execute'");
    }

    @Override
    public boolean ableToExecute(Game game, Player player, PlayerSheet playerSheet, UIContext context) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'ableToExecute'");
    }

    @Override
    public boolean isRunning(Game game, Player player, PlayerSheet playerSheet, UIContext context) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'isRunning'");
    }

    @Override
    public boolean ableToStepNext(Game game, Player player, PlayerSheet playerSheet, UIContext context) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'ableToStepNext'");
    }

    @Override
    public boolean stepNext(Game game, Player player, PlayerSheet playerSheet, UIContext context) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'stepNext'");
    }

    @Override
    public boolean abort(Game game, Player player, PlayerSheet playerSheet, UIContext context) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'abort'");
    }

    // /**
    //  * Choose a tile based on the dice roll results.
    //  * Phase 1 of the turn: Selects a tile using the given dice results.
    //  *
    //  * @return Returns true if a tile was successfully chosen, false otherwise.
    //  */
    // public boolean chooseTile(Tile tile, FacadeSheet facadeSheet) {
    //     // Analyze the color of the tile
    //     Colour colour = tile.getColor();

    //     // The number of that colored dice required to get the tile
    //     int requiredAmount = tile.name.charAt(1) - '0';

    //     // Check if the tile is in finite use area and has already been used
    //     boolean isFinite = requiredAmount > 3;
    //     if (isFinite && facadeSheet.isUsed(tile.getX(), tile.getY())) {
    //         return false;
    //     }

    //     // Check if the current player has a sufficient number of dice
    //     if (diceResult.checkAmount(colour, requiredAmount)) {

    //         // Check if the tile is in finite use area, mark that position
    //         if (isFinite) {
    //             facadeSheet.use(tile.getX(), tile.getY());
    //         }
    //         return true;
    //     }
    //     return false;
    // }

    
}