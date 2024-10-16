package comp1110.ass2.action;

import java.util.HashMap;
import java.util.Map;

import comp1110.ass2.Player;
import comp1110.ass2.PlayerSheet;

public abstract class AbstractAction {
    public static Map<String, AbstractAction> REGISTRY = new HashMap<>();

    public static AbstractAction register(AbstractAction actionImplementation) {
        AbstractAction.REGISTRY.put(ActionType.fullId(actionImplementation.getActionType()), actionImplementation);
        return actionImplementation;
    }

    public static AbstractAction PASS = AbstractAction.register(new PassAction(BasicActionType.PASS, true));

    protected ActionType type = null;
    protected boolean instantAction = true;

    public AbstractAction(ActionType type, boolean isInstant) {
        this.type = type;
        this.instantAction = isInstant;
    }

    public ActionType getActionType() {
        return this.type;
    }

    public boolean isInstant() {
        return this.instantAction;
    }

    public abstract boolean execute(Player player, PlayerSheet playerSheet, UIContext context);
    // return false - execute fail

    public abstract boolean ableToExecute(Player player, PlayerSheet playerSheet, UIContext context);
    // return false - not able to start / execute

    // methods for non-instant actions
    public abstract boolean ableToStepNext(Player player, PlayerSheet playerSheet, UIContext context);
    // return false - not able to setp next

    public abstract boolean stepNext(Player player, PlayerSheet playerSheet, UIContext context);
    // return false - failed to step to next

    public abstract boolean abort(Player player, PlayerSheet playerSheet, UIContext context);
    // return false - abort fail
}
