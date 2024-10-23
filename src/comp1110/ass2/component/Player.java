package comp1110.ass2.component;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import comp1110.ass2.Game;
import comp1110.ass2.action.Action;
import comp1110.ass2.util.Functions;

/**
 * Represent a player, managing player-specific data such as resources,
 * selected facade tiles, active actions, applied bonuses
 */
public class Player {
    protected int playerId;
    protected ResourceTracker resource;
    protected Optional<FacadeTile> selectedTile = Optional.empty();

    // note: the selected tile hasn't be removed from facade sheet
    protected Action activeAction = Action.NONE;
    protected Map<GameColor, Integer> appliedBonusCount = new HashMap<>();
    protected boolean buildNoCost = false;

    protected Optional<PlayerSheet> linkedPlayerSheet;

    public Player(int playerId) {
        this.playerId = playerId;
        this.resource = new ResourceTracker();
        this.linkedPlayerSheet = Optional.empty();
    }

    public Player(int playerId, PlayerSheet playerSheet) {
        this.playerId = playerId;
        this.resource = new ResourceTracker();
        this.linkedPlayerSheet = Optional.of(playerSheet);
    }

    public int getPlayerId() {
        return playerId;
    }

    public ResourceTracker getResource() {
        return this.resource;
    }

    public int getScore() {
        return this.resource.score;
    }

    public Action getActiveAction() {
        return activeAction;
    }

    public Action setActiveAction(Action action) {
        return this.activeAction = action;
    }

    public int getAppliedBonusCount(GameColor color) {
        return this.appliedBonusCount.getOrDefault(color, 0);
    }

    public void applyBonus(GameColor color) {
        this.appliedBonusCount.merge(color, 1, Functions.INT_ADD);
    }

    public void setAppliedBonusCount(GameColor color, int colorBonusCount) {
        this.appliedBonusCount.put(color, colorBonusCount);
    }

    public void resetAppliedBonus() {
        for (GameColor color : this.appliedBonusCount.keySet())
            this.appliedBonusCount.put(color, 0);
    }

    public Optional<PlayerSheet> getPlayerSheet() { // questionable, taking use of this method might be a design failure
        return this.linkedPlayerSheet;
    }

    public void setPlayerSheet(PlayerSheet playerSheet) {
        this.linkedPlayerSheet = Optional.ofNullable(playerSheet);
    }

    public Optional<FacadeTile> getSelectedTile() {
        return this.selectedTile;
    }

    public void clearSelectedTile(FacadeTile selectedTile) {
        this.selectedTile = Optional.empty();
    }

    public void setSelectedTile(FacadeTile selectedTile) {
        this.selectedTile = Optional.ofNullable(selectedTile);
    }

    public boolean ableToBuild() {
        return this.buildNoCost || this.resource.choseFacadeChance > 0;
    }

    public boolean isBuildNoCost() {
        return buildNoCost;
    }

    public void setBuildNoCost(boolean buildNoCost) {
        this.buildNoCost = buildNoCost;
    }

    @Override
    public String toString() {
        return "Player (" + this.playerId + ")";
    }
}