package com.marssaljr.lifeos

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage

data class YourshowsItem(
    val title: String,
    val show: String,
    val imageUrl: String,
    val topics: String,
)

@Composable
fun YourshowsCard(
    item: YourshowsItem,
    modifier: Modifier = Modifier.Companion
) {
    Column(content = {
        Box(
            modifier = Modifier.size(178.dp)
                .clip(RoundedCornerShape(8.dp))
        ) {
            AsyncImage(
                model = item.imageUrl,
                contentDescription = item.title,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )
        }
        Text(
            text = item.topics,
            color = mainColor,
            fontWeight = FontWeight.Bold,
            fontSize = 12.sp,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.padding(top = 8.dp).widthIn(max = 170.dp)
        )
        Text(
            text = item.title,
            color = Color.White,
            fontWeight = FontWeight.Bold,
            fontSize = 15.sp,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.padding(top = 2.dp).widthIn(max = 170.dp)
        )
        Text(
            text = item.show,
            color = Color.LightGray,
            fontWeight = FontWeight.Normal,
            fontSize = 15.sp,
            maxLines = 2,
            overflow = TextOverflow.Clip,
            modifier = Modifier.padding(top = 2.dp).widthIn(max = 178.dp)
        )
    })
}