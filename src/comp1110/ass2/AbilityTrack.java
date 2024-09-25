package comp1110.ass2;

import java.util.Map;

public enum AbilityTrack {

    RED('R', new boolean[9],
            Map.of(0, AbilityType.PLUS, 1, AbilityType.STAR, 2, AbilityType.PLUS, 3, AbilityType.STAR,
                    4, AbilityType.STAR, 5, AbilityType.STAR, 8, AbilityType.GET2POINTS)),
    BLUE('B', new boolean[9],
            Map.of(0, AbilityType.PLUS, 1, AbilityType.STAR, 3, AbilityType.STAR, 4, AbilityType.PLUS,
                    5, AbilityType.STAR, 8, AbilityType.GET2POINTS)),
    PURPLE('P', new boolean[9],
            Map.of(0, AbilityType.PLUS, 2, AbilityType.STAR, 3, AbilityType.PLUS, 4, AbilityType.STAR,
                    6, AbilityType.STAR, 8, AbilityType.GET2POINTS)),
    GREEN('G', new boolean[9],
            Map.of(0, AbilityType.PLUS, 3, AbilityType.STAR, 4, AbilityType.PLUS, 6, AbilityType.STAR,
                    7, AbilityType.STAR, 8, AbilityType.GET2POINTS)),
    YELLOW('Y', new boolean[9],
            Map.of(0, AbilityType.PLUS, 2, AbilityType.STAR, 3, AbilityType.PLUS, 5, AbilityType.STAR,
                    6, AbilityType.STAR, 8, AbilityType.GET2POINTS));

    public enum AbilityType {
        STAR, PLUS, GET2POINTS
    }

    private char color;
    private boolean[] track;
    private Map<Integer, AbilityType> specialAbilities; //The index of array and its special ability

    /**
     * Constructor to create an ability track with the specified color, track status, and special abilities.
     * @param color The color of the ability track
     * @param track The status of the ability track; each element means whether the section is activated
     * @param specialAbilities The integers associate with their corresponding ability types
     */
    AbilityTrack(char color, boolean[] track, Map<Integer, AbilityType> specialAbilities) {
        this.color = color;
        this.track = track;
        this.specialAbilities = specialAbilities;
    }

    /**
     * Checks if a specific index in the track has been unlocked.
     *
     * @param index The index to check in the ability track.
     * @return Returns true if the section at the given index is unlocked, false otherwise.
     */
    public boolean isUnlocked(int index) {
        return false;
    }

    /**
     * Checks if the ability track is full.
     * If the track is full, the player gains two additional points.
     *
     * @return Returns true if the ability track is completely filled, false otherwise.
     */
    public boolean isFull() {
        return false;
    }
}
