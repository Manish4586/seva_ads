package com.android.manish.sevaads.feature_ads.view.ad_banner_view

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.android.manish.sevaads.feature_ads.view.adapters.AdBannerAdapter

@Composable
fun AdBannerView(adBannerAdapter: AdBannerAdapter, peopleCount: Int, progress: Float) {

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(color = Color.Black.copy(alpha = 0.8f))
            .padding(24.dp)
    ) {

        when (adBannerAdapter) {

            is AdBannerAdapter.FullImageAdBannerAdapter -> FullImageAdBannerView(
                adBannerAdapter = adBannerAdapter,
                peopleCount = peopleCount,
                progress = progress
            )
            is AdBannerAdapter.SideImageAdBannerAdapter -> SideImageAdBannerView(
                adBannerAdapter = adBannerAdapter,
                peopleCount = peopleCount,
                progress = progress
            )

        }
    }

}
