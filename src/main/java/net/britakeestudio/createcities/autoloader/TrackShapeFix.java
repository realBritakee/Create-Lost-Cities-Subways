package net.britakeestudio.createcities.autoloader;

/**
 * Lost Cities mirrors a ramp part but leaves the Create track shape alone, so a mirrored ramp
 * keeps "ae" (rising east) although it now rises west. The rule below picks the right shape from
 * where the next higher track block really is. Pure logic, no Minecraft classes, so it is unit tested.
 */
public final class TrackShapeFix {
    public static final String ASCENDING_EAST = "ae";
    public static final String ASCENDING_WEST = "aw";

    private TrackShapeFix() {
    }

    /**
     * @param shape      current shape name of the track block
     * @param trackEast  a track block exists one step east and one block higher
     * @param trackWest  a track block exists one step west and one block higher
     * @return the shape the block should have (the same string when nothing has to change)
     */
    public static String correctedShape(String shape, boolean trackEast, boolean trackWest) {
        if (ASCENDING_EAST.equals(shape) && !trackEast && trackWest) {
            return ASCENDING_WEST;
        }
        if (ASCENDING_WEST.equals(shape) && !trackWest && trackEast) {
            return ASCENDING_EAST;
        }
        return shape;
    }
}
