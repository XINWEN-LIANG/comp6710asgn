package comp1110.ass2.connector;

import comp1110.ass2.action.Action;
import comp1110.ass2.action.ActionType;
import comp1110.ass2.util.BiMap;

public class ActionConnector {
    private static final BiMap<ActionType, String> ACTION_BI_MAP = initializeActionMap();

    private static BiMap<ActionType, String> initializeActionMap() {
        BiMap<ActionType, String>  map = new BiMap<>();

        map.put(Action.NONE.getActionType(), "None");
        map.put(Action.PASS.getActionType(), "Pass");
        map.put(Action.NEXT.getActionType(), "Next");
        map.put(Action.CANCEL.getActionType(), "Cancel");

        map.put(Action.ROLL_DICE.getActionType(), "Roll Dice");
        map.put(Action.CHOOSE_DICE.getActionType(), "Choose Dice");
        map.put(Action.CHOOSE_FACADE.getActionType(), "Choose Facade");
        map.put(Action.DRAW_FACADE.getActionType(), "Draw Facade");
        map.put(Action.DICE_BONUS.getActionType(), "Dice Bonus");
        map.put(Action.GAIN_ABILITY.getActionType(), "Gain Ability");

        map.put(Action.COA_ONE_O.getActionType(), "One O (COA)");
        map.put(Action.COA_GAIN_ABILITY.getActionType(), "Gain Ability (COA)");

        map.put(Action.ABILITY_REROLL_DICE.getActionType(), "Reroll");
        map.put(Action.ABILITY_COLOR_CHANGE.getActionType(), "Change Color");
        map.put(Action.ABILITY_NO_X.getActionType(), "No X");
        map.put(Action.ABILITY_USE_AGAIN.getActionType(), "Use Again");
        map.put(Action.ABILITY_ONE_X.getActionType(), "One X");
        
        return map;
    }
    
    public static Action ui2GameAction(String uiName) {
        return Action.getAction(ACTION_BI_MAP.getKey(uiName));
    }
    
    public static String game2UIAction(Action action) {
        return ACTION_BI_MAP.get(action.getActionType());
    }
}
