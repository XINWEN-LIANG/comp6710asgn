package comp1110.ass2;

import java.util.Map;
import java.util.HashMap;
import java.util.List;
import java.util.Arrays;

public class Reward {
    public Map<AbilityType, Integer> abilityAmount = initAbilityAmountMap();
    public int score = 0;
    public int bonus = 0;

    private static Map<AbilityType, Integer> initAbilityAmountMap() {
        Map<AbilityType, Integer> map = new HashMap<>();
        for (AbilityType type : AbilityType.values()) {
            map.put(type, 0);
        }
        return map;
    }
}
