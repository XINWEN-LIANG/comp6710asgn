package comp1110.ass2;

import comp1110.ass2.gui.Colour;

import java.util.Map;

public enum AbilityTrack {

    RED(Colour.RED, new boolean[9],
            Map.of(0, AbilityType.PLUS, 1, AbilityType.REROLL, 2, AbilityType.PLUS, 3, AbilityType.REROLL,
                    4, AbilityType.REROLL, 5, AbilityType.REROLL, 8, AbilityType.GET2POINTS)),
    BLUE(Colour.BLUE, new boolean[9],
            Map.of(0, AbilityType.PLUS, 1, AbilityType.NO_X, 3, AbilityType.NO_X, 4, AbilityType.PLUS,
                    5, AbilityType.NO_X, 8, AbilityType.GET2POINTS)),
    PURPLE(Colour.PURPLE, new boolean[9],
            Map.of(0, AbilityType.PLUS, 2, AbilityType.ONE_X, 3, AbilityType.PLUS, 4, AbilityType.ONE_X,
                    6, AbilityType.ONE_X, 8, AbilityType.GET2POINTS)),
    GREEN(Colour.GREEN, new boolean[9],
            Map.of(0, AbilityType.PLUS, 3, AbilityType.COLORCHANGE, 4, AbilityType.PLUS, 6, AbilityType.COLORCHANGE,
                    7, AbilityType.COLORCHANGE, 8, AbilityType.GET2POINTS)),
    YELLOW(Colour.YELLOW, new boolean[9],
            Map.of(0, AbilityType.PLUS, 2, AbilityType.USEAGAIN, 3, AbilityType.PLUS, 5, AbilityType.USEAGAIN,
                    6, AbilityType.USEAGAIN, 8, AbilityType.GET2POINTS));

    public enum AbilityType {
        PLUS, GET2POINTS, REROLL, NO_X, ONE_X, COLORCHANGE, USEAGAIN
    }

    private Colour color;
    private boolean[] track;
    private Map<Integer, AbilityType> specialAbilities; //The index of array and its special ability

    /**
     * Constructor to create an ability track with the specified color, track status, and special abilities.
     * @param color The color of the ability track
     * @param track The status of the ability track; each element means whether the section is activated
     * @param specialAbilities The integers associate with their corresponding ability types
     */
    AbilityTrack(Colour color, boolean[] track, Map<Integer, AbilityType> specialAbilities) {
        this.color = color;
        this.track = track;
        this.specialAbilities = specialAbilities;
    }

    /**
     * Sets the track status for this ability track.
     *
     * @param track The new track status to set.
     */
    public void setTrack(boolean[] track) {
        if (track != null && track.length == this.track.length) {
            System.arraycopy(track, 0, this.track, 0, track.length);
        }
    }

    /**
     * Checks if a specific index in the track has been unlocked.
     *
     * @param index The index to check in the ability track.
     * @return Returns true if the section at the given index is unlocked, false otherwise.
     */
    public boolean isUnlocked(Colour color, int index) {
        AbilityTrack selectedTrack = AbilityTrack.valueOf(color.name()); // Identify the selected color ability track
        return selectedTrack.track[index];
    }

    /**
     * Checks if the ability track is full.
     * If the track is full, the player gains two additional points.
     *
     * @return Returns true if the ability track is completely filled, false otherwise.
     */
    public boolean isFull() {
        for (int i = 0; i < track.length; i++) {
            if (track[i] == true){
                return true;
            }
        }
        return false;
    }
}