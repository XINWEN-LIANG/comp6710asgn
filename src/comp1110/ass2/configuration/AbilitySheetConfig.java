package comp1110.ass2.configuration;

import java.util.ArrayList;
import java.util.List;

import comp1110.ass2.component.AbilityTrack;
import comp1110.ass2.component.GameColor;

public class AbilitySheetConfig {
    protected List<AbilityTrack> tracks = new ArrayList<>();
    protected List<GameColor> trackColor = new ArrayList<>();

    public List<AbilityTrack> getTracks() {
        return tracks;
    }

    public List<GameColor> getTrackColor() {
        return trackColor;
    }

    public void setTracks(List<AbilityTrack> tracks) {
        this.tracks = tracks;
    }

    public void setTrackColor(List<GameColor> trackColor) {
        this.trackColor = trackColor;
    }
}
