package com.example.alarmnotification

import android.service.notification.NotificationListenerService
import android.service.notification.StatusBarNotification
import android.util.Log

class TwitterNotificationListener: NotificationListenerService() {
    private val targetUser = "NomDeLaPersonne"

    override fun onNotificationPosted(sbn: StatusBarNotification?) {
        super.onNotificationPosted(sbn)

        if (sbn == null) return

        val packageName = sbn.packageName

        if (packageName != "com.twitter.android" && packageName != "com.x.android") {
            return
        }

        val title = sbn.notification.extras.getString("android.title") ?: ""

        if (title.contains(targetUser, ignoreCase = true)) {
            Log.d("TwitterNLS", "DM reçu de $targetUser → déclenche com.example.alarmnotification.TriggerAlarm")
            TriggerAlarm().trigger(this)
        }
    }
    override fun onNotificationRemoved(sbn: StatusBarNotification?) {
        super.onNotificationRemoved(sbn)
    }
}