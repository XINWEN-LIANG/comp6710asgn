package comp1110.ass2;

import java.util.ArrayList;
import java.util.List;

public class Game {
    public enum Phase {
        NONE(-1),
        DECIDE(0),
        DRAW(1),
        CHOOSE_ABILITY(2);

        private int id;

        private Phase(int id) {
            this.id = id;
        }
    }

    private FacadeSheet facadeSheet; // A shared FacadeSheet
    List<Player> playerList = new ArrayList<Player>();

    int roundCount = 0;
    int activePlayerIndex = 0;
    Phase state = Phase.DECIDE;

    // Just for check in main method
    public void performAction() {
    }

    public Phase getNextPhase() {
        switch (this.state) {
            case DECIDE:
                return Phase.DRAW;
            case DRAW:
                return Phase.CHOOSE_ABILITY;
            case CHOOSE_ABILITY:
                return Phase.DRAW;
            default:
                return Phase.NONE;
        }
    }
}
