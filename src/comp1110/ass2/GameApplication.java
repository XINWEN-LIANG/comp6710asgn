package comp1110.ass2;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import comp1110.ass2.GameLogger.Mode;
import comp1110.ass2.action.UIContext;
import comp1110.ass2.component.DiceRolls;
import comp1110.ass2.component.FacadeSheet;
import comp1110.ass2.component.Player;
import comp1110.ass2.configuration.GameConfiguration;
import comp1110.ass2.configuration.Presents;
import comp1110.ass2.gui.GameGUI;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class GameApplication extends Application {
    private List<Player> players;
    private int currentPlayerIndex = 0;
    private FacadeSheet facadeSheet;
    private DiceRolls diceRolls;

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

            this.game.gameStart();
            GameLogger.getLogger().setGuiConsumer(msg -> gui.setMessage(msg));
            GameLogger.getLogger().setLoggerMode(Mode.GUI);

            GameLogger.getLogger().log("start new game with " + np + " players");
        });
        gui.setOnPass((s) -> {
            gui.setMessage("pass: " + s);
        });

        // Start the application:
        stage.setScene(scene);
        stage.setTitle("Copenhagen Roll & Write");
        stage.show();
    }
}