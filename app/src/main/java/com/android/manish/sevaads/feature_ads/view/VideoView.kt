package com.android.manish.sevaads.feature_ads.view

import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.ui.platform.LocalContext
import com.android.manish.sevaads.feature_ads.util.ad_player.AdPlayer

@Composable
fun VideoView(adPlayer: AdPlayer) {

    val context = LocalContext.current

    DisposableEffect(
        adPlayer.getPlayerComposable(context)()
    ) {
        onDispose { adPlayer.dispose() }
    }
}
