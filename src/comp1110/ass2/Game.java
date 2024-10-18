package comp1110.ass2;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import comp1110.ass2.action.Action;
import comp1110.ass2.action.ActionType;
import comp1110.ass2.action.UIContext;
import comp1110.ass2.component.AbilityType;
import comp1110.ass2.component.Player;
import comp1110.ass2.component.PlayerSheet;
import comp1110.ass2.configuration.GameConfiguration;
import comp1110.ass2.util.Functions;

public class Game {
    public enum Phase {
        NONE(-1),
        DECIDE(0),
        // DRAW(1),
        CHOOSE_ABILITY(2);

        private int id;

        private Phase(int id) {
            this.id = id;
        }

        public static Phase getNextPhase(Phase phase) {
            switch (phase) {
                case DECIDE:
                    // return Phase.DRAW;
                    // case DRAW:
                    return Phase.CHOOSE_ABILITY;
                case CHOOSE_ABILITY:
                    return Phase.DECIDE;
                default:
                    return Phase.NONE;
            }
        }
    }

    public enum Status {
        BEFORE_START, ON_GOING, ENDED;
    }

    int winScore = 0;
    List<Player> winPlayerList = new ArrayList<>();

    int playerCount;
    List<PlayerSheet> playerSheetList = new ArrayList<>();
    List<Player> playerList = new ArrayList<>();

    int roundCount = 0;
    int activePlayerIndex = 0;
    int chooseAbilityPlayerIndex = 0;
    Status gameStatus = Status.BEFORE_START;
    Phase phase = Phase.DECIDE;

    Map<String, GameEventHandler> eventHandlerMap = new HashMap<>();

    public Game(GameConfiguration config) {
        this.winScore = config.winScore;
        this.playerCount = config.playerCount;
        for (int i = 0; i < config.playerCount; i++) {
            PlayerSheet newSheet = new PlayerSheet(config);
            this.playerSheetList.add(newSheet);
            this.playerList.add(new Player(i, newSheet));
        }
    }

    public int getPlayerCount() {
        return this.playerCount;
    }

    public List<Player> getPlayerList() {
        return this.playerList.stream().collect(Collectors.toUnmodifiableList());
    }

    public List<PlayerSheet> getPlayerSheetList() {
        return this.playerSheetList.stream().collect(Collectors.toUnmodifiableList());
    }

    public Player getActivePlayer() {
        return this.playerList.get(this.activePlayerIndex);
    }

    public Player getControlPlayer() {
        if (this.phase == Phase.CHOOSE_ABILITY)
            return this.playerList.get(this.chooseAbilityPlayerIndex);
        else
            return this.playerList.get(this.activePlayerIndex);
    }

    public PlayerSheet getActivePlayerSheet() {
        return this.playerSheetList.get(this.activePlayerIndex);
    }

    public PlayerSheet getControlPlayerSheet() {
        if (this.phase == Phase.CHOOSE_ABILITY)
            return this.playerSheetList.get(this.chooseAbilityPlayerIndex);
        else
            return this.playerSheetList.get(this.activePlayerIndex);
    }

    public List<Player> getOtherPlayers() {
        Player activePlayer = this.getActivePlayer();
        return this.playerList.stream().filter(player -> player.getPlayerId() != activePlayer.getPlayerId())
                .collect(Collectors.toUnmodifiableList());
    }

    public boolean winPlayerExist() {
        return this.winPlayerList.size() > 0;
    }

    public List<Player> getWinPlayerList() {
        return this.winPlayerList.stream().collect(Collectors.toUnmodifiableList());
    }

    public void toNextPlayerChooseAbility() {
        if (this.chooseAbilityPlayerIndex >= this.playerCount - 1) {
            this.toNextPhase();
        } else {
            this.chooseAbilityPlayerIndex++;
            if (this.chooseAbilityPlayerIndex == this.activePlayerIndex)
                this.toNextPlayerChooseAbility();
        }
    }

    public void toNextRound() {
        this.onRoundEnd();
        this.phase = Phase.DECIDE;
        this.activePlayerIndex = 0;
        this.roundCount += 1;
        this.onRoundBegin();
    }

    public void toNextTurn() {
        if (this.activePlayerIndex == this.playerCount - 1) {
            this.onTurnEnd();
            this.toNextRound();
            this.onTurnBegin();
        } else {
            this.onTurnEnd();
            this.phase = Phase.DECIDE;
            this.activePlayerIndex += 1;
            this.chooseAbilityPlayerIndex = 0;
            this.onTurnBegin();
        }
    }

    public void toNextPhase() {
        Phase oldState = this.phase;
        if (this.phase == Phase.CHOOSE_ABILITY) {
            this.toNextTurn();
        } else {
            this.phase = Phase.getNextPhase(this.phase);
        }
        this.setupPhase();
    }

    public boolean gameStart() {
        if (this.gameStatus != Status.BEFORE_START)
            return false;
        this.gameStatus = Status.ON_GOING;
        this.setupPhase();

        for (Map.Entry<String, GameEventHandler> entry : this.eventHandlerMap.entrySet()) {
            entry.getValue().handleGameStart(this);
        }
        return true;
    }

    public boolean gameEnd(boolean endByWin) {
        if (this.gameStatus != Status.ON_GOING)
            return false;

        for (Map.Entry<String, GameEventHandler> entry : this.eventHandlerMap.entrySet()) {
            entry.getValue().handleGameEnd(this, endByWin);
        }
        return true;
    }

    public boolean gameWin() {
        return this.gameEnd(true);
    }

    public int getActivePlayerIndex() {
        return this.activePlayerIndex;
    }

    public Game.Phase getGamePhase() {
        return this.phase;
    }

    public int getRound() {
        return this.roundCount;
    }

    public Game.Status getGameStatus() {
        return this.gameStatus;
    }

    public void performAction(Player player, Action action, UIContext context) {
        // TODO: verify correctness
        // Cannot handle GAIN_ABILITY becasue it needs items in other index
        PlayerSheet playerSheet = this.playerSheetList.get(this.activePlayerIndex);
        if (action.isInstant()) {
            player.setActiveAction(action);
            action.recreateActionInstance();
            if (action.ableToExecute(this, player, playerSheet, context)) {
                action.execute(this, player, playerSheet, context);
            }
            player.setActiveAction(Action.NONE);
        } else {
            if (action == player.getActiveAction()) {
                if (action.ableToStepNext(this, player, playerSheet, context)) {
                    action.stepNext(this, player, playerSheet, context);
                } else if (action.ableToExecute(this, player, playerSheet, context)) {
                    action.execute(this, player, playerSheet, context);
                    player.setActiveAction(Action.NONE);
                }
            } else {
                if (!player.getActiveAction().abort(this, player, playerSheet, context))
                    GameLogger.getLogger().error(
                            "Error when aborting action: "
                                    + ActionType.fullId(player.getActiveAction().getActionType()));
                player.setActiveAction(action);
                action.recreateActionInstance();
                if (action.ableToStepNext(this, player, playerSheet, context)) {
                    action.stepNext(this, player, playerSheet, context);
                }
            }
        }
        this.onActionUpdate(player, action, context);
    }

    public void performAction(Action action, UIContext context) {
        if (this.phase == Phase.CHOOSE_ABILITY) {
            if (this.chooseAbilityPlayerIndex != this.activePlayerIndex) {
                Player chosenPlayer = this.playerList.get(this.chooseAbilityPlayerIndex);
                this.performAction(chosenPlayer, action, context);
            } else {
                GameLogger.getLogger().error("Active player accidentally choose ability");
            }
        } else {
            Player player = this.playerList.get(this.activePlayerIndex);
            this.performAction(player, action, context);
        }
    }

    public List<Action> updateAvaliableActionList() {
        List<Action> actionList = new ArrayList<>();
        if (this.phase == Phase.DECIDE) {
            Player activePlayer = this.getActivePlayer();
            // if (this.getActivePlayer().getPlayerId() != player.getPlayerId())
            // return actionList;

            Map<AbilityType, Integer> abilityAmount = activePlayer.getResource().getAbilityAmountMap();
            if (activePlayer.getSelectedTile().isPresent()) {
                actionList.add(Action.DRAW_FACADE);
                if (abilityAmount.get(AbilityType.NO_X) > 0) // need better organization
                    actionList.add(Action.ABILITY_NO_X);
            } else if (activePlayer.getResource().redeemCOACount > 0) {
                actionList.add(Action.COA_ONE_O);
                actionList.add(Action.COA_GAIN_ABILITY);
            } else {
                if (activePlayer.getResource().choseFacadeChance > 0) {
                    actionList.add(Action.CHOOSE_FACADE);
                    if (abilityAmount.get(AbilityType.REROLL) > 0) // these abilities have 3 different apply conditions
                        actionList.add(Action.ABILITY_REROLL_DICE);
                    if (abilityAmount.get(AbilityType.COLOR_CHANGE) > 0)
                        actionList.add(Action.ABILITY_COLOR_CHANGE);
                }
                if (activePlayer.getResource().getBonusMap().values().stream().anyMatch(Functions.INT_GTEATER_THAN_0))
                    actionList.add(Action.DICE_BONUS);
                if (abilityAmount.get(AbilityType.USE_AGAIN) > 0)
                    actionList.add(Action.ABILITY_USE_AGAIN);
                if (abilityAmount.get(AbilityType.ONE_X) > 0)
                    actionList.add(Action.ABILITY_ONE_X);
                // actionList.add(Action.PASS);
                // remove PASS becasue pass button is separated
            }
            // } else if (this.phase == Phase.DRAW) {
        } else if (this.phase == Phase.CHOOSE_ABILITY) {
            // actionList.add(Action.PASS);
            // remove PASS becasue pass button is separated
            actionList.add(Action.GAIN_ABILITY);
        } else {
            GameLogger.getLogger().error("Entered an unknown phase of game.");
        }
        return actionList;
    }

    protected void setupPhase() {
        if (this.phase == Phase.DECIDE) {
            this.getActivePlayerSheet().getDiceRolls().roll();
            this.getActivePlayer().getResource().choseFacadeChance = 1;
        } else if (this.phase == Phase.CHOOSE_ABILITY) {
            if (this.playerSheetList.get(this.activePlayerIndex).getDiceRolls().isDiceAllselected())
                this.toNextPhase();
            this.chooseAbilityPlayerIndex = 0;
        }
    }

    protected void onActionUpdate(Player player, Action action, UIContext context) {
        // TODO update GUI when action performed (in handler)
        for (Map.Entry<String, GameEventHandler> entry : this.eventHandlerMap.entrySet()) {
            entry.getValue().handleActionUpdate(this, player, action, context);
        }
    }

    protected void onTurnBegin() {
        for (Map.Entry<String, GameEventHandler> entry : this.eventHandlerMap.entrySet()) {
            entry.getValue().handleTurnBegin(this);
        }
    }

    protected void onTurnEnd() {
        for (Map.Entry<String, GameEventHandler> entry : this.eventHandlerMap.entrySet()) {
            entry.getValue().handleTurnEnd(this);
        }
    }

    protected void onRoundBegin() {
        for (Map.Entry<String, GameEventHandler> entry : this.eventHandlerMap.entrySet()) {
            entry.getValue().handleRoundBegin(this);
        }
    }

    protected void onRoundEnd() {
        this.winPlayerList.clear();
        for (Player player : this.playerList) {
            if (player.getScore() >= this.winScore) {
                winPlayerList.add(player);
            }
        }
        if (this.winPlayerExist())
            this.gameWin();

        for (Map.Entry<String, GameEventHandler> entry : this.eventHandlerMap.entrySet()) {
            entry.getValue().handleRoundEnd(this);
        }
    }

    protected void addGameEventHandler(String identifier, GameEventHandler handler) {
        this.eventHandlerMap.put(identifier, handler);
    }

    protected GameEventHandler removeEventHandler(String identifier) {
        return this.eventHandlerMap.remove(identifier);
    }
}
