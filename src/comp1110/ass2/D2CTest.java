package comp1110.ass2;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class D2CTest {
    PlayerSheet playerSheet = new PlayerSheet();
    Player player = new Player(1, playerSheet);
    Player player2 = new Player(2, playerSheet);

    @Test
    public void testValidFacade() {
        assertTrue(player.chooseTile(Tile.R2));
        assertTrue(player.chooseTile(Tile.R3));
        assertTrue(player.chooseTile(Tile.R4a));
        assertTrue(player.chooseTile(Tile.R4b));
        assertTrue(player.chooseTile(Tile.B2));
    }

    @Test
    public void testInvalidFacade() {
        assertFalse(player.chooseTile(Tile.B3));
        assertFalse(player.chooseTile(Tile.R5));
        assertFalse(player.chooseTile(Tile.P2));
        assertFalse(player.chooseTile(Tile.Y3));
        assertFalse(player.chooseTile(Tile.G4L));
    }

    @Test
    public void testOverlap() {
        assertFalse(player.draw(Tile.Y3, 1, 8, 0, playerSheet));
        assertFalse(player.draw(Tile.Y3, 2, 8, 3, playerSheet));
    }

    @Test
    public void testNoSupport() {
        assertFalse(player.draw(Tile.Y3, 1, 7, 3, playerSheet));
    }

    @Test
    public void testOutOfBoarder() {
        assertFalse(player.draw(Tile.Y3, 4, 8, 1, playerSheet));
    }
}
