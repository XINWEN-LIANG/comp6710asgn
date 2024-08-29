package comp1110.ass2;

import java.util.List;

public class PlayerSheet {
    char[][] building;
    AbilityTrack abilityTracks;
    int[] scoringTrack;

    /**
     * Adds the specified score to the player's total score on the scoring track.
     *
     * @param score The score to add to the player's total.
     */
    public void addScore(int score){
    }

    /**
     * Marks the ability track for a specific color as unlocked or progressed.
     *
     * @param color The color of the ability track to be marked.
     */
    public void markAbilityTracks(char color){
    }

    /**
     * Marks a grid with an 'X' in a drawn facade
     *
     * @param x The x-coordinate of the grid to mark.
     * @param y The y-coordinate of the grid to mark.
     */
    public void markX(int x, int y){
    }

    /**
     * Marks a grid with 'O's in a drawn facade
     *
     * @param x The x-coordinate of the grid to mark.
     * @param y The y-coordinate of the grid to mark.
     */
    public void markO(int x, int y){
    }

    /**
     * Ability: No X
     * Fill the entire shape with 'O's, i.e., without 'X'
     */
    public void noX(){
    }

    /**
     * Ability: One X
     * Marks a specific with an 'X' legally.
     */
    public void oneX(){
    }
}