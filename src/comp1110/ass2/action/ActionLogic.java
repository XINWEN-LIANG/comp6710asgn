package comp1110.ass2.action;

import comp1110.ass2.component.Player;
import comp1110.ass2.component.PlayerSheet;

// all class implementing this interface must have a no-argument constructor.
public interface ActionLogic {

    public boolean execute(Player player, PlayerSheet playerSheet, UIContext context);
    // return false - execute fail

    public boolean ableToExecute(Player player, PlayerSheet playerSheet, UIContext context);
    // return false - not able to execute (execute in non-instant action means final execution)

    /* methods for non-instant actions */
    public boolean isRunning(Player player, PlayerSheet playerSheet, UIContext context);
    // return false - not running

    public boolean ableToStepNext(Player player, PlayerSheet playerSheet, UIContext context);
    // return false - not able to start / step next

    public boolean stepNext(Player player, PlayerSheet playerSheet, UIContext context);
    // return false - failed to step to next

    public boolean abort(Player player, PlayerSheet playerSheet, UIContext context);
    // return false - abort fail

}
