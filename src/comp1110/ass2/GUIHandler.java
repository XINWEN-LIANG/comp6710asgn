package comp1110.ass2;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collector;
import java.util.stream.Collectors;

import comp1110.ass2.Game.Phase;
import comp1110.ass2.action.Action;
import comp1110.ass2.action.ActionType;
import comp1110.ass2.action.BasicActionType;
import comp1110.ass2.action.UIContext;
import comp1110.ass2.component.AbilitySheet;
import comp1110.ass2.component.AbilityTrack;
import comp1110.ass2.component.AbilityType;
import comp1110.ass2.component.Building;
import comp1110.ass2.component.DiceRolls;
import comp1110.ass2.component.FacadeTile;
import comp1110.ass2.component.Building.Type;
import comp1110.ass2.component.GameColor;
import comp1110.ass2.component.Player;
import comp1110.ass2.component.PlayerSheet;
import comp1110.ass2.component.AbilityTrack.CellType;
import comp1110.ass2.connector.ActionConnector;
import comp1110.ass2.connector.ColorConnector;
import comp1110.ass2.connector.TileConnector;
import comp1110.ass2.gui.Colour;
import comp1110.ass2.gui.GameGUI;

public class GUIHandler implements GameEventHandler {

    protected GameGUI linkedGUI;
    protected UIContext linkedContext;

    public GUIHandler(GameGUI gui, UIContext context) {
        this.linkedGUI = gui;
        this.linkedContext = context;
    }

    @Override
    public void handleActionUpdate(Game game, int playerIndex, Action action, UIContext context,
            boolean actionReturnValue) {
        Player player = game.getPlayerList().get(playerIndex);
        PlayerSheet playerSheet = game.getPlayerSheetList().get(playerIndex);

        ActionType actionType = player.getActiveAction().getActionType();
        if (actionType == BasicActionType.NONE) { // instant action & action finished / failed
            if (actionReturnValue) {
                this.syncDiceFromContext(game);
                this.syncTile(game);
                this.syncPlayerAbilityTrack(game, player, playerSheet);
                this.syncPlayerScore(game, player, playerSheet);

                if (action.getActionType() == BasicActionType.DRAW_FACADE)
                    this.syncPlayerBuilding(game, player, playerSheet);
            }
        } else {
            if (actionType == BasicActionType.CHOOSE_DICE // would be better of action is registered with affected
                                                          // fields
                    || actionType == BasicActionType.ABILITY_REROLL_DICE
                    || actionType == BasicActionType.ABILITY_COLOR_CHANGE) {
                this.syncDiceFromContext(game);
            } else if (actionType == BasicActionType.CHOOSE_FACADE
                    || actionType == BasicActionType.ABILITY_USE_AGAIN) {
                this.syncTile(game);
            } else if (actionType == BasicActionType.COA_GAIN_ABILITY) {
                this.syncPlayerAbilityTrack(game, game.getControlPlayer(), game.getControlPlayerSheet());
            }
        }

        // common sync
        this.syncControlPlayer(game);
        this.syncActionList(game);
    }

    @Override
    public void handleRoundBegin(Game game) {
        // TODO
    }

    @Override
    public void handleRoundEnd(Game game) {
        // TODO Auto-generated method stub
    }

    @Override
    public void handleTurnBegin(Game game) {
        this.syncPlayer(game, game.getActivePlayer(), game.getActivePlayerSheet());
    }

    @Override
    public void handleTurnEnd(Game game) {
        // TODO Auto-generated method stub
    }

    @Override
    public void handleGameStart(Game game) {
        this.syncFullGUIInfo(game, false);
    }

    @Override
    public void handleGameEnd(Game game, boolean endByWin) {
        List<Player> winPlayerList = game.getWinPlayerList();
        StringBuffer builder = new StringBuffer();
        for (Player p : winPlayerList) {
            builder.append(p.getPlayerId()).append(" ");
        }
        GameLogger.getLogger().log("Player " + builder.toString() + "win.");
    }

    protected void clearGUI() {
        int playerId = this.linkedGUI.getSelectedPlayer();

        this.linkedGUI.clearTileSelection();
        this.linkedGUI.clearDiceSelection();
        this.linkedGUI.clearTrackSelection();
        this.linkedGUI.setAvailableTiles(new ArrayList<String>());
        this.linkedGUI.setAvailableDice(new ArrayList<String>());
        this.linkedGUI.setScore(playerId, 0);

        this.linkedGUI.setTrackInfo(playerId, Colour.RED.toString(), 0, 0, 0, 0, 0);
        this.linkedGUI.setTrackInfo(playerId, Colour.BLUE.toString(), 0, 0, 0, 0, 0);
        this.linkedGUI.setTrackInfo(playerId, Colour.PURPLE.toString(), 0, 0, 0, 0, 0);
        this.linkedGUI.setTrackInfo(playerId, Colour.GREEN.toString(), 0, 0, 0, 0, 0);
        this.linkedGUI.setTrackInfo(playerId, Colour.YELLOW.toString(), 0, 0, 0, 0, 0);

        for (int y = 0; y < 9; y++) {
            for (int x = 0; x < 5; x++) {
                this.linkedGUI.setFacadeSquare(playerId, x, y, Colour.WHITE.toString(), false);
            }
        }
    }

    protected void syncPlayer(Game game, Player player, PlayerSheet playerSheet) {
        this.linkedGUI.clearDiceSelection();
        this.linkedGUI.clearTileSelection();
        this.linkedGUI.clearTrackSelection();

        this.linkedGUI.setAvailableTiles(new ArrayList<>());
        this.syncActionList(game);
        this.syncDiceFromActivePlayer(game);
        this.syncControlPlayer(game);

        List<Player> playerList = game.getPlayerList();
        List<PlayerSheet> playerSheetList = game.getPlayerSheetList();
        for (int playerIndex = 0; playerIndex < game.getPlayerCount(); playerIndex++) {
            this.syncPlayerAbilityTrack(game, playerList.get(playerIndex), playerSheetList.get(playerIndex));
            this.syncPlayerBuilding(game, playerList.get(playerIndex), playerSheetList.get(playerIndex));
            this.syncPlayerScore(game, playerList.get(playerIndex), playerSheetList.get(playerIndex));
        }
    }

    protected void syncFullGUIInfo(Game game, boolean diceFromContext) {
        this.syncActionList(game);
        if (diceFromContext)
            this.syncDiceFromContext(game);
        else
            this.syncDiceFromActivePlayer(game);
        this.syncTile(game);
        this.syncControlPlayer(game);

        List<Player> playerList = game.getPlayerList();
        List<PlayerSheet> playerSheetList = game.getPlayerSheetList();
        for (int playerIndex = 0; playerIndex < game.getPlayerCount(); playerIndex++) {
            this.syncPlayerAbilityTrack(game, playerList.get(playerIndex), playerSheetList.get(playerIndex));
            this.syncPlayerBuilding(game, playerList.get(playerIndex), playerSheetList.get(playerIndex));
            this.syncPlayerScore(game, playerList.get(playerIndex), playerSheetList.get(playerIndex));
        }
    }

    protected void syncPlayerAbilityTrack(Game game, Player player, PlayerSheet playerSheet) {
        AbilitySheet abilitySheet = playerSheet.getAbilitySheet();
        Map<AbilityType, Integer> abilityAmout = player.getResource().getAbilityAmountMap();
        Map<GameColor, Integer> bonusMap = player.getResource().getBonusMap();

        for (GameColor color : abilitySheet.getAbilityColorSet()) {
            AbilityTrack track = abilitySheet.getTrackByColor(color);
            this.linkedGUI.setTrackInfo(
                    player.getPlayerId(),
                    ColorConnector.game2UIColor(color).toString(),
                    track.getReachedIndex() + 1,
                    bonusMap.getOrDefault(color, 0),
                    abilityAmout.getOrDefault(track.getAbilityType(), 0),
                    track.getRemainCells(CellType.BONUS),
                    track.getRemainCells(CellType.ABILITY));
        }
    }

    protected void syncActionList(Game game) {
        List<Action> actionList = game.updateAvaliableActionList();
        List<String> uiActionList = actionList.stream().map(ActionConnector::game2UIAction)
                .collect(Collectors.toUnmodifiableList());
        this.linkedGUI.setAvailableActions(uiActionList);
    }

    protected void syncPlayerBuilding(Game game, Player player, PlayerSheet playerSheet) {
        Player activePlayer = game.getActivePlayer();
        Building building = game.getActivePlayerSheet().getBuilding();
        if (building.getWidth() != 5 || building.getHeight() != 9)
            return;

        Type[][] buildingState = building.getBuildingState();
        GameColor[][] buildingColor = building.getBuildingColor();

        for (int y = 0; y < 9; y++) {
            for (int x = 0; x < 5; x++) {
                GameColor finalColor = buildingState[y][x] == Type.EMPTY ? GameColor.WHITE : buildingColor[y][x];
                this.linkedGUI.setFacadeSquare(
                        activePlayer.getPlayerId(), x, y,
                        ColorConnector.game2UIColor(finalColor).toString(),
                        buildingState[y][x] != Type.X);
            }
        }
    }

    protected void syncDiceFromContext(Game game) {
        if (!this.linkedContext.diceColor.isChanged() || !this.linkedContext.diceColor.getValue().isPresent())
            return;
        List<GameColor> diceColors = this.linkedContext.diceColor.getValue().get();
        List<String> guiDiceList = diceColors.stream()
                .map(ColorConnector::game2UIColor).map(Colour::toString).collect(Collectors.toUnmodifiableList());
        this.linkedGUI.setAvailableDice(guiDiceList);
        // this.linkedGUI.clearDiceSelection();
    }

    protected void syncDiceFromActivePlayer(Game game) {
        List<GameColor> diceColorList;
        if (game.phase != Phase.CHOOSE_ABILITY) {
            DiceRolls diceRolls = game.getActivePlayerSheet().getDiceRolls();
            diceColorList = diceRolls.getDiceColors();
        } else {
            DiceRolls diceRolls = game.getActivePlayerSheet().getDiceRolls();
            diceColorList = diceRolls.getRemainColors();
        }
        List<String> guiDiceList = diceColorList.stream().map(ColorConnector::game2UIColor).map(Colour::toString)
                .collect(Collectors.toUnmodifiableList());
        this.linkedGUI.setAvailableDice(guiDiceList);
        // this.linkedGUI.clearDiceSelection();
    }

    protected void syncTile(Game game) {
        if (!this.linkedContext.availableTiles.isChanged() || !this.linkedContext.availableTiles.getValue().isPresent())
            return;
        List<FacadeTile> tileList = this.linkedContext.availableTiles.getValue().get();
        List<String> uiTileList = tileList.stream().map(TileConnector::internal2UITile)
                .collect(Collectors.toUnmodifiableList());
        this.linkedContext.availableTiles.setUnchanged();
        this.linkedGUI.setAvailableTiles(uiTileList);
        // this.linkedGUI.clearTileSelection();
    }

    protected void syncPlayerScore(Game game, Player player, PlayerSheet playerSheet) {
        this.linkedGUI.setScore(player.getPlayerId(), player.getResource().score);
    }

    protected void syncControlPlayer(Game game) {
        this.linkedGUI.setControlPlayer(game.getControlPlayer().getPlayerId());
        this.linkedGUI.setSelectedPlayer(game.getControlPlayer().getPlayerId());
    }

    // protected void syncActivePlayer(Game game) {
    // this.linkedGUI.setSelectedPlayer(game.getActivePlayer().getPlayerId());
    // }
};