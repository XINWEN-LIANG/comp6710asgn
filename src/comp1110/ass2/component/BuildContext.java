package comp1110.ass2.component;

import java.util.List;
import java.util.stream.Collectors;

import comp1110.ass2.util.Tuple;

/**
 * Represents the context of building (placement) of a tile in a game
 * This class keeps track of the position, rotation, and other properties of a tile when placing it on a board
 */
public class BuildContext {
    public enum Rotation {
        NO_ROTATION(0),
        CLOCKWISE_90(1),
        CLOCKWISE_180(2),
        CLOCKWISE_270(3);

        private int id;

        /**
         * Gets a rotation by ID.
         * @param id The ID of the desired rotation times
         * @return The rotation type
         */
        private Rotation(int id) {
            this.id = id;
        }

        /**
         * Rotates 90° clockwise
         * @return New rotation state
         */
        public static Rotation getById(int id) {
            switch (id) {
                case 0:
                    return NO_ROTATION;
                case 1:
                    return CLOCKWISE_90;
                case 2:
                    return CLOCKWISE_180;
                case 3:
                    return CLOCKWISE_270;
                default:
                    return NO_ROTATION;
            }
        }

        public Rotation rotate90Clockwise() {
            return getById((this.id + 1) % 4);
        }
    }

    protected FacadeTile tile;
    protected int posX;
    protected int posY;
    protected Rotation rot;
    protected boolean hasX;
    protected int xPosX;
    protected int xPosY;

    public BuildContext(FacadeTile tile, int x, int y, Rotation rotation, boolean hasX, int xX, int xY) {
        this.tile = tile; // FacadeTile is read-only, no need to copy.
        this.posX = x; // bottom left corner
        this.posY = y; // bottom left corner
        this.rot = rotation;
        this.hasX = hasX;
        this.xPosX = xX; // relative
        this.xPosY = xY; // relative
    }

    /**
     * Constructor for 'hasX'
     */
    public BuildContext(FacadeTile tile, int x, int y, Rotation rotation, int xX, int xY) {
        this(tile, x, y, rotation, true, xX, xY);
    }

    /**
     * Constructor without 'X'
     */
    public BuildContext(FacadeTile tile, int x, int y, Rotation rotation) {
        this(tile, x, y, rotation, false, 0, 0);
    }

    public FacadeTile getTile() {
        return tile;
    }

    public int getPosX() {
        return posX;
    }

    public int getPosY() {
        return posY;
    }

    public Rotation getRotation() {
        return rot;
    }

    public boolean hasX() {
        return hasX;
    }

    public int getxPosX() {
        return this.remapCoord(Tuple.of(this.xPosX, this.xPosY)).getItemA();
    }

    public int getxPosY() {
        return this.remapCoord(Tuple.of(this.xPosX, this.xPosY)).getItemB();
    }

    /**
     * Remap a given coordinate based on rotation
     * @param coordinate The original coordinate of a block in the tile.
     * @return The remapped coordinate after rotation.
     */
    Tuple<Integer, Integer> remapCoord(Tuple<Integer, Integer> coordinate) {
        if (this.rot == Rotation.CLOCKWISE_90) {
            return Tuple.of(
                    coordinate.getItemB(),
                    -coordinate.getItemA() + this.tile.getWidth() - 1);
        } else if (this.rot == Rotation.CLOCKWISE_180) {
            return Tuple.of(
                    -coordinate.getItemA() + this.tile.getWidth() - 1,
                    -coordinate.getItemB() + this.tile.getHeight() - 1);
        } else if (this.rot == Rotation.CLOCKWISE_270) {
            return Tuple.of(
                    -coordinate.getItemB() + this.tile.getHeight() - 1,
                    coordinate.getItemA());
        } else {
            return Tuple.of(coordinate);
        }
    }

    /**
     * Generate coordinates the tile occupied when placed on the board
     * @return (x, y) coordinates representing the occupied positions
     */
    public List<Tuple<Integer, Integer>> getOccupationList() {
        return this.tile.getBakedShape().stream()
                .map((pos) -> {
                    Tuple<Integer, Integer> remappedPos = this.remapCoord(pos);
                    return Tuple.of(remappedPos.getItemA() + this.posX, remappedPos.getItemB() + this.posY);
                })
                .collect(Collectors.toUnmodifiableList());
    }

    /**
     * Update the current tile with a new tile
     * @param tile The new tile to be set
     */
    public void setTile(FacadeTile tile) {
        this.tile = tile;
    }

    /**
     * Set the position of the tile
     * @param posX The new X-coordinate of the tile's bottom-left corner
     * @param posY The new Y-coordinate of the tile's bottom-left corner
     */
    public void setPosition(int posX, int posY) {
        this.posX = posX;
        this.posY = posY;
    }

    /**
     * Move the tile position
     * @param dx move Y
     * @param dy move Y
     */
    public void movePosition(int dx, int dy) {
        this.posX += dx;
        this.posY += dy;
    }

    /**
     * Set the rotation state of the tile
     * @param rot The new rotation state
     */
    public void setRotation(Rotation rot) {
        this.rot = rot;
    }

    /**
     * Rotate the tile 90 degrees clockwise
     */
    public void rotateClockwise() {
        this.rot = this.rot.rotate90Clockwise();
    }

    /**
     * Sets the 'X' at the given position in the tile
     *
     * @param xPosX The X-coordinate of 'X'
     * @param xPosY The Y-coordinate of 'X'
     */
    public void setX(int xPosX, int xPosY) {
        this.hasX = true;
        this.xPosX = xPosX;
        this.xPosY = xPosY;
    }

    /**
     * Remove the 'X' from the tile
     */
    public void setNoX(int xPosX, int xPosY) {
        this.hasX = false;
    }

    /**
     * The string represents the BuildContext
     * @return A string describe the current state of the tile's placement
     */
    @Override
    public String toString() {
        StringBuilder builder = new StringBuilder("(");
        builder.append(this.tile.toString())
                .append("), pos: (").append(this.xPosX).append(",").append(this.posY)
                .append("), rot: ").append(this.rot.name()); // "(Tile), pos: (x,y), rot: ROTATION"

        if (this.hasX) {
            builder.append(", X: (").append(this.xPosX).append(",").append(this.xPosY).append(")");
        } // "(Tile), pos: (x,y), rot: ROTATION, X: (Xx, Xy)"
        return builder.toString();
    }
}
