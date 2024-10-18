package comp1110.ass2.component;

import comp1110.ass2.configuration.GameConfiguration;

/**
 * Represents a player sheet， include building, abilities, facade layout, and dice rolls.
 */
public class PlayerSheet {
    protected Building building;
    protected AbilitySheet abilitySheet;
    protected FacadeSheet facadeSheet;
    protected DiceRolls diceRolls;

    public PlayerSheet(Building building, AbilitySheet abilitySheet, FacadeSheet facadeSheet, int diceCount) {
        this.building = building;
        this.abilitySheet = abilitySheet;
        this.facadeSheet = facadeSheet;
        this.diceRolls = new DiceRolls(diceCount);
    }

    public PlayerSheet(GameConfiguration config) {
        this(
                new Building(config.getBuildingConfig()),
                new AbilitySheet(config.getAbilitySheetConfig()),
                new FacadeSheet(config.getFacadeSheetConfig()),
                config.diceCount);
    }

    public Building getBuilding() {
        return this.building;
    }

    public AbilitySheet getAbilitySheet() {
        return abilitySheet;
    }

    public FacadeSheet getFacadeSheet() {
        return facadeSheet;
    }

    public DiceRolls getDiceRolls() {
        return diceRolls;
    }

    public void setBuilding(Building building) {
        this.building = building;
    }

    public void setAbilitySheet(AbilitySheet abilitySheet) {
        this.abilitySheet = abilitySheet;
    }

    public void setFacadeSheet(FacadeSheet facadeSheet) {
        this.facadeSheet = facadeSheet;
    }

    public void setDiceRolls(DiceRolls diceRolls) {
        this.diceRolls = diceRolls;
    }
}