package com.fintracks.app

import android.app.Application
import android.app.NotificationChannel
import android.app.NotificationManager
import com.fintracks.app.ui.LocalInbox
import com.fintracks.app.ui.CatStore
import com.fintracks.app.ui.PackStore

/** App-wide setup: notification channels for push (created before any push can arrive). */
class FinTrackApp : Application() {
    override fun onCreate() {
        super.onCreate()
        CatStore.init(this)
        PackStore.warm(this)
        registerActivityLifecycleCallbacks(object : Application.ActivityLifecycleCallbacks {
            override fun onActivityResumed(activity: android.app.Activity) { com.fintracks.app.ui.ResumeBus.resumes.tryEmit(Unit) }
            override fun onActivityCreated(activity: android.app.Activity, savedInstanceState: android.os.Bundle?) {}
            override fun onActivityStarted(activity: android.app.Activity) {}
            override fun onActivityPaused(activity: android.app.Activity) {}
            override fun onActivityStopped(activity: android.app.Activity) {}
            override fun onActivitySaveInstanceState(activity: android.app.Activity, outState: android.os.Bundle) {}
            override fun onActivityDestroyed(activity: android.app.Activity) {}
        })
        LocalInbox.init(this)
        val nm = getSystemService(NotificationManager::class.java)
        nm.createNotificationChannel(NotificationChannel(CHANNEL_PUSH, "FinTrack বার্তা", NotificationManager.IMPORTANCE_DEFAULT))
        nm.createNotificationChannel(NotificationChannel(CHANNEL_ALERTS, "FinTrack জরুরি", NotificationManager.IMPORTANCE_HIGH))
    }

    companion object {
        const val CHANNEL_PUSH = "fintrack_push"
        const val CHANNEL_ALERTS = "fintrack_alerts"
    }
}
