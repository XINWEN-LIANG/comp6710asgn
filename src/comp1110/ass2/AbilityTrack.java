package comp1110.ass2;

public enum AbilityTrack {
    ;
    private char color; // The color associated with this ability track
    private boolean[] track; // An array representing the track's progress

    /**
     * Checks if the symbols (star or plus) have been unlocked on this ability track.
     *
     * @return Returns true if any special symbols (like stars or plus signs) have been unlocked, false otherwise.
     */
    public boolean isUnlocked(){
        return false;
    }

    /**
     * Checks if the ability track is full.
     * If the track is full, the player gains two additional points.
     *
     * @return Returns true if the ability track is completely filled, false otherwise.
     */
    public boolean isFull(){
        return false;
    }
}
