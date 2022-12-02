package com.android.manish.sevaads.feature_ads.view

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material.CircularProgressIndicator
import androidx.compose.material.LinearProgressIndicator
import androidx.compose.material.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.android.manish.sevaads.feature_ads.view.ad_banner_view.AdBannerView
import com.android.manish.sevaads.feature_ads.view.adapters.AdBannerAdapter
import com.android.manish.sevaads.feature_ads.view_model.AdBannerState
import com.android.manish.sevaads.feature_ads.view_model.AdsScreenUIState
import com.android.manish.sevaads.feature_ads.view_model.AdsScreenViewModel
import com.android.manish.sevaads.feature_face_count.view.InvisibleCameraView

@Composable
@androidx.camera.core.ExperimentalGetImage
fun AdsScreen(viewModel: AdsScreenViewModel) {

    val uiState = viewModel.uiState.collectAsState().value
    val bannerState = viewModel.adBannerState.collectAsState().value
    val adProgress = viewModel.adProgress.collectAsState().value

    Scaffold {

        Box {

            Column {
                Box(modifier = Modifier.weight(1f)) {
                    when (uiState) {

                        is AdsScreenUIState.Empty -> {

                        }

                        is AdsScreenUIState.Loading -> {

                        }

                        is AdsScreenUIState.AdPlayerReady -> {
                            VideoView(viewModel.adPlayer)
                        }

                    }
                }

                LinearProgressIndicator(
                    progress = adProgress,
                    modifier = Modifier.fillMaxWidth()
                )

            }

            when (bannerState) {

                AdBannerState.Buffering -> {
                    Box(modifier = Modifier.fillMaxSize()) {
                        CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
                    }
                }

                AdBannerState.Hidden -> {

                }

                AdBannerState.Normal -> {

                }

                is AdBannerState.Shown -> {
                    val progress = bannerState.progress.collectAsState(initial = 0f)
                    AdInfo(bannerState.banner, progress.value)
                }

            }

        }

    }

}


@Composable
@androidx.camera.core.ExperimentalGetImage
private fun AdInfo(adBannerAdapter: AdBannerAdapter, progress: Float) {

    val faceCount = remember { mutableStateOf(0) }

    Box {
        AdBannerView(adBannerAdapter = adBannerAdapter, faceCount.value, progress)
        InvisibleCameraView { faceCount.value = it }
    }

}
