package com.android.manish.sevaads.feature_ads.util.ad_player.impl

import android.content.Context
import android.util.Log
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.viewinterop.AndroidView
import com.android.manish.sevaads.feature_ads.model.AdModel
import com.android.manish.sevaads.feature_ads.util.ad_banner_util.AdBannerUtil
import com.android.manish.sevaads.feature_ads.util.ad_player.AdPlayer
import com.google.android.exoplayer2.ExoPlayer
import com.google.android.exoplayer2.MediaItem
import com.google.android.exoplayer2.MediaMetadata
import com.google.android.exoplayer2.Player
import com.google.android.exoplayer2.ui.StyledPlayerView

class ExoPlayerAdPlayer(context: Context) : AdPlayer() {

    private val exoPlayer: ExoPlayer
    private var started = false
    private val listener: Player.Listener

    init {
        exoPlayer = ExoPlayer.Builder(context).setPauseAtEndOfMediaItems(true).build()
        listener = object : Player.Listener {

            override fun onEvents(player: Player, events: Player.Events) {
                super.onEvents(player, events)
                val totalDuration = exoPlayer.duration.coerceAtLeast(0L)
                val currentTime = exoPlayer.currentPosition.coerceAtLeast(0L)
                eventListener?.onUpdateTimeBar(currentTime, totalDuration)
            }

            override fun onMediaItemTransition(mediaItem: MediaItem?, reason: Int) {
                Log.d("AD_EVENT", "onMediaItemTransition $mediaItem $reason")
                val adsRemaining = exoPlayer.mediaItemCount - exoPlayer.currentMediaItemIndex

                if (reason == Player.MEDIA_ITEM_TRANSITION_REASON_AUTO) {
                    if (adsRemaining <= 1) {
                        eventListener?.onPlaylistUpdateNeeded()
                    }
                }

            }

            override fun onPlaybackStateChanged(playbackState: Int) {
                Log.d("AD_EVENT", "onPlaybackStateChanged $playbackState")
                if (playbackState == Player.STATE_BUFFERING) {
                    eventListener?.onBuffering()
                } else if (playbackState == Player.STATE_READY) {
                    eventListener?.onReady()
                }
            }

            override fun onPlayWhenReadyChanged(playWhenReady: Boolean, reason: Int) {
                Log.d("AD_EVENT", "onPlayWhenReadyChanged $playWhenReady $reason")
                if (!playWhenReady && reason == ExoPlayer.PLAY_WHEN_READY_CHANGE_REASON_END_OF_MEDIA_ITEM) {
                    exoPlayer.currentMediaItem?.mediaMetadata?.extras?.let {
                        val ad = AdBannerUtil.convertBundleToModel(it)
                        eventListener?.onAdEnd(ad)
                    }
                }
            }

        }
        exoPlayer.addListener(listener)

    }

    override fun loadAds(ads: List<AdModel>) {
        val mediaItems = ads.map {
            val bundle = AdBannerUtil.convertModelToBundle(it.bannerModel)
            MediaItem.Builder()
                .setUri(it.path)
                .setMediaMetadata(MediaMetadata.Builder().setExtras(bundle).build())
                .build()
        }

        if (exoPlayer.mediaItemCount > 0) {
            exoPlayer.removeMediaItems(0, exoPlayer.mediaItemCount - 2)
            exoPlayer.addMediaItems(mediaItems)
        } else {
            exoPlayer.setMediaItems(mediaItems)
        }
    }

    override fun play() {
        exoPlayer.play()
    }

    override fun start() {
        if (!started) {
            eventListener?.onPlaylistUpdateNeeded()
            exoPlayer.prepare()
            play()
            started = true
        }
    }

    override fun dispose() {
        super.dispose()
        exoPlayer.removeListener(listener)
        exoPlayer.release()
    }

    override fun getPlayerComposable(context: Context): @Composable () -> Any? {

        return {
            AndroidView(
                factory = {

                    StyledPlayerView(context).apply {
                        player = exoPlayer
                        useController = false
                    }

                },
                modifier = Modifier.fillMaxSize()
            )
        }


    }

}
