package comp1110.ass2.action;

import comp1110.ass2.component.AbilityType;
import comp1110.ass2.util.BiMap;

public class ActionUtil {
    public static final BiMap<AbilityType, Action> ABILITY_MAP = initAbilityMap();

    private static BiMap<AbilityType, Action> initAbilityMap() {
        BiMap<AbilityType, Action> map = new BiMap<>();

        map.put(AbilityType.REROLL, Action.ABILITY_REROLL_DICE);
        map.put(AbilityType.NO_X, Action.ABILITY_NO_X);
        map.put(AbilityType.ONE_X, Action.ABILITY_ONE_X);
        map.put(AbilityType.COLOR_CHANGE, Action.ABILITY_COLOR_CHANGE);
        return map;
    }

    public static Action mapAbilityToAction(AbilityType ability) {
        return ABILITY_MAP.get(ability);
    }
}
