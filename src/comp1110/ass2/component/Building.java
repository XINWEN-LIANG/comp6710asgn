package comp1110.ass2.component;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import comp1110.ass2.configuration.BuildingConfig;
import comp1110.ass2.util.Tuple;

public class Building {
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

    public Building(int width, int height, int[] coaColumn, int[] coaRow) {
        this.width = width;
        this.height = height;
        this.buildingGrid = new Type[height][width];
        for (Type[] row : this.buildingGrid) {
            Arrays.fill(row, Type.EMPTY);
        }
        for (GameColor[] row : this.buildingColor) {
            Arrays.fill(row, GameColor.WHITE);
        }
        this.coatsOfArmsColumn = Arrays.copyOf(coaColumn, coaColumn.length);
        this.coatsOfArmsRow = Arrays.copyOf(coaRow, coaRow.length);
    }

    public Building(BuildingConfig config) {
        this(config.width, config.height, config.getCoaColumn(), config.getCoaRow());
    }

    // warning: the return object isn't copied
    public Type[][] getBuildingState() {
        return this.buildingGrid;
    }

    // warning: the return object isn't copied
    public GameColor[][] getBuildingColor() {
        return this.buildingColor;
    }

    public boolean isValidPlace(BuildContext build) {
        List<Tuple<Integer, Integer>> occupation = build.getOccupationList();

        // check within border
        for (Tuple<Integer, Integer> pos : occupation) {
            int x = pos.getItemA();
            int y = pos.getItemB();
            if (x < 0 || x >= this.width || y < 0 || y >= this.height)
                return false;
        }

        // check overlap
        List<Tuple<Integer, Integer>> lowestCellList = new ArrayList<>();
        for (Tuple<Integer, Integer> pos : occupation) {
            int x = pos.getItemA();
            int y = pos.getItemB();
            if (this.buildingGrid[y][x] != Type.EMPTY)
                return false;
            if (y == build.getPosY())
                lowestCellList.add(pos);
        }

        // check support
        for (Tuple<Integer, Integer> pos : lowestCellList) {
            int x = pos.getItemA();
            int y = pos.getItemB();
            if (y == 0 || this.buildingGrid[y - 1][x] != Type.EMPTY)
                return true;
        }
        return false;
    }

    public boolean isCoatsOfArmsRow(int index) {
        return Arrays.stream(this.coatsOfArmsRow).anyMatch(value -> value == index);
    }

    public boolean isCoatsOfArmsColumn(int index) {
        return Arrays.stream(this.coatsOfArmsColumn).anyMatch(value -> value == index);
    }

    public boolean isRowFilled(int y) {
        boolean allFilled = true;
        for (int x = 0; x < this.width; x++)
            allFilled &= this.buildingGrid[y][x] != Type.EMPTY;
        return allFilled;
    }

    public boolean isColumnFilled(int x) {
        boolean allFilled = true;
        for (int y = 0; y < this.height; y++)
            allFilled &= this.buildingGrid[y][x] != Type.EMPTY;
        return allFilled;
    }

    public boolean isRowOnlyO(int y) {
        boolean onlyO = true;
        for (int x = 0; x < this.width; x++)
            onlyO &= this.buildingGrid[y][x] == Type.O;
        return onlyO;
    }

    public boolean isColumnOnlyO(int x) {
        boolean onlyO = true;
        for (int y = 0; y < this.height; y++)
            onlyO &= this.buildingGrid[y][x] == Type.O;
        return onlyO;
    }

    public ResourceTracker draw(BuildContext build) {
        // check validity before calling draw()
        List<Tuple<Integer, Integer>> occupation = build.getOccupationList();
        for (Tuple<Integer, Integer> pos : occupation) {
            int x = pos.getItemA();
            int y = pos.getItemB();
            if (build.hasX() && x == build.getxPosX() && y == build.getxPosY()) {
                this.buildingGrid[y][x] = Type.X;
                this.buildingColor[y][x] = build.getTile().getColor();
            } else {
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
                    finalReward.score += 4;
                } else {
                    finalReward.score += 2;
                }
            }
            if (this.isCoatsOfArmsColumn(x)) {
                finalReward.redeemCOACount += 1;
            }
        }
        for (int y = minY; y < maxY + 1; y++) {
            if (this.isRowFilled(y)) {
                if (this.isRowOnlyO(y)) {
                    finalReward.score += 2;
                } else {
                    finalReward.score += 1;
                }
            }
            if (this.isCoatsOfArmsRow(y)) {
                finalReward.redeemCOACount += 1;
            }
        }
        return finalReward;
    }
}
