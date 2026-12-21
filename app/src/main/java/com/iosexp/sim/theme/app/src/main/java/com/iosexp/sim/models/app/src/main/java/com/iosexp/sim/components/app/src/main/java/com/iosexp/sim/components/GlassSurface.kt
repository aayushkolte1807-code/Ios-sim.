package com.iosexp.sim.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

@Composable
fun GlassSurface(modifier: Modifier = Modifier, radius: Dp = 28.dp, content: @Composable () -> Unit) {
    val shape = RoundedCornerShape(radius)
    Box(
        modifier.clip(shape)
            .background(Color(0x40FFFFFF))
            .border(0.5.dp, Color(0x55FFFFFF), shape)
    ) { content() }
}
