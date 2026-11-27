package com.qingping.app

import android.accessibilityservice.AccessibilityService
import android.view.accessibility.AccessibilityEvent
import android.view.accessibility.AccessibilityNodeInfo

class AdBlockAccessibilityService : AccessibilityService() {
    private val skipWords = listOf("跳过", "关闭广告", "关闭", "跳过广告", "skip", "close")
    private val adWords = listOf("广告", "ad", "sponsored", "开屏")

    override fun onAccessibilityEvent(event: AccessibilityEvent?) {
        if (event == null) return
        if (event.eventType != AccessibilityEvent.TYPE_WINDOW_STATE_CHANGED && event.eventType != AccessibilityEvent.TYPE_WINDOW_CONTENT_CHANGED) return
        val root = rootInActiveWindow ?: return
        val packageName = event.packageName?.toString() ?: return
        if (packageName == applicationContext.packageName) return

        val clicked = findAndClick(root, skipWords)
        if (clicked) {
            StatsStore(this).increment(packageName)
        }
    }

    private fun findAndClick(root: AccessibilityNodeInfo, words: List<String>): Boolean {
        for (word in words) {
            val nodes = root.findAccessibilityNodeInfosByText(word)
            for (node in nodes) {
                if (node.isVisibleToUser && node.isClickable) {
                    node.performAction(AccessibilityNodeInfo.ACTION_CLICK)
                    return true
                }
                var p = node.parent
                repeat(3) {
                    if (p != null && p.isVisibleToUser && p.isClickable) {
                        p.performAction(AccessibilityNodeInfo.ACTION_CLICK)
                        return true
                    }
                    p = p?.parent
                }
            }
        }
        return false
    }

    override fun onInterrupt() = Unit
}
