package comp1110.ass2;

import java.util.Arrays;
import java.util.List;

import comp1110.ass2.util.Tuple;

public class Building {
    public enum Type {
        EMPTY, X, O
    }
    int width;
    int height;
    Type[][] buildingGrid;
    int[] coatsOfArmsColumn;
    int[] coatsOfArmsRow;

    // ^ y
    // |
    // |
    // +------> x

    public Building(int width, int height, int[] coaColumn, int[] coaRow){
        this.width = width;
        this.height = height;
        this.buildingGrid = new Type[height][width];
        for (Type[] row : this.buildingGrid) {
            Arrays.fill(row, Type.EMPTY);
        }
        this.coatsOfArmsColumn = Arrays.copyOf(coaColumn, coaColumn.length);
        this.coatsOfArmsRow = Arrays.copyOf(coaRow, coaRow.length);
    }

    public boolean isValidPlace(BuildContext build){
        List<Tuple<Integer, Integer>> occupation = build.getOccupationList();

        // check within border
        for (Tuple<Integer,Integer> pos : occupation) {
            int x = pos.getItemA();
            int y = pos.getItemB();
            if (x < 0 || x >= this.width || y < 0 || y >= this.height)
            return false;
        }

        // TODO: check overlap

        // TODO: check support
    }

    public ResourceTracker draw(BuildContext build){

    }
}
