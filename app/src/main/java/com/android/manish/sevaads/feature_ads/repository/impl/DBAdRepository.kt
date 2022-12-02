package com.android.manish.sevaads.feature_ads.repository.impl

import com.android.manish.sevaads.feature_ads.model.AdModel
import com.android.manish.sevaads.feature_ads.repository.AdRepository

class DBAdRepository: AdRepository {


    override suspend fun getAds(batchNumber: Int): List<AdModel> {
        TODO("Not yet implemented")
    }


}
