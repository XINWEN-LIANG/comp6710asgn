//package comp1110.ass2;
//
//import org.junit.jupiter.api.Test;
//
//import comp1110.ass2.component.DiceRolls;
//import comp1110.ass2.component.FacadeSheet;
//import comp1110.ass2.component.Player;
//import comp1110.ass2.component.PlayerSheet;
//import comp1110.ass2.component.Tile;
//
//import static org.junit.jupiter.api.Assertions.assertFalse;
//import static org.junit.jupiter.api.Assertions.assertTrue;
//
//public class D2CTest {
//    PlayerSheet playerSheet = new PlayerSheet();
//    FacadeSheet facadeSheet = new FacadeSheet();
//    Player player = new Player(1, playerSheet, new DiceRolls());
//    Player player2 = new Player(2, playerSheet, new DiceRolls());
//
//    @Test
//    public void testValidFacade() {
//        assertTrue(player.chooseTile(Tile.R2, facadeSheet));
//        assertTrue(player.chooseTile(Tile.R3, facadeSheet));
//        assertTrue(player.chooseTile(Tile.R4a, facadeSheet));
//        assertTrue(player.chooseTile(Tile.R4b, facadeSheet));
//        assertTrue(player.chooseTile(Tile.B2, facadeSheet));
//    }
//
//    @Test
//    public void testInvalidFacade() {
//        assertFalse(player.chooseTile(Tile.B3, facadeSheet));
//        assertFalse(player.chooseTile(Tile.R5, facadeSheet));
//        assertFalse(player.chooseTile(Tile.P2, facadeSheet));
//        assertFalse(player.chooseTile(Tile.Y3, facadeSheet));
//        assertFalse(player.chooseTile(Tile.G4L, facadeSheet));
//    }
//
//    @Test
//    public void testOverlap() {
//        assertFalse(player.draw(Tile.Y3, 1, 8, 0, playerSheet));
//        assertFalse(player.draw(Tile.Y3, 2, 8, 3, playerSheet));
//    }
//
//    @Test
//    public void testNoSupport() {
//        assertFalse(player.draw(Tile.Y3, 1, 7, 3, playerSheet));
//    }
//
//    @Test
//    public void testOutOfBoarder() {
//        assertFalse(player.draw(Tile.Y3, 4, 8, 1, playerSheet));
//    }
//}
