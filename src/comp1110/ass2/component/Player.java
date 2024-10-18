package comp1110.ass2.component;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import comp1110.ass2.action.Action;
import comp1110.ass2.gui.Colour;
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

    // public List<String> getAvailableTiles(FacadeSheet facadeSheet) {
    // List<String> availableTiles = new ArrayList<>();
    // for (Tile tile : Tile.values()) {
    // // 获取 Tile 的颜色
    // Colour colour = tile.getColor();
    //
    // // 确定所需的骰子数量
    // int requiredAmount = tile.name.charAt(1) - '0';
    //
    // // 检查该 Tile 是否在有限使用区域，并且是否已被使用
    // boolean isFinite = requiredAmount > 3;
    // if (isFinite && facadeSheet.isUsed(tile.getX(), tile.getY())) {
    // continue; // 该 Tile 已被使用，无法再选择
    // }
    //
    // // 检查当前玩家是否有足够数量的骰子
    // if (diceResult.checkAmount(colour, requiredAmount)) {
    // availableTiles.add(tile.name);
    // }
    // }
    // return availableTiles;
    // }

    /**
     * Choose a dice of a specific color to gain additional abilities.
     * Phase 3 of the turn: Other players may choose a dice to enhance their
     * abilities.
     *
     * @param color The color of the dice to choose.
     * @return Returns true if the dice was successfully chosen, false otherwise.
     */
    @Deprecated
    public boolean chooseDice(char color) {
        // 回合阶段3 其他玩家选择dice增加ability
        return false;
    }

    /**
     * Ability: Bonus
     * The player can use this bonus to temporarily add a specific color dice
     * without modifying the actual dice result.
     * This ability can only be used twice per turn.
     *
     * @param color    The color of the virtual dice to add.
     * @param useTimes The number of times the bonus has been used in the current
     *                 turn.
     * @return True if the bonus was successfully activated, false if the maximum
     *         number of uses (2) has been reached.
     */
    @Deprecated
    public void activateBonus(Colour color, int useTimes) {
    }

    /**
     * Ability: Use Again
     * Allows the player to reuse a tile that has already been marked on their tile
     * block.
     * This can be drawn again in their building.
     *
     * @param tile        The tile that the player wishes to use again.
     * @param playerSheet The player's sheet where the tile will be drawn.
     * @param x           The x-coordinate on the player sheet where the tile will
     *                    be placed.
     * @param y           The y-coordinate on the player sheet where the tile will
     *                    be placed.
     * @param rotateTimes The number of 90-degree rotations to apply before placing
     *                    the tile.
     */
    @Deprecated
    public void useAgain(Tile tile, PlayerSheet playerSheet, int x, int y, int rotateTimes) {
        // 达到什么条件触发这个特殊能力
        // draw();
    }

    /**
     * Ability: Re-roll
     * Re-rolls a chosen dice to get a new result.
     * This function should be called when a player decides to re-roll one of their
     * dice.
     *
     * @param chosenDice The dice that the player has chosen to re-roll.
     */
    @Deprecated
    public void reRoll(boolean[] chosenDice) {
        // boolean数组是表示用和不用，用为true，不用为false
    }
}