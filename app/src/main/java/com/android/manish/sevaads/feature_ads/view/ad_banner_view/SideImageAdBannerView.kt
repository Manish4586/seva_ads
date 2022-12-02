package com.android.manish.sevaads.feature_ads.view.ad_banner_view

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.ContentAlpha
import androidx.compose.material.LinearProgressIndicator
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.android.manish.sevaads.feature_ads.view.QRView
import com.android.manish.sevaads.feature_ads.view.adapters.AdBannerAdapter
import com.android.manish.sevaads.ui.theme.fontPoppins

@Composable
fun SideImageAdBannerView(
    adBannerAdapter: AdBannerAdapter.SideImageAdBannerAdapter,
    peopleCount: Int,
    progress: Float,
) {

    Box(Modifier.background(color = Color.White)) {
        Column {
            Row(modifier = Modifier.weight(1f)) {
                if (adBannerAdapter.image != null) {
                    AsyncImage(
                        modifier = Modifier
                            .fillMaxHeight()
                            .fillMaxWidth(0.25f),
                        model = adBannerAdapter.image,
                        contentScale = ContentScale.Crop,
                        contentDescription = "Banner ad image",

                        )
                }
                Spacer(modifier = Modifier.width(24.dp))
                Column(
                    Modifier
                        .fillMaxHeight()
                        .weight(1f), verticalArrangement = Arrangement.Center
                ) {
                    Text(
                        text = adBannerAdapter.catchPhrase,
                        style = MaterialTheme.typography.h4.copy(
                            fontFamily = fontPoppins,
                            fontWeight = FontWeight.Bold
                        ),
                        color = Color.Black
                    )
                    if (adBannerAdapter.subtext != null && adBannerAdapter.subtext.isNotBlank()) {
                        Text(
                            text = adBannerAdapter.subtext,
                            style = MaterialTheme.typography.subtitle1.copy(
                                fontFamily = fontPoppins,
                                fontWeight = FontWeight.Normal
                            ),
                            color = Color.Black
                        )
                    }
                    Spacer(modifier = Modifier.height(24.dp))
                    // TODO: handle null link
                    Row {
                        Column {
                            QRView(data = adBannerAdapter.externalLink ?: "nothing.com", size = 100)
                            Spacer(modifier = Modifier.height(16.dp))
                            Text(
                                text = "Scan to know more",
                                style = MaterialTheme.typography.subtitle2,
                                color = Color.Black.copy(alpha = ContentAlpha.medium)
                            )
                        }
                        if (adBannerAdapter.address != null && adBannerAdapter.address.isNotBlank()) {
                            Spacer(modifier = Modifier.width(16.dp))
                            Image(
                                painter = painterResource(id = com.android.manish.sevaads.R.drawable.map),
                                contentDescription = null
                            )
                        }
                    }

                }
                Spacer(modifier = Modifier.width(24.dp))
                Column(
                    modifier = Modifier
                        .fillMaxHeight()
                        .padding(16.dp),
                    verticalArrangement = Arrangement.SpaceBetween,
                    horizontalAlignment = Alignment.End
                ) {
                    Text(
                        text = "Powered by Ellu Ads\n${peopleCount} people",
                        style = MaterialTheme.typography.caption,
                        color = Color.Black.copy(alpha = ContentAlpha.disabled)
                    )
                    AsyncImage(
                        modifier = Modifier.size(110.dp),
                        model = adBannerAdapter.companyLogo,
                        contentDescription = "Company logo",
                        contentScale = ContentScale.Fit
                    )

                }
            }
            LinearProgressIndicator(
                progress = progress,
                modifier = Modifier.fillMaxWidth(),
            )
        }

    }
}
