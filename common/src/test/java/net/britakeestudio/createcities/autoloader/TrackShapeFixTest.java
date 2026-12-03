package net.britakeestudio.createcities.autoloader;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class TrackShapeFixTest {
    @Test
    void keepsCorrectEastRamp() {
        assertEquals("ae", TrackShapeFix.correctedShape("ae", true, false));
    }

    @Test
    void flipsMirroredEastRamp() {
        assertEquals("aw", TrackShapeFix.correctedShape("ae", false, true));
    }

    @Test
    void flipsWestShapeThatPointsAtTheWrongSide() {
        assertEquals("ae", TrackShapeFix.correctedShape("aw", true, false));
    }

    @Test
    void keepsCorrectWestRamp() {
        assertEquals("aw", TrackShapeFix.correctedShape("aw", false, true));
    }

    @Test
    void leavesAmbiguousAndOtherShapesAlone() {
        assertEquals("ae", TrackShapeFix.correctedShape("ae", false, false));
        assertEquals("ae", TrackShapeFix.correctedShape("ae", true, true));
        assertEquals("xo", TrackShapeFix.correctedShape("xo", false, true));
        assertEquals("an", TrackShapeFix.correctedShape("an", true, false));
    }
}
