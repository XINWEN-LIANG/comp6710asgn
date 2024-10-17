package comp1110.ass2.configuration;

import java.util.ArrayList;
import java.util.List;

import comp1110.ass2.component.FacadeTile;

public class FacadeSheetConfig {
    protected List<FacadeTile> tileList = new ArrayList<>();
    protected List<Integer> tileCount = new ArrayList<>();

    public List<FacadeTile> getTileList() {
        return tileList;
    }

    public List<Integer> getTileCount() {
        return tileCount;
    }

    public void setTileList(List<FacadeTile> tileList) {
        this.tileList = tileList;
    }

    public void setTileCount(List<Integer> tileCount) {
        this.tileCount = tileCount;
    }
}
