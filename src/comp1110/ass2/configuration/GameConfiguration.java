package comp1110.ass2.configuration;

public class GameConfiguration {
    public int playerCount;
    public int winScore;
    
    public int diceCount;
    protected FacadeSheetConfig facadeSheetConfig = new FacadeSheetConfig();
    protected AbilitySheetConfig abilitySheetConfig = new AbilitySheetConfig();
    protected BuildingConfig buildingConfig = new BuildingConfig();

    public FacadeSheetConfig getFacadeSheetConfig() {
        return facadeSheetConfig;
    }

    public AbilitySheetConfig getAbilitySheetConfig() {
        return abilitySheetConfig;
    }

    public BuildingConfig getBuildingConfig() {
        return buildingConfig;
    }

    public void setFacadeSheetConfig(FacadeSheetConfig facadeSheetConfig) {
        this.facadeSheetConfig = facadeSheetConfig;
    }

    public void setAbilitySheetConfig(AbilitySheetConfig abilitySheetConfig) {
        this.abilitySheetConfig = abilitySheetConfig;
    }

    public void setBuildingConfig(BuildingConfig buildingConfig) {
        this.buildingConfig = buildingConfig;
    }
}
