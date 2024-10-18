package comp1110.ass2.action.impl;

import comp1110.ass2.Game;
import comp1110.ass2.GameLogger;
import comp1110.ass2.action.InstantActionLogic;
import comp1110.ass2.action.UIContext;
import comp1110.ass2.component.BuildContext;
import comp1110.ass2.component.Player;
import comp1110.ass2.component.PlayerSheet;
import comp1110.ass2.component.ResourceTracker;

public class DrawFacadeAction implements InstantActionLogic {
    @Override
    public boolean ableToExecute(Game game, Player player, PlayerSheet playerSheet, UIContext context) {
        return context.buildContext.isChanged() && context.buildContext.getValue().isPresent();
    }

    @Override
    public boolean execute(Game game, Player player, PlayerSheet playerSheet, UIContext context) {
        BuildContext buildContext = context.buildContext.getValue().get();
        if (playerSheet.getBuilding().isValidPlace(buildContext)
        && playerSheet.getFacadeSheet().use(buildContext.getTile())) {
            ResourceTracker reward = playerSheet.getBuilding().draw(buildContext);
            player.getResource().add(reward);
            
            int bonus = player.getAppliedBonusCount(buildContext.getTile().getColor());
            if (!playerSheet.getDiceRolls().setSelectionByTile(buildContext.getTile(), bonus))
                GameLogger.getLogger().error("Selected tile doesn't match dice roll");
            return true;
        } else {
            return false;
        }
    }
}
