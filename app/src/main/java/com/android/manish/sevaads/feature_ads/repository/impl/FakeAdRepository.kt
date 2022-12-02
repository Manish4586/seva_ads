package com.android.manish.sevaads.feature_ads.repository.impl

import com.android.manish.sevaads.feature_ads.model.AdBannerModel
import com.android.manish.sevaads.feature_ads.model.AdModel
import com.android.manish.sevaads.feature_ads.repository.AdRepository
import kotlinx.coroutines.delay

class FakeAdRepository : AdRepository {

    override suspend fun getAds(batchNumber: Int): List<AdModel> {
        delay(5000)

        return when (batchNumber % 3) {
            0 -> listOf(
                AdModel(
                    "-1",
                    "https://assets.mixkit.co/videos/preview/mixkit-red-chili-pepper-falling-into-black-water-15976-large.mp4",
                    AdBannerModel.SideImageBannerModel(
                        "Hell gets easier",
                        "https://images.pexels.com/photos/13327959/pexels-photo-13327959.jpeg?auto=compress&cs=tinysrgb&w=1260&h=750&dpr=1",
                        "https://1000logos.net/wp-content/uploads/2020/06/Lays-Logo-500x281.png",
                        externalLink = "https://www.kmart.com",
                        subtext = "after having a bite of jolo chips, now available at Kmart Bordowali",
                        address = "bodowali"
                    )
                ),
                AdModel(
                    "0",
                    "https://assets.mixkit.co/videos/preview/mixkit-cooking-asian-food-9286-large.mp4",
                    AdBannerModel.SideImageBannerModel(
                        "Racing through time",
                        "https://images.pexels.com/photos/315755/pexels-photo-315755.jpeg?auto=compress&cs=tinysrgb&w=1260&h=750&dpr=1",
                        "https://1000logos.net/wp-content/uploads/2021/05/Swiggy-logo.png",
                        externalLink = "https://www.swiggy.com",
                        subtext = "to deliver food from your favourite restaurants in the neighbourhood",
                    )
                ),
                AdModel(
                    "1",
                    "https://assets.mixkit.co/videos/preview/mixkit-fair-game-with-lights-circling-4099-large.mp4",
                    AdBannerModel.FullImageBannerModel("https://cdn1.parksmedia.wdprapps.disney.com/media/blog/wp-content/uploads/2021/03/dlcao02394802934820934820394823420349809234984572fi-624x351.jpg")
                ),
            )
            1 -> {
                listOf(
                    AdModel(
                        "3",
                        "https://assets.mixkit.co/videos/preview/mixkit-skydiver-flying-over-a-mountain-range-4647-large.mp4",
                        AdBannerModel.SideImageBannerModel(
                            "Mountains calling",
                            "https://images.pexels.com/photos/2175952/pexels-photo-2175952.jpeg?auto=compress&cs=tinysrgb&w=1260&h=750&dpr=1",
                            "https://www.freepnglogos.com/uploads/tripadvisor-logo-png/tripadvisor-logo-tripadvisor-svg-png-icon-download-onlinewebfontsm-24.png",
                            externalLink = "https://www.tripuratourism.com",
                            subtext = "experience paragliding from the highest peak of Atharamura Hills in Tripura"
                        )
                    ),
                    AdModel(
                        "4",
                        "https://assets.mixkit.co/videos/preview/mixkit-european-cab-3483-large.mp4",
                        AdBannerModel.SideImageBannerModel(
                            "Alone in a new city?",
                            "https://images.pexels.com/photos/1705075/pexels-photo-1705075.jpeg?auto=compress&cs=tinysrgb&w=1260&h=750&dpr=1",
                            "https://logos-world.net/wp-content/uploads/2020/05/Uber-Logo-700x394.png",
                            externalLink = "https://www.uber.com",
                            subtext = "ride safe with uber taxis in the most affordable and safest way"
                        )
                    ),
                    AdModel(
                        "5",
                        "https://assets.mixkit.co/videos/preview/mixkit-frying-meat-in-a-frying-pan-with-oil-32512-large.mp4",
                        AdBannerModel.SideImageBannerModel(
                            "Oily food is bad",
                            "https://images.pexels.com/photos/12588834/pexels-photo-12588834.png?auto=compress&cs=tinysrgb&w=1260&h=750&dpr=1",
                            "https://images-platform.99static.com/yuBgBmD-HELw81YnwCZNzSzl5Pg=/500x500/top/smart/99designs-contests-attachments/30/30063/attachment_30063782",
                            externalLink = "https://www.cookwell.com",
                            subtext = "unless it's cookwell brand oil extracted from the finest mustard seeds of Tripura"
                        )
                    )
                )
            }
            2 -> {
                listOf(
                    AdModel(
                        "8",
                        "https://assets.mixkit.co/videos/preview/mixkit-man-and-woman-enjoying-a-natural-scenery-41564-large.mp4",
                        AdBannerModel.SideImageBannerModel(
                            "Swiping isn't dating",
                            "https://images.pexels.com/photos/3889742/pexels-photo-3889742.jpeg?auto=compress&cs=tinysrgb&w=1260&h=750&dpr=1",
                            "https://1000logos.net/wp-content/uploads/2018/07/Tinder-logo-700x394.png",
                            externalLink = "https://www.badoo.com",
                            subtext = "go on real dates with badoo and meet real people nearby in your area"
                        )
                    ),
                )
            }
            else -> {
                listOf()
            }
        }

    }

}
