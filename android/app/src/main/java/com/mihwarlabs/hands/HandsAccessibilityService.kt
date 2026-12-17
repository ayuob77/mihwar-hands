package com.mihwarlabs.hands
import android.accessibilityservice.AccessibilityService
import android.view.accessibility.AccessibilityEvent
/** Reads UI tree (passwords masked) and executes only gate-confirmed actions. Dry-run default. */
class HandsAccessibilityService : AccessibilityService() {
    @Volatile var dryRun: Boolean = true
    override fun onAccessibilityEvent(event: AccessibilityEvent?) { /* snapshot tree, mask isPassword nodes */ }
    override fun onInterrupt() { /* instant stop */ }
    fun stopAll() { dryRun = true }
}
