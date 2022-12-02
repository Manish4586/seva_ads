package com.android.manish.sevaads.feature_face_count

import android.util.Log
import androidx.camera.core.ImageAnalysis
import androidx.camera.core.ImageProxy
import com.google.mlkit.vision.common.InputImage
import com.google.mlkit.vision.face.FaceDetection
import com.google.mlkit.vision.face.FaceDetectorOptions

@androidx.camera.core.ExperimentalGetImage
class FaceDetectionImageAnalyser(listener: (Int) -> Unit) : ImageAnalysis.Analyzer {

    private val listeners = ArrayList<(Int) -> Unit>().apply {
        add(listener)
    }

    private val options = FaceDetectorOptions.Builder()
        .setPerformanceMode(FaceDetectorOptions.PERFORMANCE_MODE_ACCURATE)
        .setLandmarkMode(FaceDetectorOptions.LANDMARK_MODE_NONE)
        .setClassificationMode(FaceDetectorOptions.CLASSIFICATION_MODE_NONE)
        .build()

    private val detector = FaceDetection.getClient(options)

    override fun analyze(imageProxy: ImageProxy) {
        val mediaImage = imageProxy.image
        if (mediaImage != null) {
            val image = InputImage.fromMediaImage(mediaImage, imageProxy.imageInfo.rotationDegrees)
            val result = detector.process(image).addOnSuccessListener { faces ->
                listeners.forEach { it(faces.size) }
                imageProxy.close()
            }.addOnFailureListener {
                Log.e("FACE", "Error processing faces")
                imageProxy.close()
            }
        }
    }

}