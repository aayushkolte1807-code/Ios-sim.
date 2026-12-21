package com.iosexp.sim.screens

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.iosexp.sim.components.GlassSurface
import com.iosexp.sim.components.IconTile
import com.iosexp.sim.models.allApps

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun HomeScreen() {
    val dockApps = allApps.take(4)
    val gridApps = allApps.drop(4)
    val pages = gridApps.chunked(12).ifEmpty { listOf(emptyList()) }
    val pager = rememberPagerState { pages.size }

    Box(
        Modifier.fillMaxSize().background(
            Brush.linearGradient(listOf(Color(0xFF3A1C71), Color(0xFFD76D77), Color(0xFFFFAF7B)))
        )
    ) {
        Column(Modifier.fillMaxSize().statusBarsPadding().navigationBarsPadding()) {
            Text("9:41", color = Color.White, fontSize = 15.sp,
                modifier = Modifier.padding(start = 28.dp, top = 8.dp))
            Spacer(Modifier.height(24.dp))
            HorizontalPager(pager, Modifier.weight(1f)) { page ->
                Column(Modifier.fillMaxWidth().padding(horizontal = 20.dp),
                    verticalArrangement = Arrangement.spacedBy(22.dp)) {
                    pages[page].chunked(4).forEach { row ->
                        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            row.forEach { IconTile(it) }
                            repeat(4 - row.size) { Spacer(Modifier.width(60.dp)) }
                        }
                    }
                }
            }
            Row(Modifier.align(Alignment.CenterHorizontally).padding(8.dp)) {
                repeat(pages.size) { i ->
                    Box(Modifier.padding(3.dp).size(7.dp).clip(CircleShape)
                        .background(if (i == pager.currentPage) Color.White else Color(0x66FFFFFF)))
                }
            }
            GlassSurface(Modifier.fillMaxWidth().padding(horizontal = 12.dp, vertical = 8.dp), radius = 34.dp) {
                Row(Modifier.fillMaxWidth().padding(14.dp), horizontalArrangement = Arrangement.SpaceBetween) {
                    dockApps.forEach { IconTile(it, showLabel = false) }
                }
            }
        }
    }
}
