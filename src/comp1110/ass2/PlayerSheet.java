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
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 5; j++) {
                building[i][j] = ' '; // 初始状态为空白
            }
        }
        this.abilityTracks = new AbilityTrack[]{
                RED, BLUE, PURPLE, GREEN, YELLOW
        };
        this.score = 0;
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
    public void markGrid(int x, int y) {
        building[y][x] = 'X';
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