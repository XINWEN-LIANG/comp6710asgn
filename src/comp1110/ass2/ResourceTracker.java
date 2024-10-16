package comp1110.ass2;

import java.util.HashMap;
import java.util.Map;

import comp1110.ass2.util.Functions;

public class ResourceTracker {
    private Map<AbilityType, Integer> abilityAmount = initAbilityAmountMap();
    public int bonus = 0;
    public int score = 0;
    public int redeemCOACount = 0;

    private static Map<AbilityType, Integer> initAbilityAmountMap() {
        Map<AbilityType, Integer> map = new HashMap<>();
        for (AbilityType type : AbilityType.values()) {
            map.put(type, 0);
        }
        return map;
    }

    public Map<AbilityType, Integer> getAbilityAmountMap() {
        return this.abilityAmount;
    }

    public void add(ResourceTracker obj){
        for (Map.Entry<AbilityType, Integer> entry : obj.getAbilityAmountMap().entrySet()){
            this.abilityAmount.merge(entry.getKey(), entry.getValue(), Functions.INT_ADD);
            this.bonus += obj.bonus;
            this.score += obj.bonus;
            this.redeemCOACount += obj.redeemCOACount;
        }
    }
}
