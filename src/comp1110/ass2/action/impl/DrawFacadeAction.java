package comp1110.ass2.action.impl;

import comp1110.ass2.Game;
import comp1110.ass2.GameLogger;
import comp1110.ass2.action.InstantActionLogic;
import comp1110.ass2.action.UIContext;
import comp1110.ass2.component.AbilityType;
import comp1110.ass2.component.BuildContext;
import comp1110.ass2.component.Player;
import comp1110.ass2.component.PlayerSheet;
import comp1110.ass2.component.ResourceTracker;
import comp1110.ass2.util.Functions;

public class DrawFacadeAction implements InstantActionLogic {
    @Override
    public boolean ableToExecute(Game game, Player player, PlayerSheet playerSheet, UIContext context) {
        if (!context.buildContext.isChanged() || !context.buildContext.getValue().isPresent())
            return false;

        BuildContext buildContext = context.buildContext.getValue().get();
        if (playerSheet.getFacadeSheet().getRemainCount(buildContext.getTile()) == 0) {
            GameLogger.getLogger().error(player.toString() + " selected a used up tile.");
            return false;
        }

        if (!buildContext.hasX() && player.getResource().getAbilityAmountMap().get(AbilityType.NO_X) <= 0) {
            GameLogger.getLogger()
                    .error(player.toString() + " doesn't have enough points to use ability 'No X'.");
            return false;
        }

        if (!playerSheet.getBuilding().isValidPlace(buildContext)) {
            GameLogger.getLogger().error(player.toString() + " selected an invalid place.");
            return false;
        }

        return true;
    }

    @Override
    public boolean execute(Game game, Player player, PlayerSheet playerSheet, UIContext context) {
        BuildContext buildContext = context.buildContext.getValue().get();
        if (!playerSheet.getBuilding().isValidPlace(buildContext))
            return false;

        if (!playerSheet.getFacadeSheet().use(buildContext.getTile()))
            return false;

        if (!buildContext.hasX() && player.getResource().getAbilityAmountMap().get(AbilityType.NO_X) > 0)
            // use NO_X abliity
            player.getResource().getAbilityAmountMap().merge(AbilityType.NO_X, 1, Functions.INT_MINUS);

        int bonus = player.getAppliedBonusCount(buildContext.getTile().getColor());
        if (!player.isBuildNoCost()
                && !playerSheet.getDiceRolls().setSelectionByTile(buildContext.getTile(), bonus))
            GameLogger.getLogger().error("Selected tile doesn't match dice roll");

        ResourceTracker reward = playerSheet.getBuilding().draw(buildContext);
        player.getResource().add(reward);
        context.buildContext.setUnchanged();
        return true;
    }
}
