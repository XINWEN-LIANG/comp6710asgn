package comp1110.ass2.action;


public enum BasicActionType implements ActionType {
    NONE("none"),
    PASS("pass"),
    NEXT("next"),
    CANCEL("cancel"),

    ROLL_DICE("roll_dice"),
    CHOOSE_DICES("choose_dice"),
    CHOOSE_FACADE("choose_facade"),
    DRAW_FACADE("draw_facade"),
    DICE_BONUS("dice_binus"),
    GAIN_ABILITY("gain_ability"),

    COA_ONE_O("coa_one_o"),
    COA_GAIN_ABILITY("coa_gain_ability"),

    ABILITY_REROLL_DICE("ability_reroll_dice"),
    ABILITY_COLOR_CHANGE("ability_color_change"),
    ABILITY_NO_X("ability_no_x"),
    ABILITY_USE_AGAIN("ability_use_again"),
    ABILITY_ONE_X("ability_one_x");

    protected String namespace;
    protected String identifier;

    private BasicActionType(String id){
        this.namespace = "basic";
        this.identifier = id;
    }

    @Override
    public String nameSpace() {
        return this.namespace;
    }

    @Override
    public String id() {
        return this.identifier;
    }
}
