package com.hmodule.controls

enum class DoubleTapAction { CLEAN_SCREEN, COMMENT }

/** Upper third vs. the remaining lower two thirds of the player window. */
enum class DoubleTapZone { TOP, BOTTOM }

object DoubleTapRouter {
    /**
     * Splits the player vertically: a double tap in the upper third is TOP, everything below is
     * BOTTOM. Which action each zone runs is a user setting, read by the hook.
     */
    fun zone(rawY: Float, windowTop: Int, windowHeight: Int): DoubleTapZone {
        if (windowHeight <= 0) return DoubleTapZone.BOTTOM
        return if (rawY < windowTop + windowHeight / 3f) DoubleTapZone.TOP else DoubleTapZone.BOTTOM
    }
}
