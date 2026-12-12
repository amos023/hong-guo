package com.hmodule.controls

import org.junit.Assert.assertEquals
import org.junit.Test

class DoubleTapRouterTest {
    @Test fun upperThirdIsTopAndTheRestIsBottom() {
        assertEquals(DoubleTapZone.TOP, DoubleTapRouter.zone(0f, 0, 2400))
        assertEquals(DoubleTapZone.TOP, DoubleTapRouter.zone(799f, 0, 2400))
        assertEquals(DoubleTapZone.BOTTOM, DoubleTapRouter.zone(800f, 0, 2400))
        assertEquals(DoubleTapZone.BOTTOM, DoubleTapRouter.zone(2100f, 0, 2400))
    }

    @Test fun offsetWindowKeepsTheSplitRelative() {
        assertEquals(DoubleTapZone.TOP, DoubleTapRouter.zone(135f + 500f, 135, 2400))
        assertEquals(DoubleTapZone.BOTTOM, DoubleTapRouter.zone(135f + 900f, 135, 2400))
    }

    @Test fun unknownHeightFallsBackToBottom() {
        assertEquals(DoubleTapZone.BOTTOM, DoubleTapRouter.zone(10f, 0, 0))
    }
}
