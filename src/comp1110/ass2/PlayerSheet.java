package comp1110.ass2;

import java.util.List;
import static comp1110.ass2.AbilityTrack.*;

public class PlayerSheet {
    char[][] building;
    AbilityTrack[] abilityTracks;
    int score;

    /**
     * Constructor to create the player sheet.
     */
    public PlayerSheet() {
        this.building = new char[9][5];
        this.template();
        this.abilityTracks = new AbilityTrack[]{
                RED, BLUE, PURPLE, GREEN, YELLOW
        };
        this.score = 0;
    }

    /**
     * Use a template to overwrite current building with B3 and G4L
     */
    private void template() {
        for (int i = 0; i < building.length; i++) {
            for (int j = 0; j < building[i].length; j++) {
                building[i][j] = ' ';
            }
        }
        //According to the D2C requirements to put B3
        building[8][0] = 'X';
        building[7][0] = 'O';
        building[8][1] = 'O';
        //According to the D2C requirements to put G4L
        building[7][3] = 'O';
        building[8][4] = 'X';
        building[7][4] = 'O';
        building[6][4] = 'O';
    }

    public char[][] getBuilding() {
        return building;
    }

    /**
     * Adds the specified score to the player's total score on the scoring track.
     *
     * @param index The score to add to the player's total. //FIXME
     */
    public void addScore(char[][] building, int index) {
        // 普通情况：某一行/列满了就加分
        // 特殊情况1：只有o
        int scoreToAdd = 0;
        boolean isRow = building[index].length == 5;

        this.score += scoreToAdd;
    }

    /**
     * Marks the ability track for a specific color as unlocked or progressed.
     *
     * @param color The color of the ability track to be marked.
     */
    public void markAbilityTracks(char color) {
    }

    /**
     * Marks a grid with an 'X' in a drawn facade, other grid in facade are 'O'
     *
     * @param x The x-coordinate of the grid to mark.
     * @param y The y-coordinate of the grid to mark.
     */
    public void markX(int x, int y) {
    }

    /**
     * Ability: No X
     * Fill the entire shape with 'O's, i.e., without 'X'
     */
    public void noX() {
        // 将X抹掉以后，再调用一次addScore();
    }

    /**
     * Ability: One X
     * Marks a specific with an 'X' legally.
     */
    public void oneX() {
    }
}