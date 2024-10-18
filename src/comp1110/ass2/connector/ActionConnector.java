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
        // TODO: add all registry to map
        return map;
    }
    
    public static Action ui2GameAction(String uiName) {
        return Action.getAction(ACTION_BI_MAP.getKey(uiName));
    }
    
    public static String game2UIAction(Action action) {
        return action.getActionType().id();
        // TODO: add all registry to map
        // return ACTION_BI_MAP.get(action.getActionType());
    }
}
