package com.qingping.app

import android.content.ComponentName
import android.content.Intent
import android.os.Bundle
import android.provider.Settings
import android.text.TextUtils
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.ListView
import android.widget.TextView
import android.app.Activity

class MainActivity : Activity() {
    private lateinit var status: TextView
    private lateinit var total: TextView
    private lateinit var list: ListView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        status = findViewById(R.id.status)
        total = findViewById(R.id.total)
        list = findViewById(R.id.list)
        findViewById<Button>(R.id.openAccessibility).setOnClickListener {
            startActivity(Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS))
        }
    }

    override fun onResume() {
        super.onResume()
        updateUi()
    }

    private fun updateUi() {
        status.text = if (isAccessibilityEnabled()) "状态：清屏辅助服务已开启" else "状态：请开启清屏辅助服务"
        val stats = StatsStore(this).all()
        total.text = "累计拦截：${stats.values.sum()}"
        val rows = if (stats.isEmpty()) listOf("暂无拦截记录") else stats.entries.sortedByDescending { it.value }.map { "${it.key}\n拦截 ${it.value} 次" }
        list.adapter = ArrayAdapter(this, android.R.layout.simple_list_item_2, android.R.id.text1, rows)
    }

    private fun isAccessibilityEnabled(): Boolean {
        val expected = ComponentName(this, AdBlockAccessibilityService::class.java)
        val enabled = Settings.Secure.getString(contentResolver, Settings.Secure.ENABLED_ACCESSIBILITY_SERVICES) ?: return false
        return TextUtils.SimpleStringSplitter(':').apply { setString(enabled) }.any { it.equals(expected.flattenToString(), true) }
    }
}
