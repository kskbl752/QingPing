package com.qingping.app

import android.content.Context

class StatsStore(context: Context) {
    private val prefs = context.getSharedPreferences("stats", Context.MODE_PRIVATE)
    fun increment(packageName: String) {
        prefs.edit().putInt(packageName, prefs.getInt(packageName, 0) + 1).apply()
    }
    fun all(): Map<String, Int> = prefs.all.mapNotNull { (k, v) -> (v as? Int)?.let { k to it } }.toMap()
}
