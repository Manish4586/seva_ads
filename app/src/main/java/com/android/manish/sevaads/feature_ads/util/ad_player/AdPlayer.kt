package com.android.manish.sevaads.feature_ads.util.ad_player

import android.content.Context
import androidx.compose.runtime.Composable
import com.android.manish.sevaads.feature_ads.model.AdBannerModel
import com.android.manish.sevaads.feature_ads.model.AdModel

interface AdPlayerEventListener {

    fun onPlaylistUpdateNeeded()
    fun onAdEnd(banner: AdBannerModel)
    fun onBuffering()
    fun onReady()
    fun onUpdateTimeBar(currentMs: Long, totalMs: Long)

}

abstract class AdPlayer {

    var eventListener: AdPlayerEventListener? = null
        private set


    abstract fun loadAds(ads: List<AdModel>)
    abstract fun play()
    abstract fun start()

    abstract fun getPlayerComposable(context: Context): @Composable () -> Any?

    fun setEventListener(adPlayerEventListener: AdPlayerEventListener) {
        eventListener = adPlayerEventListener
    }

    open fun dispose() {
        eventListener = null
    }

}
