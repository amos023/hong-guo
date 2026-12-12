package com.hmodule.controls

enum class DoubleTapAction { CLEAN_SCREEN, COMMENT }

object DoubleTapRouter {
    /**
     * Full-screen double tap opens the comment panel. The left/right split is
     * intentionally gone: clean screen keeps its own entry and no longer
     * competes with the comment gesture.
     */
    fun action(rawX: Float, windowLeft: Int, windowWidth: Int): DoubleTapAction = DoubleTapAction.COMMENT
}
