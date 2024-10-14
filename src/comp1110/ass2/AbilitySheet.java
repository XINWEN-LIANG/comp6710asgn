package comp1110.ass2;

import java.util.Map;
import java.util.HashMap;
import java.util.List;
import java.util.Arrays;

public class AbilitySheet {
    Map<GameColor, AbilityTrack> coloredTrack = new HashMap<>();

    public AbilitySheet(List<AbilityTrack> tracks, List<GameColor> trackColor) {
        int arrayLength = Math.min(tracks.size(), trackColor.size());
        for (int index = 0; index < arrayLength; index++) {
            this.coloredTrack.put(trackColor.get(index), tracks.get(index));
        }
    }

    public AbilitySheet(AbilityTrack[] tracks, GameColor[] trackColor) {
        this(Arrays.asList(tracks), Arrays.asList(trackColor));
    }

    public Reward advanceAbility(GameColor selectedColor, int Count){
        
    }
}
