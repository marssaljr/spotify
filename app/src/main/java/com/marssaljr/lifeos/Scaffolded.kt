package com.marssaljr.lifeos

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp

data class NavigationItem(
    val title: String,
    val icon: ImageVector
)

@Composable
fun Scaffolded() {
    val backgroundColor = Color.hsl(hue = 44f, saturation = 0f, lightness =  0f)
    val menuItens = listOf(
        NavigationItem("Home", Icons.Default.Home),
        NavigationItem("Search", Icons.Default.Search),
        NavigationItem("Your Library", Icons.Default.List),
        NavigationItem("Premium", Icons.Default.AccountCircle)
    )
    var selectedTab by remember { mutableIntStateOf(0) }

    val getStartedMixes = listOf(
        MixItem(title = "Drake Mix",
            artists = "Offset, Bryson Tiller and Lil Uzi Vert",
            imageUrl = "https://i.scdn.co/image/ab6761610000e5eb4293385d324db8558179afd9",
            color = Color.hsl(271f, 0.85f, 0.45f)),
        MixItem(title = "Billie Eilish Mix",
            imageUrl = "https://i.scdn.co/image/ab67616d0000b27371d62ea7ea8a5be92d3c1f62",
            artists = "Taylor Swift, Conan Gray and Mitski",
            color = Color.hsl(171f, 0.83f, 0.82f)),
        MixItem(title = "Billie Eilish Mix",
            imageUrl = "https://i.scdn.co/image/ab67616d0000b27371d62ea7ea8a5be92d3c1f62",
            artists = "Taylor Swift, Conan Gray and Mitski",
            color = Color.hsl(171f, 0.83f, 0.82f)))

    val yourShowsList = listOf(
        YourshowsItem(title = "The Journal.",
            topics = "Business & Technology",
            show = "Show - The Wall Street Journal",
            imageUrl = "https://image-cdn-fa.spotifycdn.com/image/ab6765630000ba8afed98c4fdc504416141e9409"),
        YourshowsItem(title = "Morning Brew Daily",
            topics = "Business & Technology - News",
            show = "Show - Morning Brew",
            imageUrl = "https://image-cdn-ak.spotifycdn.com/image/ab6765630000ba8afd2b6c30c87874a3fad79401"),
        YourshowsItem(title = "Morning Brew Daily",
            topics = "Business & Technology - News",
            show = "Show - Morning Brew",
            imageUrl = "https://image-cdn-ak.spotifycdn.com/image/ab6765630000ba8afd2b6c30c87874a3fad79401")
    )

    val madeForYouMixes = listOf(
        MixItem(title = "Drake Mix",
            artists = "Offset, Bryson Tiller and Lil Uzi Vert",
            imageUrl = "https://i.scdn.co/image/ab6761610000e5eb4293385d324db8558179afd9",
            color = Color.hsl(271f, 0.85f, 0.45f)),
        MixItem(title = "Billie Eilish Mix",
            imageUrl = "https://i.scdn.co/image/ab67616d0000b27371d62ea7ea8a5be92d3c1f62",
            artists = "Taylor Swift, Conan Gray and Mitski",
            color = Color.hsl(171f, 0.83f, 0.82f)),
        MixItem(title = "Billie Eilish Mix",
            imageUrl = "https://i.scdn.co/image/ab67616d0000b27371d62ea7ea8a5be92d3c1f62",
            artists = "Taylor Swift, Conan Gray and Mitski",
            color = Color.hsl(171f, 0.83f, 0.82f)))

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        bottomBar = {
            NavigationBar(
                containerColor = backgroundColor.copy(0.75f),
                tonalElevation = 0.dp
            ) {
                menuItens.forEachIndexed { index, item ->
                    NavigationBarItem(
                        selected = selectedTab == index,
                        onClick = { selectedTab = index },
                        icon = {
                            Icon(imageVector = item.icon, contentDescription = item.title)
                        },
                        label = {
                            Text(text = item.title)
                        },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = Color.White,
                            selectedTextColor = Color.White,
                            unselectedIconColor = Color.LightGray,
                            indicatorColor = backgroundColor.copy(0f),
                            unselectedTextColor = Color.LightGray
                        )

                    )
                }
            }
        }

    ) { innerPadding ->
        Column(
            modifier = Modifier.fillMaxSize().background(
                color = Color.hsl(0f, 0f, 0.07f)
            ),
            content = {
                LazyColumn(
                    modifier = Modifier.fillMaxWidth()
                        .padding(top = innerPadding.calculateTopPadding())
                        .padding(16.dp),
                ) {
                    item {
                        TopBarNavigation()
                    }
                    item {
                        CarouselSection(
                            sectionTitle = "To get you started",
                            items = getStartedMixes
                        ) { mix ->
                            MixCard(item = mix)
                        }
                    }
                    item {
                        CarouselSection(
                            sectionTitle = "Your shows",
                            items = yourShowsList
                        ) { show -> YourshowsCard(item = show) }
                    }

                    item {
                        CarouselSection(
                            sectionTitle = "Made for you",
                            items = madeForYouMixes
                        ) { madeforyou -> MixCard(item = madeforyou) }
                    }
                }
            })

    }
}