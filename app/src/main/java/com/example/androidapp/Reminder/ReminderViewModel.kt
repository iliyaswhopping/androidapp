package com.example.androidapp.Reminder

import android.app.Application
import android.app.NotificationManager
import android.content.Context
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.androidapp.R
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import android.os.Build

sealed interface ReminderState {
    object Idle : ReminderState
    object Loading : ReminderState
    object Success : ReminderState
    data class Error(val message: String) : ReminderState
}

class ReminderViewModel(app: Application) : AndroidViewModel(app) {

    private val _state = MutableStateFlow<ReminderState>(ReminderState.Idle)
    val state: StateFlow<ReminderState> = _state

    private var job: Job? = null

    fun onPermissionDenied() {
        _state.value = ReminderState.Error("Notifications are not allowed, so the reminder can't be shown.")
    }

    fun startReminder() {
        if (job?.isActive == true) return

        job = viewModelScope.launch {
            _state.value = ReminderState.Loading
            delay(5000)
            val ctx = getApplication<Application>()
            val nm = ctx.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager

            val channelBlocked = Build.VERSION.SDK_INT >= Build.VERSION_CODES.O &&
                    nm.getNotificationChannel("flashdeck_channel_high")?.importance ==
                    NotificationManager.IMPORTANCE_NONE

            if (!NotificationManagerCompat.from(ctx).areNotificationsEnabled() || channelBlocked) {
                _state.value = ReminderState.Error("Notifications are turned off in settings.")
                return@launch
            }

            val notification = NotificationCompat.Builder(ctx, "flashdeck_channel_high")
                .setSmallIcon(R.mipmap.ic_launcher)
                .setContentTitle("FlashDeck")
                .setContentText("Time to review your cards!")
                .setPriority(NotificationCompat.PRIORITY_HIGH)
                .build()

            nm.notify(1, notification)
            _state.value = ReminderState.Success
        }
        }
    }