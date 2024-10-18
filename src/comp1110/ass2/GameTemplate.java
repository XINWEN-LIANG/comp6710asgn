package comp1110.ass2;

import java.io.ObjectInputFilter.Status;
import java.util.ArrayList;

import comp1110.ass2.Game.Phase;
import comp1110.ass2.GameLogger.Mode;
import comp1110.ass2.action.Action;
import comp1110.ass2.action.UIContext;
import comp1110.ass2.configuration.GameConfiguration;
import comp1110.ass2.configuration.Presents;
import comp1110.ass2.connector.ActionConnector;
import comp1110.ass2.connector.ColorConnector;
import comp1110.ass2.connector.PlacementConnector;
import comp1110.ass2.connector.TileConnector;
import comp1110.ass2.gui.Colour;
import comp1110.ass2.gui.GameGUI;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

public class GameTemplate extends Application {
    protected GameGUI gui;
    protected GameConfiguration config = Presents.defaultGameConfig();
    protected Game game = null;
    protected GUIHandler guiHandler = null;
    protected UIContext uiContext = new UIContext();

    @Override
    public void start(Stage stage) throws Exception {
        gui = new GameGUI();
        Scene scene = new Scene(gui, GameGUI.WINDOW_WIDTH, GameGUI.WINDOW_HEIGHT);

        // This is where you should set up callbacks (or at least one
        // callback, for the start-of-game event).

        // The following are only provided as examples; you should
        // replace them with your own.

        // preview tile list in client code?
        gui.setOnStartGame((np, isAI) -> {
            this.config.playerCount = np;
            // TODO: AI player
            this.game = new Game(this.config);
            this.guiHandler = new GUIHandler(gui, this.uiContext);
            this.game.addGameEventHandler("GUI", guiHandler);

            this.uiContext.playerCount.setValue(np);
            ArrayList<Boolean> aiList = new ArrayList<>();
            for (boolean b : isAI) {
                aiList.add(b);
            }
            this.uiContext.aiList.setValue(aiList);

            GameLogger.getLogger().setGuiConsumer(msg -> gui.setMessage(msg));
            GameLogger.getLogger().setLoggerMode(Mode.GUI);
            GameLogger.getLogger().log("start new game with " + np + " players");

            this.game.gameStart();
        });

        gui.setOnTileSelected((name) -> {
            if (this.game.getGameStatus() != Game.Status.ON_GOING)
                return;
            this.uiContext.selectedTile.setValue(TileConnector.ui2InternalTile(name));
            this.uiContext.selectedTile.setChanged();
            if (this.game.getGamePhase() != Phase.CHOOSE_ABILITY)
                ;
            this.game.performAction(Action.CHOOSE_FACADE, uiContext);
        });
        gui.setOnTilePlaced((p) -> {
            if (this.game.getGameStatus() != Game.Status.ON_GOING)
                return;
            this.uiContext.buildContext.setValue(PlacementConnector.ui2BuildContext(p));
            this.uiContext.buildContext.setChanged();
            if (this.game.getGamePhase() != Phase.CHOOSE_ABILITY)
                this.game.performAction(Action.DRAW_FACADE, uiContext);
        });
        gui.setOnDiceSelectionChanged((i) -> {
            if (this.game.getGameStatus() != Game.Status.ON_GOING)
                return;
            this.uiContext.diceSelectionIndices.setValue(gui.getSelectedDice());
            if (this.game.getGamePhase() == Phase.DECIDE) {
                if (this.game.getControlPlayer().getResource().choseFacadeChance > 0)
                    this.game.performAction(Action.CHOOSE_DICE, uiContext);
            } else if (this.game.getGamePhase() == Phase.CHOOSE_ABILITY) {
            }
        });
        gui.setOnTrackSelectionChanged((i) -> {
            if (this.game.getGameStatus() != Game.Status.ON_GOING)
                return;
            gui.clearTrackSelection();
            Colour selectedColour = Colour.values()[i];
            this.uiContext.abilityTrackSelection.setValue(ColorConnector.ui2GameColor(selectedColour));
            GameLogger.getLogger().log("You selected " + selectedColour.toString() + " track.");
        });
        gui.setOnGameAction((name) -> {
            if (this.game.getGameStatus() != Game.Status.ON_GOING)
                return;
            this.uiContext.selectedAction.setValue(ActionConnector.ui2GameAction(name));
        });
        gui.setOnConfirm((btnName) -> {
            if (this.game.getGameStatus() != Game.Status.ON_GOING)
                return;
            if (this.uiContext.selectedAction.getValue().isPresent())
                this.game.performAction(this.uiContext.selectedAction.getValue().get(), uiContext);
        });

        gui.setOnPass((btnName) -> {
            // GameLogger.getLogger().log("pass: " + btnName);
            if (this.game.getGameStatus() != Game.Status.ON_GOING)
                return;
            this.game.performAction(Action.PASS, uiContext);
        });

        // Start the application:
        stage.setScene(scene);
        stage.setTitle("Copenhagen Roll & Write");
        stage.show();
    }
}