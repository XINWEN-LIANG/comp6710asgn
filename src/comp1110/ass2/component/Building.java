package comp1110.ass2.component;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import comp1110.ass2.configuration.BuildingConfig;
import comp1110.ass2.util.Tuple;

/**
 * Represents the building structure in the game, managing placement, color, and
 * filled state
 */
public class Building {
    /**
     * Enum representing the type of a building grid cell
     */
    public enum Type {
        EMPTY, X, O
    }

    protected int width;
    protected int height;
    protected Type[][] buildingGrid;
    protected GameColor[][] buildingColor;
    protected int[] coatsOfArmsColumn;
    protected int[] coatsOfArmsRow;
    protected boolean[] rowFilled;
    protected boolean[] colFilled;

    // ^ y
    // |
    // |
    // +------> x

    /**
     * Construct a Building with specified dimensions and coats of arms information.
     *
     * @param width     Width of the building
     * @param height    Height of the building
     * @param coaColumn Column positions for coats of arms
     * @param coaRow    Row positions for coats of arms
     */
    public Building(int width, int height, int[] coaColumn, int[] coaRow) {
        this.width = width;
        this.height = height;
        this.buildingGrid = new Type[height][width];
        this.buildingColor = new GameColor[height][width];
        for (Type[] row : this.buildingGrid) {
            Arrays.fill(row, Type.EMPTY); // Initialize as EMPTY
        }
        for (GameColor[] row : this.buildingColor) {
            Arrays.fill(row, GameColor.WHITE); // Initialize color as WHITE
        }
        this.coatsOfArmsColumn = Arrays.copyOf(coaColumn, coaColumn.length);
        this.coatsOfArmsRow = Arrays.copyOf(coaRow, coaRow.length);
    }

    /**
     * Construct a Building from a BuildingConfig object
     * 
     * @param config Configuration object provide width, height, and coat of arms
     *               details
     */
    public Building(BuildingConfig config) {
        this(config.width, config.height, config.getCoaColumn(), config.getCoaRow());
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    // warning: the return object isn't copied
    public Type[][] getBuildingState() {
        return this.buildingGrid;
    }

    // warning: the return object isn't copied
    public GameColor[][] getBuildingColor() {
        return this.buildingColor;
    }

    /**
     * Check if a given placement is valid in the building
     * 
     * @param build The build context containing placement information
     * @return true if the placement is valid, false otherwise
     */
    public boolean isValidPlace(BuildContext build) {
        List<Tuple<Integer, Integer>> occupation = build.getOccupationList();

        // check within border
        int maxY = 0;
        for (Tuple<Integer, Integer> pos : occupation) {
            int x = pos.getItemA();
            int y = pos.getItemB();
            if (x < 0 || x >= this.width || y < 0 || y >= this.height)
                return false;
            maxY = maxY < y ? y : maxY;
        }

        // check overlap
        Map<Integer, Integer> lowestCellMap = new HashMap<>();
        for (Tuple<Integer, Integer> pos : occupation) {
            int x = pos.getItemA();
            int y = pos.getItemB();
            if (this.buildingGrid[y][x] != Type.EMPTY)
                return false;
            if (y < lowestCellMap.getOrDefault(x, maxY + 1))
                lowestCellMap.put(x, y); // Add cells that are at the bottom of the shape
        }

        // check support
        for (Map.Entry<Integer, Integer> pos : lowestCellMap.entrySet()) {
            int x = pos.getKey();
            int y = pos.getValue();
            if (y == 0 || this.buildingGrid[y - 1][x] != Type.EMPTY)
                return true;
        }
        return false;
    }

    /**
     * Check if the specified row has a coat of arms
     * 
     * @param index Row index to check
     * @return true if the row contains a coat of arms, false otherwise
     */
    public boolean isCoatsOfArmsRow(int index) {
        return Arrays.stream(this.coatsOfArmsRow).anyMatch(value -> value == index);
    }

    /**
     * Check if the specified column has a coat of arms
     * 
     * @param index Column index to check
     * @return true if the column contains a coat of arms, false otherwise
     */
    public boolean isCoatsOfArmsColumn(int index) {
        return Arrays.stream(this.coatsOfArmsColumn).anyMatch(value -> value == index);
    }

    /**
     * Check if the specified row is completely filled
     * 
     * @param y Row index to check
     * @return true if the row is filled, false otherwise
     */
    public boolean isRowFilled(int y) {
        boolean allFilled = true;
        for (int x = 0; x < this.width; x++)
            allFilled &= this.buildingGrid[y][x] != Type.EMPTY;
        return allFilled;
    }

    /**
     * Check if the specified column is completely filled
     * 
     * @param x Column index to check
     * @return true if the column is filled, false otherwise
     */
    public boolean isColumnFilled(int x) {
        boolean allFilled = true;
        for (int y = 0; y < this.height; y++)
            allFilled &= this.buildingGrid[y][x] != Type.EMPTY;
        return allFilled;
    }

    /**
     * Check if the specified row is all marked 'O'
     * 
     * @param y Row index to check
     * @return true if the row is only 'O' marked, false otherwise
     */
    public boolean isRowOnlyO(int y) {
        boolean onlyO = true;
        for (int x = 0; x < this.width; x++)
            onlyO &= this.buildingGrid[y][x] == Type.O;
        return onlyO;
    }

    /**
     * Check if the specified column is all marked 'O'
     * 
     * @param x Column index to check
     * @return true if the column is only 'O' marked, false otherwise
     */
    public boolean isColumnOnlyO(int x) {
        boolean onlyO = true;
        for (int y = 0; y < this.height; y++)
            onlyO &= this.buildingGrid[y][x] == Type.O;
        return onlyO;
    }

    /**
     * Draw the tile on the building grid, update the building state, and calculate
     * rewards
     * 
     * @param build The build context containing placement information
     * @return A ResourceTracker object representing any rewards obtained by drawing
     */
    public ResourceTracker draw(BuildContext build) {
        // should check validity before calling draw()
        List<Tuple<Integer, Integer>> occupation = build.getOccupationList();
        for (Tuple<Integer, Integer> pos : occupation) {
            int x = pos.getItemA();
            int y = pos.getItemB();
            // Check if this is the special 'X' position
            if (build.hasX() && x == (build.getPosX() + build.getxPosX())
                    && y == (build.getPosY() + build.getxPosY())) {
                this.buildingGrid[y][x] = Type.X; // Mark 'X'
                this.buildingColor[y][x] = build.getTile().getColor();
            } else {
                // Otherwise mark as 'O'
                this.buildingGrid[y][x] = Type.O;
                this.buildingColor[y][x] = build.getTile().getColor();
            }
        }

        // get region of shape
        Tuple<Integer, Integer> firstCoord = occupation.get(0);
        int maxX = firstCoord.getItemA();
        int maxY = firstCoord.getItemB();
        int minX = maxX;
        int minY = maxY;
        for (int index = 1; index < occupation.size(); index++) {
            int x = occupation.get(index).getItemA();
            int y = occupation.get(index).getItemB();
            // Update the min and max bounds for the occupied area
            minX = x < minX ? x : minX;
            maxX = x > maxX ? x : maxX;
            minY = y < minY ? y : minY;
            maxY = y > maxY ? y : maxY;
        }

        // row / col fill state
        ResourceTracker finalReward = new ResourceTracker();
        for (int x = minX; x < maxX + 1; x++) {
            if (this.isColumnFilled(x)) {
                if (this.isColumnOnlyO(x)) {
                    finalReward.score += 4; // all 'O' column
                } else {
                    finalReward.score += 2; // normal fully filled column
                }
                if (this.isCoatsOfArmsColumn(x)) {
                    finalReward.redeemCOACount += 1; // Count CoA in the filled column
                }
            }
        }
        for (int y = minY; y < maxY + 1; y++) {
            if (this.isRowFilled(y)) {
                if (this.isRowOnlyO(y)) {
                    finalReward.score += 2; // all 'O' row
                } else {
                    finalReward.score += 1; // normal fully filled row
                }
                if (this.isCoatsOfArmsRow(y)) {
                    finalReward.redeemCOACount += 1; // Count CoA in the filled row
                }
            }
        }
        return finalReward;
    }
}
