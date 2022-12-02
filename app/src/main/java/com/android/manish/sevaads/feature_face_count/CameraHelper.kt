package com.android.manish.sevaads.feature_face_count

import android.content.Context
import android.util.Log
import androidx.camera.core.Camera
import androidx.camera.core.CameraSelector
import androidx.camera.core.ImageAnalysis
import androidx.camera.lifecycle.ProcessCameraProvider
import androidx.core.content.ContextCompat
import androidx.lifecycle.LifecycleOwner
import java.lang.IllegalStateException
import java.util.concurrent.ExecutorService
import java.util.concurrent.Executors

@androidx.camera.core.ExperimentalGetImage
class CameraHelper(
    private val owner: LifecycleOwner,
    private val context: Context,
    private val onResult: (Int) -> Unit
) {

    private var camera: Camera? = null
    private var cameraProvider: ProcessCameraProvider? = null
    private var lensFacing: Int = CameraSelector.LENS_FACING_BACK
    private var cameraExecutor: ExecutorService = Executors.newSingleThreadExecutor()

    fun startCamera() {
        val cameraProviderFuture = ProcessCameraProvider.getInstance(context)
        cameraProviderFuture.addListener(
            {
                cameraProvider = cameraProviderFuture.get()
                bindUseCases()
            },
            ContextCompat.getMainExecutor(context)
        )
    }

    private fun bindUseCases() {

        val cameraProvider = cameraProvider ?: throw IllegalStateException("camera not initialised")
        val cameraSelector = CameraSelector.Builder().requireLensFacing(lensFacing).build()

        cameraProvider.unbindAll()

        try {
            camera = cameraProvider.bindToLifecycle(
                owner,
                cameraSelector,
                getFaceDetectorUseCase(onResult)
            )
        } catch (e: Exception) {
            Log.e("BIND", "Use case binding failed")
        }

    }

    private fun getFaceDetectorUseCase(onResult: (Int) -> Unit): ImageAnalysis {
        val analyser = ImageAnalysis.Builder().build()
        analyser.setAnalyzer(cameraExecutor, FaceDetectionImageAnalyser(onResult))
        return analyser
    }

}