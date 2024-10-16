package comp1110.ass2;

import comp1110.ass2.configuration.GameConfiguration;

public class PlayerSheet {
    Building building;
    AbilitySheet abilitySheet;
    FacadeSheet facadeSheet;

    public PlayerSheet(Building building, AbilitySheet abilitySheet, FacadeSheet facadeSheet) {
        this.building = building;
        this.abilitySheet = abilitySheet;
        this.facadeSheet = facadeSheet;
    }

    public PlayerSheet(GameConfiguration config) {
        this(
                new Building(config.getBuildingConfig()),
                new AbilitySheet(config.getAbilitySheetConfig()),
                new FacadeSheet(config.getFacadeSheetConfig()));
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

    public void setBuilding(Building building) {
        this.building = building;
    }

    public void setAbilitySheet(AbilitySheet abilitySheet) {
        this.abilitySheet = abilitySheet;
    }

    public void setFacadeSheet(FacadeSheet facadeSheet) {
        this.facadeSheet = facadeSheet;
    }
}