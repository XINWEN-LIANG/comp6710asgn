package comp1110.ass2;

import comp1110.ass2.gui.*;
import javafx.application.Application;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.util.List;

public class GameTemplate extends Application {

    GameGUI gui;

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
		gui.setAvailableTiles(List.of("R2", "R3", "R4", "R5", "B2", "B3", "B4L", "B4R", "B5"));
		gui.setAvailableDice(List.of("Red", "White", "Blue", "Red", "Red"));
		gui.setAvailableActions(List.of("Reroll", "Give up"));
	    });

	gui.setOnTilePlaced((p) -> {
		String tileName = p.getTileName();
		gui.setMessage("tile placed: " + p);
//		if (!currentPlayer.chooseTile(p)) {
//			// 如果不符合规则，结束游戏
//			gui.endGame(new int[4]);
//			return;
//		}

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
