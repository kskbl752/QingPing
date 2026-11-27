package com.qingping.app

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent

class BootReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        // AccessibilityService is managed by Android. The receiver intentionally does not
        // attempt to start an unrestricted background service.
    }
}
