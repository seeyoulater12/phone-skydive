package com.example.phoneskydive

import android.accessibilityservice.AccessibilityService
import android.graphics.Rect
import android.util.Log
import android.view.accessibility.AccessibilityEvent
import android.view.accessibility.AccessibilityNodeInfo

/**
 * Stub Accessibility Service.
 *
 * Reads the current screen tree and logs a dump of it. Later this dump
 * goes to the APEX brain (free Gemini / Groq) together with the spoken
 * push-to-talk command, and the returned action is performed here:
 * tap a node, type into a node, scroll, back, etc.
 *
 * Safety rules to enforce before acting:
 * - Confirm before send / pay / delete or any irreversible action.
 * - Refuse to operate in banking / sensitive apps (blocklist below).
 * - Personal install only.
 */
class SkydiveAccessibilityService : AccessibilityService() {

    override fun onAccessibilityEvent(event: AccessibilityEvent?) {
        val root = rootInActiveWindow ?: return
        if (isBlocked(root.packageName?.toString())) {
            Log.d(TAG, "Blocked package, ignoring screen")
            return
        }
        Log.d(TAG, dumpScreenTree(root))
    }

    override fun onInterrupt() {
        Log.d(TAG, "onInterrupt")
    }

    private fun isBlocked(packageName: String?): Boolean {
        if (packageName == null) return false
        return BLOCKED_PACKAGE_HINTS.any { hint -> packageName.contains(hint) }
    }

    /** Flatten the node tree into readable lines: depth, class, text, bounds, flags. */
    fun dumpScreenTree(root: AccessibilityNodeInfo): String {
        val out = StringBuilder()
        dumpNode(root, 0, out)
        return out.toString()
    }

    private fun dumpNode(node: AccessibilityNodeInfo, depth: Int, out: StringBuilder) {
        val bounds = Rect()
        node.getBoundsInScreen(bounds)
        out.append("  ".repeat(depth))
        out.append(node.className).append(" ")
        out.append("text=").append(node.text).append(" ")
        out.append("desc=").append(node.contentDescription).append(" ")
        out.append("bounds=").append(bounds).append(" ")
        out.append("clickable=").append(node.isClickable).append(" ")
        out.append("editable=").append(node.isEditable).append("\n")
        for (i in 0 until node.childCount) {
            node.getChild(i)?.let { child -> dumpNode(child, depth + 1, out) }
        }
    }

    companion object {
        private const val TAG = "phone-skydive"
        // Extend with real banking / sensitive package names; never act there.
        private val BLOCKED_PACKAGE_HINTS = listOf("bank", "wallet", "pay")
    }
}
