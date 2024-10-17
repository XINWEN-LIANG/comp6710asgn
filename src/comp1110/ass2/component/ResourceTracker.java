package comp1110.ass2.component;

import java.util.HashMap;
import java.util.Map;

import comp1110.ass2.util.Functions;

/**
 * Track resources gained by a player
 */
public class ResourceTracker {
    //A map storing the amount of each ability type available to the player
    private Map<AbilityType, Integer> abilityAmount = initAbilityAmountMap();
    public int bonus = 0; // The number of bonus the player has.
    public int score = 0; // Player's current score
    public int redeemCOACount = 0; // The number of coat of arms (CoA) that can be redeemed by the player
    public int choseFacadeChance = 0;


    /**
     * Initializes the ability amount map with all ability types set to zero
     * @return A map with each ability type initialized to zero
     */
    private static Map<AbilityType, Integer> initAbilityAmountMap() {
        Map<AbilityType, Integer> map = new HashMap<>();
        for (AbilityType type : AbilityType.values()) {
            map.put(type, 0);
        }
        return map;
    }

    /**
     * Gets the ability amount map
     * @return A map of ability types and their corresponding counts
     */
    public Map<AbilityType, Integer> getAbilityAmountMap() {
        return this.abilityAmount;
    }

    /**
     * Adds the values from another ResourceTracker to this one
     * @param obj The ResourceTracker object to add to this one
     */
    public void add(ResourceTracker obj){
        for (Map.Entry<AbilityType, Integer> entry : obj.getAbilityAmountMap().entrySet()){
            this.abilityAmount.merge(entry.getKey(), entry.getValue(), Functions.INT_ADD);
            this.bonus += obj.bonus;
            this.score += obj.score;
            this.redeemCOACount += obj.redeemCOACount;
        }
    }
}
