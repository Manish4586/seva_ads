package com.android.manish.sevaads.feature_ads.util.ad_banner_util

import android.os.Bundle
import com.android.manish.sevaads.feature_ads.model.AdBannerModel
import java.lang.Exception

object AdBannerUtil {

    fun convertModelToBundle(model: AdBannerModel): Bundle {

        return when (model) {

            is AdBannerModel.FullImageBannerModel -> Bundle().apply {
                putString("type", "FullImageBannerModel")
                putString("image", model.image)
            }

            is AdBannerModel.SideImageBannerModel -> Bundle().apply {
                putString("type", "SideImageBannerModel")
                putString("catchPhrase", model.catchPhrase)
                putString("image", model.image)
                putString("companyLogo", model.companyLogo)
                putString("subtext", model.subtext)
                putString("externalLink", model.externalLink)
                putString("address", model.address)
            }

        }

    }

    fun convertBundleToModel(bundle: Bundle): AdBannerModel {

        return when (val type = bundle.getString("type")) {

            "FullImageBannerModel" -> AdBannerModel.FullImageBannerModel(
                bundle.getString(
                    "image",
                    null
                )
            )
            "SideImageBannerModel" -> AdBannerModel.SideImageBannerModel(
                bundle.getString("catchPhrase")
                    ?: throw Exception("catchphrase not found for banner"),
                bundle.getString("image")
                    ?: throw Exception("side image not found for banner"),
                bundle.getString("companyLogo")
                    ?: throw Exception("company logo not found for banner"),
                bundle.getString("subtext", null),
                bundle.getString("externalLink", null),
                bundle.getString("address", null)
            )

            else -> throw Exception("unknown type $type. Cannot convert bundle to banner model")
        }

    }

}
