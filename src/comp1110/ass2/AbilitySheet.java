package comp1110.ass2;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import comp1110.ass2.configuration.AbilitySheetConfig;
import comp1110.ass2.util.Functions;

public class AbilitySheet {
    Map<GameColor, AbilityTrack> coloredTrack = new HashMap<>();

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

    public ResourceTracker advanceAbility(GameColor selectedColor, int count) {
        if (!this.coloredTrack.keySet().contains(selectedColor))
            return null;
        AbilityTrack track = this.coloredTrack.get(selectedColor);
        // advance at most <count> times, if the remain cells are less than <count>
        // they would all be used
        ResourceTracker finalReward = new ResourceTracker();
        for (int i = 0; i < count; i++) {
            AbilityTrack.CellType cellType = track.stepOneCell();
            if (cellType == null)
                continue;
            switch (cellType) {
                case BONUS:
                    finalReward.bonus += 1;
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

    public ResourceTracker advanceAbility(GameColor selectedColor) {
        return this.advanceAbility(selectedColor, 1);
    }

}
