package com.example.androidapp.Reminder

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Build
import android.provider.Settings
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import org.koin.androidx.compose.koinViewModel
@Composable
fun ReminderSection(vm: ReminderViewModel = koinViewModel()) {
    val state by vm.state.collectAsState()
    val context = LocalContext.current

    val launcher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) vm.startReminder() else vm.onPermissionDenied()
    }

    val onClick = {
        val needsPermission = Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU &&
                ContextCompat.checkSelfPermission(context, Manifest.permission.POST_NOTIFICATIONS) !=
                PackageManager.PERMISSION_GRANTED

        if (needsPermission) launcher.launch(Manifest.permission.POST_NOTIFICATIONS)
        else vm.startReminder()
    }

    Column(modifier = Modifier.padding(16.dp)) {
        Button(onClick = onClick, enabled = state !is ReminderState.Loading) {
            Text("Remind me in 5 seconds")
        }

        when (val s = state) {
            ReminderState.Idle -> {}
            ReminderState.Loading -> {
                CircularProgressIndicator()
                Text("Setting the reminder…")
            }
            ReminderState.Success -> Text("Reminder sent!")
            is ReminderState.Error -> {
                Text(s.message)
                Button(onClick = onClick) { Text("Retry") }
                TextButton(onClick = {
                    context.startActivity(
                        Intent(
                            Settings.ACTION_APPLICATION_DETAILS_SETTINGS,
                            Uri.parse("package:" + context.packageName)
                        )
                    )
                }) { Text("Open settings") }
            }
        }
    }
}