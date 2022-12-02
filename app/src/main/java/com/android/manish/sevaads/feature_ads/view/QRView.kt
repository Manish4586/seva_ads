package com.android.manish.sevaads.feature_ads.view

import android.graphics.Bitmap
import android.graphics.Color
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.unit.dp
import com.google.zxing.BarcodeFormat
import com.google.zxing.EncodeHintType
import com.google.zxing.qrcode.QRCodeWriter
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel

@Composable
fun QRView(data: String, size: Int) {
    val bitmap = remember { createQRImageBitmap(data) }
    Image(
        modifier = Modifier.size(size.dp),
        bitmap = bitmap,
        contentDescription = "Qr code",
    )
}

private fun createQRImageBitmap(data: String): ImageBitmap {
    val hints = HashMap<EncodeHintType, Any>().apply {
        put(EncodeHintType.ERROR_CORRECTION, ErrorCorrectionLevel.Q)
        put(EncodeHintType.MARGIN, 0)
    }
    val bitMatrix = QRCodeWriter().encode(data, BarcodeFormat.QR_CODE, 200, 200, hints)
    val bitmap = Bitmap.createBitmap(bitMatrix.width, bitMatrix.height, Bitmap.Config.RGB_565)
    for (x in 0 until bitMatrix.width) {
        for (y in 0 until bitMatrix.height) {
            bitmap.setPixel(x, y, if (bitMatrix.get(x, y)) Color.BLACK else Color.WHITE)
        }
    }

    return bitmap.asImageBitmap()
}