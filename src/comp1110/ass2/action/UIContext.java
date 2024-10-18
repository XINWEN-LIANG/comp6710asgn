package comp1110.ass2.action;

import java.util.List;
import java.util.ArrayList;

import comp1110.ass2.component.BuildContext;
import comp1110.ass2.component.DiceRolls;
import comp1110.ass2.component.FacadeTile;
import comp1110.ass2.component.GameColor;
import comp1110.ass2.util.TrackedField;

public class UIContext {
    public TrackedField<Integer> playerCount = new TrackedField<Integer>(0);
    public TrackedField<List<Boolean>> aiList = new TrackedField<List<Boolean>>(new ArrayList<>());
    public TrackedField<List<Integer>> diceSelectionIndices = new TrackedField<List<Integer>>(new ArrayList<>());
    public TrackedField<FacadeTile> selectedTile = new TrackedField<FacadeTile>(null);
    public TrackedField<BuildContext> buildContext = new TrackedField<BuildContext>(null);
    public TrackedField<GameColor> abilityTrackSelection = new TrackedField<GameColor>(GameColor.WHITE);
    public TrackedField<Action> selectedAction = new TrackedField<Action>(Action.NONE);
    
    public TrackedField<DiceRolls> dice = new TrackedField<DiceRolls>(null);
    public TrackedField<List<FacadeTile>> availableTiles = new TrackedField<List<FacadeTile>>(new ArrayList<>());
}
