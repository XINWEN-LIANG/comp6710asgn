package comp1110.ass2.action;

import java.util.List;

import comp1110.ass2.component.BuildContext;
import comp1110.ass2.component.DiceRolls;
import comp1110.ass2.component.FacadeTile;
import comp1110.ass2.util.TrackedField;

public class UIContext {
    TrackedField<DiceRolls> dice;
    TrackedField<List<Integer>> diceSelection;
    TrackedField<FacadeTile> selectedTile;
    TrackedField<BuildContext> buildContext;
    TrackedField<List<Integer>> abilitySelection;
    TrackedField<Action> selectedAction;
}
