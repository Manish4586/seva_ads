package com.android.manish.sevaads.feature_ads.view_model

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.android.manish.sevaads.feature_ads.model.AdBannerModel
import com.android.manish.sevaads.feature_ads.repository.AdRepository
import com.android.manish.sevaads.feature_ads.util.ad_player.AdPlayer
import com.android.manish.sevaads.feature_ads.util.ad_player.AdPlayerEventListener
import com.android.manish.sevaads.feature_ads.view.adapters.AdBannerAdapter
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import kotlinx.coroutines.sync.Mutex
import javax.inject.Inject

sealed class AdsScreenUIState {
    object Empty : AdsScreenUIState()
    object Loading : AdsScreenUIState()
    object AdPlayerReady : AdsScreenUIState()
}

sealed class AdBannerState {
    object Buffering : AdBannerState()
    object Normal : AdBannerState()
    object Hidden : AdBannerState()
    data class Shown(val banner: AdBannerAdapter, val progress: Flow<Float>) : AdBannerState()
}

@HiltViewModel
class AdsScreenViewModel @Inject constructor(
    private val adRepository: AdRepository,
    val adPlayer: AdPlayer
) : ViewModel() {

    private val adInfoMutex by lazy { Mutex() }
    private var adBatchNumber = 0

    private val _uiState = MutableStateFlow<AdsScreenUIState>(AdsScreenUIState.Empty)
    val uiState: StateFlow<AdsScreenUIState> = _uiState.asStateFlow()

    private val _adBannerState = MutableStateFlow<AdBannerState>(AdBannerState.Hidden)
    val adBannerState: StateFlow<AdBannerState> = _adBannerState.asStateFlow()

    private val _adProgress = MutableStateFlow<Float>(0f)
    val adProgress: StateFlow<Float> = _adProgress.asStateFlow()

    init {

        adPlayer.setEventListener(object : AdPlayerEventListener {

            override fun onPlaylistUpdateNeeded() {

                viewModelScope.launch {

                    if (adBatchNumber == 0) {
                        _uiState.value = AdsScreenUIState.Loading
                    }

                    val ads = adRepository.getAds(adBatchNumber++)
                    adPlayer.loadAds(ads)

                    if (_uiState.value !is AdsScreenUIState.AdPlayerReady) {
                        _uiState.value = AdsScreenUIState.AdPlayerReady
                    }

                }


            }

            override fun onAdEnd(banner: AdBannerModel) {
                _adProgress.value = 0f
                showAdInfo(AdBannerAdapter.getAdapter(banner)) { adPlayer.play() }
            }

            override fun onBuffering() {
                // TODO: Change it
                _adBannerState.value = AdBannerState.Buffering
            }

            override fun onReady() {
                _adBannerState.value = AdBannerState.Normal
            }

            override fun onUpdateTimeBar(currentMs: Long, totalMs: Long) {
                // TODO: Not working
                val progress = (currentMs.toFloat() / totalMs.toFloat()).coerceIn(0f, 1f)
                Log.d("PRO_GR", progress.toString())
                _adProgress.value = progress

            }

        })

        adPlayer.start()

    }

    private fun showAdInfo(banner: AdBannerAdapter, onClose: () -> Unit) = viewModelScope.launch {
        if (!adInfoMutex.isLocked) {
            adInfoMutex.lock()
            _adBannerState.value =
                AdBannerState.Shown(
                    banner,
                    flow {

                        val total = 8000L
                        var curr = 8000L
                        val step = 500L

                        while (curr >= 0) {
                            emit((total - curr).toFloat() / total.toFloat())
                            delay(step)
                            curr -= step
                        }

                        _adBannerState.value = AdBannerState.Hidden
                        onClose()
                        adInfoMutex.unlock()

                    },
                )
        }
    }

}
