package com.android.manish.sevaads.feature_face_count.view

import android.util.Log
import androidx.compose.foundation.layout.Box
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleOwner
import androidx.lifecycle.LifecycleRegistry
import com.android.manish.sevaads.feature_face_count.CameraHelper

private class CameraViewLifeCycleOwner : LifecycleOwner {

    private var lifecycleRegistry: LifecycleRegistry = LifecycleRegistry(this)

    init {
        lifecycleRegistry.currentState = Lifecycle.State.CREATED
    }

    override fun getLifecycle(): Lifecycle {
        return lifecycleRegistry
    }

    fun start() {
        lifecycleRegistry.currentState = Lifecycle.State.STARTED
    }

    fun dispose() {
        lifecycleRegistry.currentState = Lifecycle.State.DESTROYED
    }


}

@Composable
@androidx.camera.core.ExperimentalGetImage
fun InvisibleCameraView(listener: (Int) -> Unit) {

    val lifecycleOwner = remember { CameraViewLifeCycleOwner() }

    DisposableEffect(key1 = lifecycleOwner.lifecycle) {
        lifecycleOwner.start()
        onDispose {
            lifecycleOwner.dispose()
            Log.d("FACES_COUNT", "disposing...")
        }

    }

    Box {

        val cameraHelper = CameraHelper(lifecycleOwner, LocalContext.current) {
            Log.d("FACES_COUNT", "faces $it")
            listener(it)
        }
        cameraHelper.startCamera()

    }
}
