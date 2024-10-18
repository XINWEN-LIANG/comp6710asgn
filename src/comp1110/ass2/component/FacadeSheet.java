package comp1110.ass2.component;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import comp1110.ass2.configuration.FacadeSheetConfig;

public class FacadeSheet {

    Map<FacadeTile, Integer> tileCount = new HashMap<>(); // > 0 for remain count, -1 for infinite.
    Map<FacadeTile, Integer> tileOriginalCount = new HashMap<>(); // > 0 for remain count, -1 for infinite.

    public FacadeSheet(List<FacadeTile> tiles, List<Integer> tileCount) {
        int arrayLength = Math.min(tiles.size(), tileCount.size());
        for (int index = 0; index < arrayLength; index++) {
            this.tileCount.put(tiles.get(index), tileCount.get(index));
            this.tileOriginalCount.put(tiles.get(index), tileCount.get(index));
        }
    }

    public FacadeSheet(FacadeTile[] tiles, int[] tileCount) {
        int arrayLength = Math.min(tiles.length, tileCount.length);
        for (int index = 0; index < arrayLength; index++) {
            this.tileCount.put(tiles[index], tileCount[index]);
            this.tileOriginalCount.put(tiles[index], tileCount[index]);
        }
    }

    public FacadeSheet(FacadeSheetConfig config) {
        this(config.getTileList(), config.getTileCount());
    }

    /**
     * 
     * @param tile
     * @return Whether the use action is successful (fail if count == 0).
     */
    public boolean use(FacadeTile tile) {
        int count = this.tileCount.getOrDefault(tile, 0);
        if (count > 0) {
            this.tileCount.put(tile, count - 1);
            return true;
        } else if (count < 0) { // infinite
            return true;
        } else {
            return false;
        }
    }

    public boolean isUsed(FacadeTile tile) {
        if (tileCount.keySet().contains(tile) && !tileCount.get(tile).equals(tileOriginalCount.get(tile)))
            return true;
        return false;
    }

    public Map<FacadeTile, Integer> getAllRemainTiles() {
        return this.tileCount.entrySet().stream()
                .filter((entry) -> entry.getValue() != 0)
                .collect(Collectors.toUnmodifiableMap(Map.Entry::getKey, Map.Entry::getValue));
    }

    public List<FacadeTile> getUsedTiles() {
        return this.tileCount.keySet().stream().filter((tile) -> this.isUsed(tile))
                .collect(Collectors.toUnmodifiableList());
    }

    public int getRemainCount(FacadeTile tile) {
        return this.tileCount.getOrDefault(tile, 0);
    }

    public Set<FacadeTile> findRemainTilesByCost(GameColor color, int cost) {
        return this.tileCount.entrySet().stream()
                .filter((entry) -> {
                    FacadeTile tile = entry.getKey();
                    return entry.getValue() != 0 && tile.getColor() == color && tile.getBlockCount() <= cost;
                })
                .map((entry) -> entry.getKey())
                .collect(Collectors.toUnmodifiableSet());
    }
}