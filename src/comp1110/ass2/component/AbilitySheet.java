package comp1110.ass2.component;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import comp1110.ass2.configuration.AbilitySheetConfig;
import comp1110.ass2.util.Functions;

/**
 * Represents the ability sheet for a player, tracking the progression on different ability tracks.
 */
public class AbilitySheet {
    Map<GameColor, AbilityTrack> coloredTrack = new HashMap<>();

    /**
     * Construct an AbilitySheet using a list of ability tracks and their corresponding colors.
     * @param tracks The list of ability tracks.
     * @param trackColor The list of colors corresponding to each ability track.
     */
    public AbilitySheet(List<AbilityTrack> tracks, List<GameColor> trackColor) {
        int arrayLength = Math.min(tracks.size(), trackColor.size());
        for (int index = 0; index < arrayLength; index++) {
            this.coloredTrack.put(trackColor.get(index), tracks.get(index).cloneTrack());
        }
    }

    public AbilitySheet(AbilityTrack[] tracks, GameColor[] trackColor) {
        this(Arrays.asList(tracks), Arrays.asList(trackColor));
    }

    public AbilitySheet(AbilitySheetConfig config) {
        this(config.getTracks(), config.getTrackColor());
    }

    public AbilityTrack getTrackByColor(GameColor color){
        return this.coloredTrack.getOrDefault(color, null);
    }

    public Set<GameColor> getAbilityColorSet(){
        return this.coloredTrack.keySet();
    }

    /**
     * Advance the specified ability track by a given number of steps
     * @param selectedColor The color of the track to advance
     * @param count The number of cells to advance on the track
     * @return A ResourceTracker containing the rewards gained from advancing the track
     */
    public ResourceTracker advanceAbility(GameColor selectedColor, int count) {
        // Check if the selected color is in the map
        if (!this.coloredTrack.keySet().contains(selectedColor))
            return null;
        AbilityTrack track = this.coloredTrack.get(selectedColor);
        // advance at most <count> times, if the remain cells are less than <count>
        // they would all be used
        ResourceTracker finalReward = new ResourceTracker();
        for (int i = 0; i < count; i++) {
            // Advance one cell on the track
            AbilityTrack.CellType cellType = track.stepOneCell();
            // If no more cells are available, skip
            if (cellType == null)
                continue;
            switch (cellType) {
                case BONUS:
                    GameColor color = track.getColor();
                    finalReward.getBonusMap().merge(color, 1, Functions.INT_ADD);
                    break;
                case ABILITY:
                    AbilityType ability = track.getAbilityType();
                    finalReward.getAbilityAmountMap().merge(ability, 1, Functions.INT_ADD);
                    break;
                case GET_2_POINTS:
                    finalReward.score += 2;
                    break;
                default:
                    break;
            }
        }
        return finalReward;
    }

    /**
     * Advances the specified ability track by one step.
     * @param selectedColor The color of the track to advance.
     * @return A ResourceTracker object containing the rewards gained from advancing the track.
     */
    public ResourceTracker advanceAbility(GameColor selectedColor) {
        return this.advanceAbility(selectedColor, 1);
    }

}
