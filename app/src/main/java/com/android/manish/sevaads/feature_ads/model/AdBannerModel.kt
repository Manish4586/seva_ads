package com.android.manish.sevaads.feature_ads.model

sealed class AdBannerModel {

    data class SideImageBannerModel(
        val catchPhrase: String,
        val image: String?,
        val companyLogo: String,
        val subtext: String? = null,
        val externalLink: String? = null,
        val address: String? = null,
    ) : AdBannerModel()

    data class FullImageBannerModel(val image: String) : AdBannerModel()


}