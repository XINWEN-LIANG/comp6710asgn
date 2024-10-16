package comp1110.ass2;

import java.util.Arrays;

public class AbilityTrack implements Cloneable {
    public enum CellType {
        EMPTY, BONUS, ABILITY, GET_2_POINTS;
    }

    GameColor color;
    int trackLength;
    CellType[] cell;
    AbilityType abilityType;
    int reachedIndex;

    AbilityTrack(GameColor color, CellType[] cellDefinition, AbilityType gainAbilityType) {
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

    public boolean hasNextCell() {
        return this.reachedIndex < this.trackLength - 1;
    }

    public CellType stepOneCell() {
        if (this.hasNextCell()) {
            this.reachedIndex++;
            return this.cell[this.reachedIndex];
        }
        return null;
    }

    public int getRemainCells(CellType type) {
        int count = 0;
        for (int index = this.reachedIndex + 1; this.reachedIndex < this.trackLength; index++) {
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

    public AbilityType getAbilityType() {
        return this.abilityType;
    }

    @Override
    protected Object clone() {
        return this.cloneTrack();
    }

    protected AbilityTrack cloneTrack() {
        AbilityTrack newTrack = new AbilityTrack(this.color, this.cell, this.abilityType);
        newTrack.reachedIndex = this.reachedIndex;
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