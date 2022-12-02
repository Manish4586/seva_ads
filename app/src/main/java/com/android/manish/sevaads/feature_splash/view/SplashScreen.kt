package com.android.manish.sevaads.feature_splash.view

import android.Manifest
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.provider.Settings
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.material.Button
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Scaffold
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import com.android.manish.sevaads.feature_splash.view_model.SplashScreenUIState
import com.android.manish.sevaads.feature_splash.view_model.SplashScreenViewModel


@Composable
fun SplashScreen(viewModel: SplashScreenViewModel, onAllOK: () -> Unit) {

    val launcher: ActivityResultLauncher<String> = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission(),
        onResult = { granted ->
            if (granted) {
                onAllOK()
            } else {
                viewModel.showPermissionNotGrantedMessage()
            }
        }
    )

    val context = LocalContext.current

    val settingsLauncher: ActivityResultLauncher<Intent> = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.StartActivityForResult(),
        onResult = {
            requestCameraPermission(context, launcher, onAllOK)
        }
    )

    LaunchedEffect(key1 = context) { requestCameraPermission(context, launcher, onAllOK) }

    Scaffold {
        Box(
            modifier = Modifier
                .padding(it)
                .fillMaxSize()
        ) {

            when (val state = viewModel.uiState.collectAsState().value) {

                is SplashScreenUIState.Empty -> {
                    Text(
                        text = "Seva Ads",
                        style = MaterialTheme.typography.h2,
                        modifier = Modifier.align(alignment = Alignment.Center)
                    )
                }

                is SplashScreenUIState.Error -> {
                    Column(
                        modifier = Modifier.fillMaxSize().padding(32.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Text(text = state.message, textAlign = TextAlign.Center)
                        Spacer(modifier = Modifier.height(24.dp))
                        Button(onClick = {
                            openAppSystemSettings(settingsLauncher, context.packageName)
                        }) { Text(text = "Open app settings") }
                    }

                }

            }

        }
    }
}

private fun openAppSystemSettings(launcher: ActivityResultLauncher<Intent>, packageName: String) {
    launcher.launch(Intent().apply {
        action = Settings.ACTION_APPLICATION_DETAILS_SETTINGS
        data = Uri.fromParts("package", packageName, null)
    })
}

private fun requestCameraPermission(
    context: Context,
    launcher: ActivityResultLauncher<String>,
    onGranted: () -> Unit
) {

    when (PackageManager.PERMISSION_GRANTED) {
        ContextCompat.checkSelfPermission(context, Manifest.permission.CAMERA) -> {
            onGranted()
        }
        else -> {
            launcher.launch(Manifest.permission.CAMERA)
        }
    }
}
