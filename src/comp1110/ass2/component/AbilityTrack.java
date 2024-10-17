package comp1110.ass2.component;

import java.util.Arrays;

public class AbilityTrack implements Cloneable {

    public enum CellType {
        // Enum representing different types of cells on an ability track
        EMPTY, BONUS, ABILITY, GET_2_POINTS;
    }

    GameColor color;
    int trackLength;
    CellType[] cell;
    AbilityType abilityType;
    int reachedIndex;

    public AbilityTrack(GameColor color, CellType[] cellDefinition, AbilityType gainAbilityType) {
        this.color = color;
        this.trackLength = cellDefinition.length;
        this.cell = Arrays.copyOf(cellDefinition, cellDefinition.length);
        this.abilityType = gainAbilityType;
        this.reachedIndex = -1;
    }

    // RED(Colour.RED, new boolean[9],
    // Map.of(0, AbilityType.PLUS, 1, AbilityType.REROLL, 2, AbilityType.PLUS, 3,
    // AbilityType.REROLL,
    // 4, AbilityType.REROLL, 5, AbilityType.REROLL, 8, AbilityType.GET2POINTS)),
    // BLUE(Colour.BLUE, new boolean[9],
    // Map.of(0, AbilityType.PLUS, 1, AbilityType.NO_X, 3, AbilityType.NO_X, 4,
    // AbilityType.PLUS,
    // 5, AbilityType.NO_X, 8, AbilityType.GET2POINTS)),
    // PURPLE(Colour.PURPLE, new boolean[9],
    // Map.of(0, AbilityType.PLUS, 2, AbilityType.ONE_X, 3, AbilityType.PLUS, 4,
    // AbilityType.ONE_X,
    // 6, AbilityType.ONE_X, 8, AbilityType.GET2POINTS)),
    // GREEN(Colour.GREEN, new boolean[9],
    // Map.of(0, AbilityType.PLUS, 3, AbilityType.COLORCHANGE, 4, AbilityType.PLUS,
    // 6, AbilityType.COLORCHANGE,
    // 7, AbilityType.COLORCHANGE, 8, AbilityType.GET2POINTS)),
    // YELLOW(Colour.YELLOW, new boolean[9],
    // Map.of(0, AbilityType.PLUS, 2, AbilityType.USEAGAIN, 3, AbilityType.PLUS, 5,
    // AbilityType.USEAGAIN,
    // 6, AbilityType.USEAGAIN, 8, AbilityType.GET2POINTS));

    /**
     * Check if there are any cells left to advance to.
     * @return True if there are cells remaining on the track, false otherwise.
     */
    public boolean hasNextCell() {
        return this.reachedIndex < this.trackLength - 1;
    }

    /**
     * Let the player reach next cell on the ability track, if possible.
     * @return The cell that has been reached
     */
    public CellType stepOneCell() {
        if (this.hasNextCell()) {
            this.reachedIndex++; // Add the reached index
            return this.cell[this.reachedIndex]; // Return the type of the new reached cell
        }
        return null;
    }

    /**
     * Get the number of remaining cells of a specific type that have not been reached.
     * @param type The type of cells to count.
     * @return The number of remaining cells of the given type.
     */
    public int getRemainCells(CellType type) {
        int count = 0; // Initialize count of remaining cells of the given type
        for (int index = this.reachedIndex + 1; this.reachedIndex < this.trackLength; index++) {
            // Count the remaining cells of the given type
            if (this.cell[index] == type)
                count++;
        }
        return count;
    }

    public GameColor getColor() {
        return this.color;
    }

    public int getReachedIndex() {
        return this.reachedIndex;
    }

    public int getTrackLength() {
        return this.trackLength;
    }

    /**
     * Get the type of special ability associated with this track.
     * @return The ability type associated with the track.
     */
    public AbilityType getAbilityType() {
        return this.abilityType;
    }

    @Override
    protected Object clone() {
        return this.cloneTrack();
    }

    /**
     * Creates a deep copy of the current ability track.
     * @return A new AbilityTrack object with the same properties as the current track.
     */
    protected AbilityTrack cloneTrack() {
        // Create a new AbilityTrack with the same color, cells, and ability type
        AbilityTrack newTrack = new AbilityTrack(this.color, this.cell, this.abilityType);
        newTrack.reachedIndex = this.reachedIndex; // Set the progress to match the current track
        return newTrack;
    }

    /**
     * Checks if a specific index in the track has been unlocked.
     *
     * @param index The index to check in the ability track.
     * @return Returns true if the section at the given index is unlocked, false
     *         otherwise.
     */
    // @Deprecated
    // public boolean isUnlocked(Colour color, int index) {
    // AbilityTrack selectedTrack = AbilityTrack.valueOf(color.name()); // Identify
    // the selected color ability track
    // return selectedTrack.track[index];
    // }

    /**
     * Checks if the ability track is full.
     * If the track is full, the player gains two additional points.
     *
     * @return Returns true if the ability track is completely filled, false
     *         otherwise.
     */
    // @Deprecated
    // public boolean isFull() {
    // for (int i = 0; i < track.length; i++) {
    // if (track[i] == true) {
    // return true;
    // }
    // }
    // return false;
    // }
}