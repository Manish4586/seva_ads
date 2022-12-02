package com.android.manish.sevaads.feature_ads.view.adapters

import com.android.manish.sevaads.feature_ads.model.AdBannerModel

sealed class AdBannerAdapter {

    data class SideImageAdBannerAdapter(
        val catchPhrase: String,
        val image: String?,
        val companyLogo: String,
        val subtext: String? = null,
        val externalLink: String? = null,
        val address: String? = null
    ) : AdBannerAdapter()

    data class FullImageAdBannerAdapter(val image: String) : AdBannerAdapter()

    companion object {

        fun getAdapter(adBannerModel: AdBannerModel): AdBannerAdapter {

            return when (adBannerModel) {
                is AdBannerModel.SideImageBannerModel -> SideImageAdBannerAdapter(
                    adBannerModel.catchPhrase,
                    adBannerModel.image,
                    adBannerModel.companyLogo,
                    adBannerModel.subtext,
                    adBannerModel.externalLink,
                    adBannerModel.address
                )
                is AdBannerModel.FullImageBannerModel -> FullImageAdBannerAdapter(
                    adBannerModel.image
                )
            }

        }

    }

}
