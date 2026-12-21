package com.iosexp.sim.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.iosexp.sim.models.AppItem

@Composable
fun IconTile(app: AppItem, size: Int = 60, showLabel: Boolean = true) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Box(
            Modifier.size(size.dp)
                .clip(RoundedCornerShape((size * 0.225f).dp))
                .background(Brush.verticalGradient(listOf(app.top, app.bottom))),
            contentAlignment = Alignment.Center
        ) {
            val dark = app.name == "Calendar"
            Text(app.glyph, color = if (dark) Color.Red else Color.White, fontSize = (size * 0.45f).sp)
        }
        if (showLabel) {
            Spacer(Modifier.height(4.dp))
            Text(app.name, color = Color.White, fontSize = 11.sp, maxLines = 1)
        }
    }
}
