package comp1110.ass2;

import comp1110.ass2.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class D2CTest {
    PlayerSheet playerSheet = new PlayerSheet();
    FacadeSheet facadeSheet = new FacadeSheet();
    Player player = new Player(1, playerSheet);

    @Test
    public void ValidFacadeTest() {
        assertTrue(player.chooseFacade(Facade.R2));
        assertTrue(player.chooseFacade(Facade.R3));
        assertTrue(player.chooseFacade(Facade.R4a));
        assertTrue(player.chooseFacade(Facade.R4b));
        assertTrue(player.chooseFacade(Facade.B2));
    }

    @Test
    public void InvalidFacadeTest(){
        assertFalse(player.chooseFacade(Facade.B3));
        assertFalse(player.chooseFacade(Facade.R5));
        assertFalse(player.chooseFacade(Facade.P2));
        assertFalse(player.chooseFacade(Facade.Y3));
        assertFalse(player.chooseFacade(Facade.G4L));
    }
}
