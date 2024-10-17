package comp1110.ass2.component;

import java.util.List;
import java.util.stream.Collectors;

import comp1110.ass2.util.Tuple;

public class BuildContext {
    public enum Rotation {
        NO_ROTATION(0),
        CLOCKWISE_90(1),
        CLOCKWISE_180(2),
        CLOCKWISE_270(3);

        private int id;

        private Rotation(int id) {
            this.id = id;
        }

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

    public BuildContext(FacadeTile tile, int x, int y, Rotation rotation, int xX, int xY) {
        this(tile, x, y, rotation, true, xX, xY);
    }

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
        return xPosX;
    }

    public int getxPosY() {
        return xPosY;
    }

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

    public List<Tuple<Integer, Integer>> getOccupationList() {
        return this.tile.getBakedShape().stream()
                .map((pos) -> {
                    Tuple<Integer, Integer> remappedPos = this.remapCoord(pos);
                    return Tuple.of(remappedPos.getItemA() + this.posX, remappedPos.getItemB() + this.posY);
                })
                .collect(Collectors.toUnmodifiableList());
    }

    public void setTile(FacadeTile tile) {
        this.tile = tile;
    }

    public void setPosition(int posX, int posY) {
        this.posX = posX;
        this.posY = posY;
    }

    public void movePosition(int dx, int dy) {
        this.posX += dx;
        this.posY += dy;
    }

    public void setRotation(Rotation rot) {
        this.rot = rot;
    }

    public void rotateClockwise() {
        this.rot = this.rot.rotate90Clockwise();
    }

    public void setX(int xPosX, int xPosY) {
        this.hasX = true;
        this.xPosX = xPosX;
        this.xPosY = xPosY;
    }

    public void setNoX(int xPosX, int xPosY) {
        this.hasX = false;
    }

    @Override
    public String toString() {
        StringBuilder builder = new StringBuilder("(");
        builder.append(this.tile.toString())
                .append("), pos: (").append(this.xPosX).append(",").append(this.posY)
                .append("), rot: ").append(this.rot.name());

        if (this.hasX) {
            builder.append(", X: ").append(this.xPosX).append(",").append(this.xPosY).append(")");
        }
        return builder.toString();
    }
}
