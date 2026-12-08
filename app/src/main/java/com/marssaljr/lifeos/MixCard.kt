package com.marssaljr.lifeos

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage

data class MixItem(
    val title: String,
    val artists: String,
    val imageUrl: String,
    val color: Color
)

@Composable
fun MixCard(
    item: MixItem,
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
            Box(
                modifier = Modifier.fillMaxSize().background(
                    Brush.verticalGradient(
                        colors = listOf(Color.Transparent, Color.Black.copy(alpha = 0.75f)),
                        startY = 180f
                    )
                )
            )
            Box(
                modifier = Modifier.align(Alignment.TopStart).padding(8.dp).size(24.dp)
                    .clip(CircleShape).background(
                    Color.Black.copy(alpha = 0.6f)
                ),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    painter = painterResource(R.drawable.ic_spotify),
                    contentDescription = "Spotify",
                    tint = Color(0xFF1DB954),
                    modifier = Modifier.size(16.dp)
                )
            }
            Box(
                modifier = Modifier.align(Alignment.BottomStart).padding(bottom = 18.dp)
                    .width(6.dp).height(20.dp).background(item.color)
            )
            Box(
                modifier = Modifier.align(Alignment.BottomCenter).fillMaxWidth().height(6.dp)
                    .background(item.color)
            )
            Text(
                text = item.title,
                color = Color.White,
                fontWeight = FontWeight.Bold,
                fontSize = 15.sp,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.align(Alignment.BottomStart)
                    .padding(start = 14.dp, end = 8.dp, bottom = 18.dp)
            )
        }
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            item.artists,
            color = Color.LightGray,
            maxLines = 2,
            modifier = Modifier.widthIn(max = 178.dp)
        )
    })
}