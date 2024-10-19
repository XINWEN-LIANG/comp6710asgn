package comp1110.ass2.action;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;

import comp1110.ass2.Game;
import comp1110.ass2.action.impl.COAGainAbility;
import comp1110.ass2.action.impl.COAOneOAction;
import comp1110.ass2.action.impl.CancelAction;
import comp1110.ass2.action.impl.ColorChangeAction;
import comp1110.ass2.action.impl.DiceBonusAction;
import comp1110.ass2.action.impl.DrawFacadeAction;
import comp1110.ass2.action.impl.GainAbilityAction;
import comp1110.ass2.action.impl.InstantChooseDiceAction;
import comp1110.ass2.action.impl.InstantChooseFacadeAction;
import comp1110.ass2.action.impl.NoneAction;
import comp1110.ass2.action.impl.OneXAction;
import comp1110.ass2.action.impl.PassAction;
import comp1110.ass2.action.impl.RerollDiceAction;
import comp1110.ass2.action.impl.UseAgainAction;
import comp1110.ass2.component.Player;
import comp1110.ass2.component.PlayerSheet;

public class Action {
    public static final Map<String, Action> REGISTRY = new HashMap<>();
    public static final Supplier<ActionLogic> EMPTY_SUPPLIER = NoneAction::new;

    public static Action register(ActionType type, Supplier<ActionLogic> actionSupplier) {
        if (actionSupplier == null)
            actionSupplier = EMPTY_SUPPLIER;
        Action action = new Action(type, actionSupplier);
        Action.REGISTRY.put(ActionType.fullId(type), action);
        return action;
    }

    public static Action getAction(ActionType type) {
        return Action.REGISTRY.getOrDefault(ActionType.fullId(type), Action.NONE);
    }

    public static Action NONE = Action.register(BasicActionType.NONE, NoneAction::new);

    public static Action PASS = Action.register(BasicActionType.PASS, PassAction::new);
    public static Action NEXT = Action.register(BasicActionType.NEXT, PassAction::new);
    public static Action CANCEL = Action.register(BasicActionType.CANCEL, CancelAction::new);

    public static Action ROLL_DICE = Action.register(BasicActionType.ROLL_DICE, null); // ?

    public static Action CHOOSE_DICE = Action.register(BasicActionType.CHOOSE_DICE, InstantChooseDiceAction::new); 
    // this could probably be achieved by updating CHOOSE_FACADE
    public static Action CHOOSE_FACADE = Action.register(BasicActionType.CHOOSE_FACADE, InstantChooseFacadeAction::new); 
    // this is useless since the GUI could call DRAW_FACADE directly
    public static Action DRAW_FACADE = Action.register(BasicActionType.DRAW_FACADE, DrawFacadeAction::new);

    public static Action DICE_BONUS = Action.register(BasicActionType.DICE_BONUS, DiceBonusAction::new);
    public static Action GAIN_ABILITY = Action.register(BasicActionType.GAIN_ABILITY, GainAbilityAction::new);

    public static Action COA_ONE_O = Action.register(BasicActionType.COA_ONE_O, COAOneOAction::new);
    public static Action COA_GAIN_ABILITY = Action.register(BasicActionType.COA_GAIN_ABILITY, COAGainAbility::new);

    public static Action ABILITY_REROLL_DICE = Action.register(BasicActionType.ABILITY_REROLL_DICE,
            RerollDiceAction::new);
    public static Action ABILITY_COLOR_CHANGE = Action.register(BasicActionType.ABILITY_COLOR_CHANGE,
            ColorChangeAction::new);
    public static Action ABILITY_NO_X = Action.register(BasicActionType.ABILITY_NO_X, null);
    public static Action ABILITY_USE_AGAIN = Action.register(BasicActionType.ABILITY_USE_AGAIN, UseAgainAction::new);
    public static Action ABILITY_ONE_X = Action.register(BasicActionType.ABILITY_ONE_X, OneXAction::new);

    protected ActionType type;
    protected boolean instantAction;
    protected Supplier<ActionLogic> actionSupplier;
    protected ActionLogic actionLogic;

    public Action(ActionType type, Supplier<ActionLogic> actionSupplier) {
        this.type = type;
        this.actionSupplier = actionSupplier;
        this.actionLogic = actionSupplier.get();
        this.instantAction = (this.actionLogic instanceof InstantActionLogic);
    }

    public ActionType getActionType() {
        return this.type;
    }

    public boolean isInstant() {
        return this.instantAction;
    }

    public void recreateActionInstance() {
        this.actionLogic = this.actionSupplier.get();
    }

    public boolean execute(Game game, Player player, PlayerSheet playerSheet, UIContext context) {
        return this.actionLogic.execute(game, player, playerSheet, context);
    }

    public boolean ableToExecute(Game game, Player player, PlayerSheet playerSheet, UIContext context) {
        return this.actionLogic.ableToExecute(game, player, playerSheet, context);
    }

    /* methods for non-instant actions */
    // public boolean isRunning(Game game, Player player, PlayerSheet playerSheet, UIContext context) {
    //     return this.actionLogic.isRunning(game, player, playerSheet, context);
    // }
    public boolean isRunning(Game game) {
        return this.actionLogic.isRunning(game);
    }

    public boolean ableToStepNext(Game game, Player player, PlayerSheet playerSheet, UIContext context) {
        return this.actionLogic.ableToStepNext(game, player, playerSheet, context);
    }

    public boolean stepNext(Game game, Player player, PlayerSheet playerSheet, UIContext context) {
        return this.actionLogic.stepNext(game, player, playerSheet, context);
    }

    public boolean abort(Game game, Player player, PlayerSheet playerSheet, UIContext context) {
        return this.actionLogic.abort(game, player, playerSheet, context);
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof Action))
            return false;

        Action actionObj = (Action) obj;
        if (this.getActionType() != actionObj.getActionType())
            return false;

        return this.actionSupplier == actionObj.actionSupplier;
    }
}
