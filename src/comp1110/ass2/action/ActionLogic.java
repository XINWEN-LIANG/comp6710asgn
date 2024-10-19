package comp1110.ass2.action;

import comp1110.ass2.Game;
import comp1110.ass2.component.Player;
import comp1110.ass2.component.PlayerSheet;

// all class implementing this interface must have a no-argument constructor.
public interface ActionLogic {

    public boolean ableToExecute(Game game, Player player, PlayerSheet playerSheet, UIContext context);
    // return false - not able to execute (execute in non-instant action means final execution)

    public boolean execute(Game game, Player player, PlayerSheet playerSheet, UIContext context);
    // return false - execute fail

    /* methods for non-instant actions */
    // public boolean isRunning(Game game, Player player, PlayerSheet playerSheet, UIContext context);
    public boolean isRunning(Game game);
    // return false - not running

    public boolean ableToStepNext(Game game, Player player, PlayerSheet playerSheet, UIContext context);
    // return false - not able to start / step next

    public boolean stepNext(Game game, Player player, PlayerSheet playerSheet, UIContext context);
    // return false - failed to step to next

    public boolean abort(Game game, Player player, PlayerSheet playerSheet, UIContext context);
    // return false - abort fail

}
