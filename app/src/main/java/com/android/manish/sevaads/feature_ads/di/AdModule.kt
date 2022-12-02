package com.android.manish.sevaads.feature_ads.di

import android.content.Context
import com.android.manish.sevaads.feature_ads.repository.AdRepository
import com.android.manish.sevaads.feature_ads.repository.impl.FakeAdRepository
import com.android.manish.sevaads.feature_ads.util.ad_player.AdPlayer
import com.android.manish.sevaads.feature_ads.util.ad_player.impl.ExoPlayerAdPlayer
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AdModule {

    @Singleton
    @Provides
    fun provideAdRepository(): AdRepository {
        return FakeAdRepository()
    }

    @Singleton
    @Provides
    fun provideAdPlayer(@ApplicationContext context: Context): AdPlayer {
        return ExoPlayerAdPlayer(context)
    }

}