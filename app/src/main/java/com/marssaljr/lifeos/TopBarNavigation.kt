package com.marssaljr.lifeos

import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun TopBarNavigation() {
    var selected by remember {
        mutableStateOf("All")
    }
    val filters = listOf<String>("All", "Musics", "Podcasts", "Audiobooks")
    Row(
        modifier = Modifier.padding(5.dp).horizontalScroll(rememberScrollState()),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically,

        content = {
            Box(
                modifier = Modifier.size(32.dp).clip(CircleShape)
                    .background(Color.hsl(140f, 0.70f, 0.60f)),
                contentAlignment = Alignment.Center
            ) {
                Text("S", color = Color.White, fontWeight = FontWeight.Bold)
            }
            filters.forEach { filter ->
                FilterChip(
                    selected = selected == filter,
                    onClick = {
                        selected = filter
                    },
                    label = { Text(filter, maxLines = 1, softWrap = false) },
                    shape = CircleShape,
                    border = null,
                    colors = FilterChipDefaults.filterChipColors(
                        containerColor = Color.hsl(0f, 0f, 0.20f),
                        labelColor = Color.White,
                        selectedContainerColor = Color.hsl(141f, 0.75f, 0.48f),
                        selectedLabelColor = Color.White
                    )
                )
            }
        }
    )
}