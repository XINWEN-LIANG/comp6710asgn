//package comp1110.ass2;
//
//import comp1110.ass2.component.AbilityTrack;
//import comp1110.ass2.component.FacadeSheet;
//import comp1110.ass2.component.Tile;
//import comp1110.ass2.gui.Colour;
//import org.junit.jupiter.api.Test;
//import static org.junit.jupiter.api.Assertions.*;
//
//public class D2DTest {
//
//    @Test
//    public void testAbilityTrackUnlocked(){
//        boolean[] track = {true,true,true,true,false,false,false,false,false};
//        AbilityTrack.RED.setTrack(track);
//        AbilityTrack redTrack = AbilityTrack.RED;
//
//        assertTrue(redTrack.isUnlocked(Colour.RED,0));
//        assertFalse(redTrack.isUnlocked(Colour.RED,6));
//        assertFalse(redTrack.isUnlocked(Colour.BLUE,3));
//    }
//
//    @Test
//    public void testFacadeUsed(){
//        FacadeSheet facadeSheet = new FacadeSheet(); // All false - no facade is used
//
//        assertTrue(facadeSheet.use(1, 2)); // Mark (1,2) as used
//        assertTrue(facadeSheet.isUsed(1,2)); // Check (1,2) is used
//        assertFalse(facadeSheet.isUsed(0,0)); // Check (0,0) is not used
//        assertFalse(facadeSheet.use(1, 2)); // Use again, but (1,2) is already used before, return false
//    }
//
//    @Test
//    public void testRotate(){
//        Tile.B4R.rotateTimes(1); // The rotated status will not return to initial, just for D2D
//        int[][] afterShape = Tile.B4R.getShape();
//        int[][] expectedShape = {{1, 1, 1}, {1, 0, 0}};
//        assertArrayEquals(afterShape, expectedShape);
//    }
//}