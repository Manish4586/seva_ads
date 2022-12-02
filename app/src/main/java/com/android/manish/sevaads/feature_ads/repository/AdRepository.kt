package com.android.manish.sevaads.feature_ads.repository

import com.android.manish.sevaads.feature_ads.model.AdModel

interface AdRepository {

    suspend fun getAds(batchNumber: Int): List<AdModel>

}
