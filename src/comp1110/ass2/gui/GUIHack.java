package comp1110.ass2.gui;

import comp1110.ass2.component.BuildContext;
import comp1110.ass2.connector.PlacementConnector;
import comp1110.ass2.connector.TileConnector;
import comp1110.ass2.gui.LibraryView.LibraryItem;

public class GUIHack {
    public static BuildContext placementToBuildContext(Placement placement) {
        boolean[] windows = placement.windows;
        boolean hasX = false;
        int xX = -1;
        int xY = -1;
        for (int i = 0; i < windows.length; i++) {
            if (!windows[i]) {
                hasX = true;
                int[][] tile = LibraryItem.tiles.get(placement.tileName);
                xX = tile[0][i];
                xY = tile[1][i];
            }
        }
        return new BuildContext(
                TileConnector.ui2InternalTile(placement.tileName),
                placement.x,
                placement.y,
                PlacementConnector.ui2InternalRotation(placement.rotation),
                hasX, xX, xY);
    }

    
}
