package com.example.alarmnotification

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.media.RingtoneManager
import android.util.Log
import androidx.core.app.NotificationManagerCompat

class StopAlarmReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent?) {
        val manager = NotificationManagerCompat.from(context)
        manager.cancel(1)  // Supprime la notification d'alarme
        Log.d("TriggerAlarm", "Alarme stoppée et supprimée")
    }
}