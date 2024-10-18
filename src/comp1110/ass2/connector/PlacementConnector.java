package comp1110.ass2.connector;

import comp1110.ass2.component.BuildContext;
import comp1110.ass2.gui.Placement;
import comp1110.ass2.gui.GUIHack;

public class PlacementConnector {
    public static BuildContext.Rotation ui2InternalRotation(int rotationNumber) {
        switch (rotationNumber) {
            case 0:
                return BuildContext.Rotation.NO_ROTATION;
            case 1:
                return BuildContext.Rotation.CLOCKWISE_90;
            case 2:
                return BuildContext.Rotation.CLOCKWISE_180;
            case 3:
                return BuildContext.Rotation.CLOCKWISE_270;
            default:
                return BuildContext.Rotation.NO_ROTATION;
        }

    }

    public static BuildContext ui2BuildContext(Placement placement) {
        return GUIHack.placementToBuildContext(placement);
    }
}
