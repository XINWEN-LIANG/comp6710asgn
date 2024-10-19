package comp1110.ass2.configuration;

import java.util.Arrays;

import comp1110.ass2.component.AbilityTrack;
import comp1110.ass2.component.AbilityTrack.CellType;
import comp1110.ass2.component.AbilityType;
import comp1110.ass2.component.FacadeTile;
import comp1110.ass2.component.GameColor;
import comp1110.ass2.component.ResourceTracker;

public class Presents {
    public static GameConfiguration defaultGameConfig() {
        GameConfiguration gameConfiguration = new GameConfiguration();
        gameConfiguration.playerCount = 3;
        gameConfiguration.winScore = 12;
        gameConfiguration.diceCount = 5;

        gameConfiguration.facadeSheetConfig = defaultFacadeSheetConfig();
        gameConfiguration.abilitySheetConfig = defaultAbilitySheetConfig();
        gameConfiguration.buildingConfig = defaultBuildingConfig();
        gameConfiguration.initialResource = defaultInitialResource();

        return gameConfiguration;
    }

    /**
     * predefined list of facade tiles
     * -1 -> infinite
     * 1/2 -> the count
     */
    public static FacadeSheetConfig defaultFacadeSheetConfig() {
        FacadeSheetConfig facadeSheetConfig = new FacadeSheetConfig();
        facadeSheetConfig.tileList = Arrays.asList(
                FacadeTile.R2, FacadeTile.R3, FacadeTile.R4, FacadeTile.R5,
                FacadeTile.B2, FacadeTile.B3, FacadeTile.B4L, FacadeTile.B4R, FacadeTile.B5,
                FacadeTile.P2, FacadeTile.P3, FacadeTile.P4, FacadeTile.P5,
                FacadeTile.G2, FacadeTile.G3, FacadeTile.G4L, FacadeTile.G4R, FacadeTile.G5,
                FacadeTile.Y2, FacadeTile.Y3, FacadeTile.Y4L, FacadeTile.Y4R, FacadeTile.Y5,
                FacadeTile.S1X, FacadeTile.S1O);
        facadeSheetConfig.tileCount = Arrays.asList(
                -1, -1, 2, 1,
                -1, -1, 1, 1, 1,
                -1, -1, 2, 1,
                -1, -1, 1, 1, 1,
                -1, -1, 1, 1, 1, 
                -1, -1);

        return facadeSheetConfig;
    }

    /**
     * the colors of ability track and their corresponding cell types and ability types
     */
    public static AbilitySheetConfig defaultAbilitySheetConfig() {
        AbilitySheetConfig abilitySheetConfig = new AbilitySheetConfig();
        abilitySheetConfig.trackColor = Arrays.asList(GameColor.RED, GameColor.BLUE, GameColor.PURPLE, GameColor.GREEN,
                GameColor.YELLOW);
        abilitySheetConfig.tracks = Arrays.asList(
                new AbilityTrack(GameColor.RED, new CellType[] {
                        CellType.BONUS, CellType.ABILITY, CellType.BONUS, CellType.ABILITY, CellType.ABILITY,
                        CellType.ABILITY, CellType.EMPTY, CellType.EMPTY, CellType.GET_2_POINTS }, AbilityType.REROLL),
                new AbilityTrack(GameColor.BLUE, new CellType[] {
                        CellType.BONUS, CellType.ABILITY, CellType.EMPTY, CellType.ABILITY, CellType.BONUS,
                        CellType.ABILITY, CellType.EMPTY, CellType.EMPTY, CellType.GET_2_POINTS }, AbilityType.NO_X),
                new AbilityTrack(GameColor.PURPLE, new CellType[] {
                        CellType.BONUS, CellType.EMPTY, CellType.ABILITY, CellType.BONUS, CellType.ABILITY,
                        CellType.EMPTY, CellType.ABILITY, CellType.EMPTY, CellType.GET_2_POINTS }, AbilityType.ONE_X),
                new AbilityTrack(GameColor.GREEN, new CellType[] {
                        CellType.BONUS, CellType.EMPTY, CellType.EMPTY, CellType.ABILITY, CellType.BONUS,
                        CellType.EMPTY, CellType.ABILITY, CellType.ABILITY, CellType.GET_2_POINTS },
                        AbilityType.COLOR_CHANGE),
                new AbilityTrack(GameColor.YELLOW, new CellType[] {
                        CellType.BONUS, CellType.EMPTY, CellType.ABILITY, CellType.BONUS, CellType.EMPTY,
                        CellType.ABILITY, CellType.ABILITY, CellType.EMPTY, CellType.GET_2_POINTS },
                        AbilityType.USE_AGAIN));

        return abilitySheetConfig;
    }

    /**
     * width and height, the positions of CoA
     */
    public static BuildingConfig defaultBuildingConfig() {
        BuildingConfig buildingConfig = new BuildingConfig();
        buildingConfig.width = 5;
        buildingConfig.height = 9;
        buildingConfig.coaColumn = new int[] { 1, 3 };
        buildingConfig.coaRow = new int[] { 1, 3, 5 };

        return buildingConfig;
    }

    public static ResourceTracker defaultInitialResource(){
        ResourceTracker resource = new ResourceTracker();
        resource.getAbilityAmountMap().put(AbilityType.REROLL, 2);
        return resource;
    }

    public static ResourceTracker richInitialResource(){
        ResourceTracker resource = new ResourceTracker();
        resource.getAbilityAmountMap().put(AbilityType.REROLL, 20);
        resource.getAbilityAmountMap().put(AbilityType.COLOR_CHANGE, 20);
        resource.getAbilityAmountMap().put(AbilityType.NO_X, 20);
        resource.getAbilityAmountMap().put(AbilityType.ONE_X, 20);
        resource.getAbilityAmountMap().put(AbilityType.USE_AGAIN, 20);
        resource.getBonusMap().put(GameColor.RED, 20);
        resource.getBonusMap().put(GameColor.BLUE, 20);
        resource.getBonusMap().put(GameColor.PURPLE, 20);
        resource.getBonusMap().put(GameColor.GREEN, 20);
        resource.getBonusMap().put(GameColor.YELLOW, 20);
        return resource;
    }
}
