package comp1110.ass2;

import comp1110.ass2.*;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class D2CTest {
    PlayerSheet playerSheet = new PlayerSheet();
    Player player = new Player(1, playerSheet);
    Player player2 = new Player(2, playerSheet);

    @Test
    public void testValidFacade() {
        assertTrue(player.chooseFacade(Facade.R2));
        assertTrue(player.chooseFacade(Facade.R3));
        assertTrue(player.chooseFacade(Facade.R4a));
        assertTrue(player.chooseFacade(Facade.R4b));
        assertTrue(player.chooseFacade(Facade.B2));
    }

    @Test
    public void testInvalidFacade() {
        assertFalse(player.chooseFacade(Facade.B3));
        assertFalse(player.chooseFacade(Facade.R5));
        assertFalse(player.chooseFacade(Facade.P2));
        assertFalse(player.chooseFacade(Facade.Y3));
        assertFalse(player.chooseFacade(Facade.G4L));
    }

    @Test
    public void testOverlap() {
        assertFalse(player.draw(Facade.Y3, 1, 8, 0, playerSheet));
        assertFalse(player.draw(Facade.Y3, 2, 8, 3, playerSheet));
    }

    @Test
    public void testNoSupport() {
        assertFalse(player.draw(Facade.Y3, 1, 7, 3, playerSheet));
    }

    @Test
    public void testOutOfBoarder() {
        assertFalse(player.draw(Facade.Y3, 4, 8, 1, playerSheet));
    }
}
