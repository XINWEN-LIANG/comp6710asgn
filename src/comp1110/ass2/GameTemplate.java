package comp1110.ass2;

import comp1110.ass2.gui.*;
import javafx.application.Application;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.util.ArrayList;
import java.util.List;
import comp1110.ass2.DiceRolls.*;

public class GameTemplate extends Application {

    GameGUI gui;
	Player currentPlayer;
	private FacadeSheet facadeSheet;
	DiceRolls diceRolls = new DiceRolls();

    @Override
    public void start(Stage stage) throws Exception {
        gui = new GameGUI();
        Scene scene = new Scene(gui, GameGUI.WINDOW_WIDTH, GameGUI.WINDOW_HEIGHT);

	// This is where you should set up callbacks (or at least one
	// callback, for the start-of-game event).

	// The following are only provided as examples; you should
	// replace them with your own.

	gui.setOnStartGame((np, isAI) -> {
		gui.setMessage("start new game with " + np + " players");
		facadeSheet = new FacadeSheet(); // 初始化 FacadeSheet
		Dice[] rollResult = diceRolls.roll();
		currentPlayer = new Player(1, new PlayerSheet(), diceRolls); // 初始化当前玩家
		List<String> diceColors = new ArrayList<>();
		for (Dice dice : rollResult) {
			diceColors.add(dice.name()); // 使用 dice.name() 获取颜色名称
		}
		gui.setAvailableDice(diceColors);
		List<String> availableTiles = currentPlayer.getAvailableTiles(facadeSheet);
		gui.setAvailableTiles(availableTiles);
		gui.setAvailableActions(List.of("Bonus","Change Color","ReRoll","Use Again", "Give up"));
	    });

	gui.setOnTilePlaced((p) -> {
		String tileName = p.getTileName();
		gui.setMessage("tile placed: " + p);

		if (p.getTileName().equals("R5")) //写出规则，candidate不能选的情况
		    gui.endGame(new int[4]);
	    });

	gui.setOnDiceSelectionChanged((i) -> {
		gui.setMessage("dice selection: " + gui.getSelectedDice());
	    });

	gui.setOnTrackSelectionChanged((i) -> {
		gui.setMessage("track selection: " + gui.getSelectedTracks());
	    });

	gui.setOnGameAction((s) -> {
		gui.setMessage("action: " + s);
		if (s.equals("Give up"))
		    gui.setAvailableActions(List.of("Reroll"));
	    });

	//TODO：需要关心的地方，confirm没有效果
	gui.setOnConfirm((s) -> {
		// 获取placement的信息，检查是否能放置（可能已经实现了），再放
		gui.setMessage("confirm: " + s);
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
