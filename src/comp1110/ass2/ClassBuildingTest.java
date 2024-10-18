package comp1110.ass2;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

import comp1110.ass2.component.*;

import java.util.*;

public class ClassBuildingTest {

    @Test
    public void testBuildingInitialization() {
        int width = 5;
        int height = 9;
        int[] coaColumn = {1, 3};
        int[] coaRow = {1, 3, 5};

        Building building = new Building(width, height, coaColumn, coaRow);

        assertEquals(width, building.getWidth());
        assertEquals(height, building.getHeight());

        Building.Type[][] buildingGrid = building.getBuildingState();
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                assertEquals(Building.Type.EMPTY, buildingGrid[y][x]);
            }
        }

        GameColor[][] buildingColor = building.getBuildingColor();
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                assertEquals(GameColor.WHITE, buildingColor[y][x]);
            }
        }
    }


    @Test
    public void testIsValidPlace() {
        int width = 5;
        int height = 9;
        int[] coaColumn = {1, 3};
        int[] coaRow = {1, 3, 5};

        Building building = new Building(width, height, coaColumn, coaRow);

        // a single tile
        FacadeTile tile = FacadeTile.S1O;

        // place on (2,0) without rotation
        BuildContext contextValid = new BuildContext(tile, 2, 0, BuildContext.Rotation.NO_ROTATION);
        assertTrue(building.isValidPlace(contextValid));

        // check out of bounds
        BuildContext contextOutOfBounds = new BuildContext(tile, -1, 0, BuildContext.Rotation.NO_ROTATION);
        assertFalse(building.isValidPlace(contextOutOfBounds));

        // check overlap
        Building.Type[][] buildingState = building.getBuildingState();
        buildingState[0][2] = Building.Type.O;
        assertFalse(building.isValidPlace(contextValid));

        // check valid support
        BuildContext contextSupported = new BuildContext(tile, 2, 1, BuildContext.Rotation.NO_ROTATION);
        assertTrue(building.isValidPlace(contextSupported));

        // check no support
        BuildContext contextNotSupported = new BuildContext(tile, 2, 2, BuildContext.Rotation.NO_ROTATION);
        assertFalse(building.isValidPlace(contextNotSupported));
    }


    @Test
    public void testDraw() {
        int width = 5;
        int height = 9;
        int[] coaColumn = {1, 3};
        int[] coaRow = {1, 3, 5};

        Building building = new Building(width, height, coaColumn, coaRow);

        // P2:
        // {1}
        // {1}
        FacadeTile tile = FacadeTile.P2;

        // draw on (1,0)
        BuildContext context = new BuildContext(tile, 1, 0, BuildContext.Rotation.NO_ROTATION);
        assertTrue(building.isValidPlace(context));

        ResourceTracker reward = building.draw(context);

        Building.Type[][] buildingState = building.getBuildingState();
        GameColor[][] buildingColor = building.getBuildingColor();

        // check if grid is updated
        assertEquals(Building.Type.O, buildingState[0][1]);
        assertEquals(Building.Type.O, buildingState[1][1]);

        // check color
        assertEquals(tile.getColor(), buildingColor[0][1]);
        assertEquals(tile.getColor(), buildingColor[1][1]);

        // score is 0 since no rows or cols are filled
        assertEquals(0, reward.score);
        assertEquals(0, reward.redeemCOACount);

        // fully fill in row 0
        FacadeTile singleTile = FacadeTile.S1O;

        BuildContext context1 = new BuildContext(singleTile, 0, 0, BuildContext.Rotation.NO_ROTATION);
        BuildContext context2 = new BuildContext(singleTile, 2, 0, BuildContext.Rotation.NO_ROTATION);
        BuildContext context3 = new BuildContext(singleTile, 3, 0, BuildContext.Rotation.NO_ROTATION);
        BuildContext context4 = new BuildContext(singleTile, 4, 0, BuildContext.Rotation.NO_ROTATION);

        assertTrue(building.isValidPlace(context1));
        building.draw(context1);

        assertTrue(building.isValidPlace(context2));
        building.draw(context2);

        assertTrue(building.isValidPlace(context3));
        building.draw(context3);

        assertTrue(building.isValidPlace(context4));
        building.draw(context4);

        // row 0 is fully filled
        assertTrue(building.isRowFilled(0));
        assertTrue(building.isRowOnlyO(0));

        // check score
        ResourceTracker finalReward = new ResourceTracker();
        if (building.isRowFilled(0)) {
            if (building.isRowOnlyO(0)) {
                finalReward.score += 2;
            } else {
                finalReward.score += 1;
            }
            if (building.isCoatsOfArmsRow(0)) {
                finalReward.redeemCOACount += 1;
            }
        }
        assertEquals(2, finalReward.score); // row 0 is fully filled
        assertEquals(0, finalReward.redeemCOACount);
    }
}
