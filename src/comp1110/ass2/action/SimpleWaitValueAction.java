package comp1110.ass2.action;

import comp1110.ass2.Game;
import comp1110.ass2.component.Player;
import comp1110.ass2.component.PlayerSheet;

/**
 * An abstract base class for actions
 */
public abstract class SimpleWaitValueAction implements ActionLogic {
    public enum SimpleState {
        BEGIN, WAIT, END;
    }

    protected SimpleState state = SimpleState.BEGIN;

    @Override
    public boolean ableToExecute(Game game, Player player, PlayerSheet playerSheet, UIContext context) {
        return this.state == SimpleState.WAIT && this.checkValidCondition(game, player, playerSheet, context);
    }

    @Override
    public boolean execute(Game game, Player player, PlayerSheet playerSheet, UIContext context) {
        if (!this.checkValidCondition(game, player, playerSheet, context))
            return false;

        if (!this.act(game, player, playerSheet, context))
            return false;
        this.state = SimpleState.END;
        context.selectedAction.setValue(Action.NONE);
        return true;
    }

    @Override
    // public boolean isRunning(Game game, Player player, PlayerSheet playerSheet, UIContext context) {
    public boolean isRunning(Game game) {
        return this.state == SimpleState.WAIT;
    }

    @Override
    public boolean ableToStepNext(Game game, Player player, PlayerSheet playerSheet, UIContext context) {
        return this.state == SimpleState.BEGIN;
    }

    @Override
    public boolean stepNext(Game game, Player player, PlayerSheet playerSheet, UIContext context) {
        if (this.state != SimpleState.BEGIN)
            return false;

        if (!this.prepare(game, player, playerSheet, context))
            return false;

        this.state = SimpleState.WAIT;
        return true;
    }

    @Override
    public boolean abort(Game game, Player player, PlayerSheet playerSheet, UIContext context) {
        context.selectedAction.setValue(Action.NONE);
        this.state = SimpleState.END;
        return true; // nothing to abort
    }

    public abstract boolean prepare(Game game, Player player, PlayerSheet playerSheet, UIContext context);

    public abstract boolean checkValidCondition(Game game, Player player, PlayerSheet playerSheet, UIContext context);

    public abstract boolean act(Game game, Player player, PlayerSheet playerSheet, UIContext context);
}
