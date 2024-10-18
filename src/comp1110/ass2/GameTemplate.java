package comp1110.ass2;

import java.util.ArrayList;
import java.util.List;

import comp1110.ass2.GameLogger.Mode;
import comp1110.ass2.component.Dice;
import comp1110.ass2.component.DiceRolls;
import comp1110.ass2.component.FacadeSheet;
import comp1110.ass2.component.Player;
import comp1110.ass2.component.PlayerSheet;
import comp1110.ass2.component.Tile;
import comp1110.ass2.configuration.GameConfiguration;
import comp1110.ass2.configuration.Presents;
import comp1110.ass2.gui.Colour;
import comp1110.ass2.gui.GameGUI;
import comp1110.ass2.gui.LibraryView;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.stage.Stage;

public class GameTemplate extends Application {

    GameGUI gui;
    private List<Player> players;
    private int currentPlayerIndex = 0;
    private FacadeSheet facadeSheet;
    private DiceRolls diceRolls;

    protected Game game = null;
    protected GameConfiguration config = Presents.defaultGameConfig();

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
            this.game.gameStart();
            GameLogger.getLogger().setGuiConsumer(msg -> gui.setMessage(msg));
            GameLogger.getLogger().setLoggerMode(Mode.GUI);

            gui.setMessage("start new game with " + np + " players");

            // TODO: sync initial state
            
            /*
            players = new ArrayList<>();
            for (int i = 0; i < np; i++) {
                Player player = new Player(i, new PlayerSheet(), diceRolls);
                players.add(player);
            }
            currentPlayerIndex = 0;
            Player currentPlayer = players.get(currentPlayerIndex);

            diceRolls = new DiceRolls();
            Dice[] rollResult = diceRolls.roll(); // Roll dices for current player

            List<String> diceColors = new ArrayList<>();
            for (Dice dice : rollResult) {
                diceColors.add(dice.name()); // 使用 dice.name() 获取颜色名称
            }
            gui.setAvailableDice(diceColors);

            List<String> allAvailableTiles = new ArrayList<>();
            for (Tile tile : Tile.values()) {
                Colour colour = tile.getColor();
                int requiredAmount = tile.name.charAt(1) - '0';
                if (diceRolls.checkAmount(colour, requiredAmount)) {
                    allAvailableTiles.add(tile.name());
                }
            }
            gui.setAvailableTiles(allAvailableTiles);
            gui.setAvailableActions(List.of("Bonus", "Change Color", "ReRoll", "Use Again", "Give up"));
            gui.setOnGameAction(actionLabel -> {
                if ("ReRoll".equals(actionLabel)) { // Re-roll the dices
                    Dice[] newRollResult = diceRolls.roll();
                    List<String> newDiceColors = new ArrayList<>();
                    for (Dice dice : newRollResult) {
                        newDiceColors.add(dice.name());
                    }
                    gui.setAvailableDice(newDiceColors); // 更新界面上的骰子显示

                    List<String> newAvailableTiles = new ArrayList<>();
                    for (Tile tile : Tile.values()) {
                        Colour colour = tile.getColor();
                        int requiredAmount = tile.name.charAt(1) - '0';
                        if (diceRolls.checkAmount(colour, requiredAmount)) {
                            newAvailableTiles.add(tile.name());
                        }
                    }
                    gui.setAvailableTiles(newAvailableTiles);
                }
            });
            */
        });

        gui.setOnTilePlaced((p) -> {
            var mark = new LibraryView.LibraryItem(p);
            String tileName = p.getTileName();
            int x = p.getX();
            int y = p.getY();
            int rotateTimes = p.getRotation();

            Player currentPlayer = players.get(currentPlayerIndex);
            Tile selectedTile = Tile.valueOf(tileName); // Get the selected tile

            int[][] shape = selectedTile.rotateTimes(rotateTimes);
            boolean validPlaced = currentPlayer.draw(selectedTile, x, y, rotateTimes,
                    currentPlayer.getPlayerSheet());

            int windowIndex = 0;
            if (validPlaced) {
                // If place validly, set on all grid
                for (int i = 0; i < shape.length; i++) {
                    for (int j = 0; j < shape[i].length; j++) {
                        if (shape[i][j] == 1) {

                            int grid_X = x + j; // 横坐标位置
                            int grid_Y = y + (shape.length - 1 - i); // 纵坐标位置

                            gui.setMessage("Tile placed: " + tileName + " at (" + x + ", " + y + ")");
                            gui.setFacadeSquare(currentPlayer.getPlayerId(), grid_X, grid_Y,
                                    selectedTile.getColor().toString(), p.getWindow(i));
                        }
                    }
                }
                gui.setMessage("Drawn successfully.");
            } else {
                Alert alert = new Alert(AlertType.ERROR);
                alert.setTitle("Invalid Placement");
                alert.setHeaderText(null);
                alert.setContentText("Invalid placement. Please place on a available coordinate.");
                alert.showAndWait();
            }
        });

        gui.setOnDiceSelectionChanged((i) -> {
            List<Integer> selectedDiceIndex = gui.getSelectedDice();
            if (selectedDiceIndex.isEmpty()) {
                List<String> allAvailableTiles = new ArrayList<>();
                for (Tile tile : Tile.values()) {
                    Colour colour = tile.getColor();
                    int requiredAmount = tile.name.charAt(1) - '0';
                    if (diceRolls.checkAmount(colour, requiredAmount)) {
                        allAvailableTiles.add(tile.name());
                    }
                }
                gui.setAvailableTiles(allAvailableTiles);
                return;
            }

            List<Dice> selectedDices = new ArrayList<>();
            Dice[] currentRollResult = diceRolls.getRollResult();
            for (int index : selectedDiceIndex) {
                Dice dice = currentRollResult[index];
                selectedDices.add(dice);
            }

            boolean differentColors = false;
            Dice firstDice = Dice.White;
            for (Dice dice : selectedDices) {
                if (dice != Dice.White && firstDice == Dice.White) {
                    firstDice = dice;
                } else if (dice != Dice.White && dice != firstDice) {
                    differentColors = true;
                    break;
                }
            }

            if (differentColors) {
                Alert alert = new Alert(AlertType.ERROR);
                alert.setTitle("Invalid Dices Chosen");
                alert.setHeaderText(null);
                alert.setContentText("Please choose dices in same color (Include white)");
                alert.showAndWait();
                return;
            }

            Colour chosenColor = firstDice.getColor();
            int diceCount = selectedDices.size();

            List<String> availableTiles = new ArrayList<>();
            for (Tile tile : Tile.values()) {
                if ((firstDice == Dice.White || tile.getColor() == chosenColor)
                        && tile.name.charAt(1) - '0' == diceCount) {
                    availableTiles.add(tile.name());
                }
            }

            gui.setMessage("dice selection: " + gui.getSelectedDice());
            gui.setAvailableTiles(availableTiles);
        });

        gui.setOnTrackSelectionChanged((i) -> {
            gui.setMessage("track selection: " + gui.getSelectedTracks());
        });

        gui.setOnGameAction((s) -> {
            gui.setMessage("action: " + s);
            if (s.equals("Reroll")) {
                diceRolls.roll();
            }
            // gui.setAvailableActions(List.of("Reroll"));
        });

        // TODO：需要关心的地方，confirm没有效果
        gui.setOnConfirm((s) -> {
            // System.out.println("handleConfirm called");
            // if (currentPlacement == null) {
            // gui.setMessage("No tile placement pending. Please select a tile first.");
            // return;
            // }
            //
            // Player currentPlayer = players.get(currentPlayerIndex);
            // String tileName = currentPlacement.getTileName();
            // int x = currentPlacement.getX();
            // int y = currentPlacement.getY();
            // int rotateTimes = currentPlacement.getRotation();
            //
            // Tile selectedTile;
            // try {
            // selectedTile = Tile.valueOf(tileName); // 获取选中的tile
            // } catch (IllegalArgumentException e) {
            // gui.setMessage("Invalid tile name: " + tileName);
            // return;
            // }
            //
            // // 调用draw方法判断放置的有效性
            // boolean validPlaced;
            // try {
            // validPlaced = currentPlayer.draw(selectedTile, x, y, rotateTimes,
            // currentPlayer.getPlayerSheet());
            // } catch (Exception e) {
            // gui.setMessage("Error during tile placement: " + e.getMessage());
            // return;
            // }
            //
            // if (validPlaced) {
            // // 如果放置有效，更新GUI中的建筑显示
            // int[][] shape = selectedTile.getShape();
            // for (int i = 0; i < shape.length; i++) {
            // for (int j = 0; j < shape[i].length; j++) {
            // if (shape[i][j] == 1) {
            // int grid_X = x + i; // 横坐标位置
            // int grid_Y = y + j; // 纵坐标位置
            // gui.setFacadeSquare(currentPlayer.getPlayerNumber(), grid_X, grid_Y,
            // selectedTile.getColor().toString(), true);
            // }
            // }
            // }
            // gui.setMessage("Tile placed successfully: " + tileName + " at (" + x + ", " +
            // y + ")");
            //
            // // 重置 pendingPlacement
            // currentPlacement = null;
            // }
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
