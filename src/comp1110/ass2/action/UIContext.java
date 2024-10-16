package comp1110.ass2.action;

import java.util.List;

import comp1110.ass2.BuildContext;
import comp1110.ass2.FacadeTile;
import comp1110.ass2.util.TrackedField;

public class UIContext {
    TrackedField<List<Integer>> diceSelection;
    TrackedField<FacadeTile> selectedTile;
    TrackedField<BuildContext> buildContext;
    TrackedField<List<Integer>> abilitySelection;
}
