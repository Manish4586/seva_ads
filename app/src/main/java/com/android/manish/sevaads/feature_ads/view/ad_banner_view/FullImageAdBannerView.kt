package com.android.manish.sevaads.feature_ads.view.ad_banner_view

import androidx.compose.foundation.layout.*
import androidx.compose.material.LinearProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import coil.compose.AsyncImage
import com.android.manish.sevaads.feature_ads.view.adapters.AdBannerAdapter

@Composable
fun FullImageAdBannerView(
    adBannerAdapter: AdBannerAdapter.FullImageAdBannerAdapter,
    peopleCount: Int,
    progress: Float
) {

    Box{
        AsyncImage(
            modifier = Modifier
                .fillMaxSize(),
            model = adBannerAdapter.image,
            contentDescription = null,
            contentScale = ContentScale.Crop
        )

        LinearProgressIndicator(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth(),
            progress = progress,
        )

    }

}
