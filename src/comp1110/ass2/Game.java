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
    /**
     * Represents different phases of the game.
     */
    public enum Phase {
        NONE(-1),
        DECIDE(0),
        // DRAW(1),
        CHOOSE_ABILITY(2);

        private int id;

        private Phase(int id) {
            this.id = id;
        }

        /**
         * Get the next phase in the game cycle based on the current phase
         * 
         * @param phase The current game phase
         * @return The next phase in the game
         */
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

    int playerCount; // number of players
    List<PlayerSheet> playerSheetList = new ArrayList<>(); // list of player sheet
    List<Player> playerList = new ArrayList<>(); // list of players

    int roundCount = 0; // current round number
    int activePlayerIndex = 0; // index of current active player
    int chooseAbilityPlayerIndex = 0; // the player choosing ability
    Status gameStatus = Status.BEFORE_START; // current status
    Phase phase = Phase.DECIDE; // current phase

    Map<String, GameEventHandler> eventHandlerMap = new HashMap<>();

    /**
     * Constructor to initialize the game with a configuration
     * 
     * @param config The configuration for the game
     */
    public Game(GameConfiguration config) {
        this.winScore = config.winScore;
        this.playerCount = config.playerCount;
        for (int i = 0; i < config.playerCount; i++) {
            PlayerSheet newSheet = new PlayerSheet(config);
            Player newPlayer = new Player(i, newSheet);
            newPlayer.getResource().add(config.getInitialResource());
            this.playerSheetList.add(newSheet);
            this.playerList.add(newPlayer);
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
            else
                GameLogger.getLogger().log("Now it's Player (" + Integer.toString(this.chooseAbilityPlayerIndex)
                        + ")'s' turn to gain an ability.");
        }
    }

    public void toNextRound() {
        this.onRoundEnd();
        this.phase = Phase.DECIDE;
        this.activePlayerIndex = 0;
        this.roundCount += 1;
        this.setupPhase();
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
            this.setupPhase();
            this.onTurnBegin();
        }
    }

    public void toNextPhase() {
        Phase oldState = this.phase;
        if (this.phase == Phase.CHOOSE_ABILITY) {
            this.toNextTurn();
        } else {
            this.phase = Phase.getNextPhase(this.phase);
            this.setupPhase();
        }
    }

    protected void setupPhase() {
        if (this.phase == Phase.DECIDE) {
            this.getActivePlayerSheet().getDiceRolls().roll();
            this.getActivePlayer().getResource().choseFacadeChance = 1;
            GameLogger.getLogger().log(
                    "Now it's Player (" + Integer.toString(this.activePlayerIndex) + ")'s' turn to make decisions.");
        } else if (this.phase == Phase.CHOOSE_ABILITY) {
            if (this.playerSheetList.get(this.activePlayerIndex).getDiceRolls().isDiceAllselected()) {
                this.toNextPhase();
                return;
            }
            if (this.playerCount - 1 <= 0) {
                this.toNextPhase();
                return;
            }
            this.chooseAbilityPlayerIndex = this.activePlayerIndex == 0 ? 1 : 0;
            for (int index = 0; index < this.playerCount; index++) {
                if (index == this.activePlayerIndex)
                    continue;
                this.playerList.get(index).getResource().gainAbilityChance = 1;
            }
            GameLogger.getLogger().log(
                    "Now it's Player (" + Integer.toString(this.chooseAbilityPlayerIndex)
                            + ")'s' turn to gain an ability.");
        }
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

    /**
     * Execute an action for a given player
     * 
     * @param playerIndex The index of player performing the action
     * @param action      The action to perform
     * @param context     The context in which the action is performed
     */
    public void performAction(int playerIndex, Action action, UIContext context) {
        // TODO: verify correctness
        boolean actionReturnValue = false;
        Player player = this.playerList.get(playerIndex);
        PlayerSheet playerSheet = this.playerSheetList.get(playerIndex);
        if (action.isInstant()) {
            player.setActiveAction(action);
            action.recreateActionInstance();
            // Check if the action can be executed
            if (action.ableToExecute(this, player, playerSheet, context)) {
                actionReturnValue = action.execute(this, player, playerSheet, context);
            }
            player.setActiveAction(Action.NONE);
        } else {
            // Handle a multi-step action
            if (action == player.getActiveAction()) {
                // If the player is already performing this action, step forward or execute it
                if (action.ableToStepNext(this, player, playerSheet, context)) {
                    actionReturnValue = action.stepNext(this, player, playerSheet, context);
                } else if (action.ableToExecute(this, player, playerSheet, context)) {
                    actionReturnValue = action.execute(this, player, playerSheet, context);
                    player.setActiveAction(Action.NONE);
                }
            } else {
                // Handle switching actions or aborting an ongoing action
                if (!player.getActiveAction().abort(this, player, playerSheet, context))
                    // Log error if the action fails to abort
                    GameLogger.getLogger().error(
                            "Error when aborting action: "
                                    + ActionType.fullId(player.getActiveAction().getActionType()));
                player.setActiveAction(action);
                action.recreateActionInstance();

                // Attempt to execute the next step of the new action
                if (action.ableToStepNext(this, player, playerSheet, context)) {
                    actionReturnValue = action.stepNext(this, player, playerSheet, context);
                }
            }
        }
        this.onActionUpdate(playerIndex, action, context, actionReturnValue);
    }

    /**
     * Depend on the current phase, execute an action for the appropriate player
     * 
     * @param action  The action to be performed
     * @param context The UI context that provides necessary user interface
     *                information
     */
    public void performAction(Action action, UIContext context) {
        // If the game phase is CHOOSE_ABILITY, a different player may be controlling
        // the ability
        if (this.phase == Phase.CHOOSE_ABILITY) {
            if (this.chooseAbilityPlayerIndex != this.activePlayerIndex) {
                this.performAction(this.chooseAbilityPlayerIndex, action, context);
            } else {
                // Log error if the active player choose an ability
                GameLogger.getLogger().error("Active player accidentally choose ability");
            }
        } else {
            // Log error if the active player choose an ability
            this.performAction(this.activePlayerIndex, action, context);
        }
    }

    /**
     * Update available actions based on the current game phase
     * 
     * @return A list of available actions for the current phase and active player
     */
    public List<Action> updateAvaliableActionList() {
        List<Action> actionList = new ArrayList<>();
        if (this.phase == Phase.DECIDE) {
            Player activePlayer = this.getActivePlayer();
            PlayerSheet activePlayerSheet = this.getActivePlayerSheet();
            // if (this.getActivePlayer().getPlayerId() != player.getPlayerId())
            // return actionList;

            Map<AbilityType, Integer> abilityAmount = activePlayer.getResource().getAbilityAmountMap();
            if (activePlayer.getSelectedTile().isPresent()) {
                // actionList.add(Action.DRAW_FACADE);
                // // Add ability to skip using an 'X' marker if available
                // if (abilityAmount.get(AbilityType.NO_X) > 0) // need better organization
                // actionList.add(Action.ABILITY_NO_X);
                // NO_X has been absorbed in DRAW_FACADE because gui can set NO_X directly.
                actionList.add((Action.CANCEL));
            } else if (activePlayer.getResource().redeemCOACount > 0) {
                actionList.add(Action.COA_ONE_O);
                actionList.add(Action.COA_GAIN_ABILITY);
            } else {
                if (activePlayer.getResource().choseFacadeChance > 0) {
                    // actionList.add(Action.CHOOSE_FACADE); // commented: move CHOOSE_FACADE from
                    // action list to gui call
                    if (abilityAmount.get(AbilityType.REROLL) > 0) // these abilities have 3 different apply conditions
                        actionList.add(Action.ABILITY_REROLL_DICE);
                    if (abilityAmount.get(AbilityType.COLOR_CHANGE) > 0)
                        actionList.add(Action.ABILITY_COLOR_CHANGE);
                    if (activePlayer.getResource().getBonusMap().values().stream()
                            .anyMatch(Functions.INT_GTEATER_THAN_0))
                        actionList.add(Action.DICE_BONUS);
                }
                if (abilityAmount.get(AbilityType.USE_AGAIN) > 0
                        && activePlayerSheet.getFacadeSheet().getUsedTiles().size() > 0)
                    actionList.add(Action.ABILITY_USE_AGAIN);
                if (abilityAmount.get(AbilityType.ONE_X) > 0)
                    actionList.add(Action.ABILITY_ONE_X);
                // actionList.add(Action.PASS);
                // remove PASS becasue pass button is separated
            }
            if (!activePlayer.getActiveAction().equals(Action.NONE))
                actionList.add((Action.CANCEL));
            // } else if (this.phase == Phase.DRAW) {
        } else if (this.phase == Phase.CHOOSE_ABILITY) {
            // actionList.add(Action.PASS);
            // remove PASS becasue pass button is separated
            Player controlPlayer = this.getControlPlayer();
            if (controlPlayer.getResource().gainAbilityChance > 0)
                actionList.add(Action.GAIN_ABILITY);
            if (!controlPlayer.getActiveAction().equals(Action.NONE))
                actionList.add((Action.CANCEL));
        } else {
            GameLogger.getLogger().error("Entered an unknown phase of game.");
        }
        return actionList;
    }

    protected void onActionUpdate(int playerIndex, Action action, UIContext context, boolean actionReturnValue) {
        for (Map.Entry<String, GameEventHandler> entry : this.eventHandlerMap.entrySet()) {
            entry.getValue().handleActionUpdate(this, playerIndex, action, context, actionReturnValue);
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
