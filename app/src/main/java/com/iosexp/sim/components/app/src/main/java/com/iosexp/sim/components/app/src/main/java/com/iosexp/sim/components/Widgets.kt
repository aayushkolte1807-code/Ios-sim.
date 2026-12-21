package com.iosexp.sim.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.time.LocalTime

@Composable
fun ClockWidget(modifier: Modifier = Modifier) {
    val now = remember { LocalTime.now() }
    GlassSurface(modifier.aspectRatio(1f), radius = 26.dp) {
        Canvas(Modifier.fillMaxSize().padding(12.dp)) {
            val r = size.minDimension / 2
            val c = center
            drawCircle(Color(0xFF1C1C1E), r, c)
            for (i in 0 until 12) {
                rotate(i * 30f, c) {
                    drawLine(
                        Color.White,
                        Offset(c.x, c.y - r + r * 0.08f),
                        Offset(c.x, c.y - r + r * 0.17f),
                        strokeWidth = r * 0.03f
                    )
                }
            }
            val hourAngle = ((now.hour % 12) + now.minute / 60f) * 30f
            rotate(hourAngle, c) {
                drawLine(Color.White, c, Offset(c.x, c.y - r * 0.5f), strokeWidth = r * 0.07f, cap = StrokeCap.Round)
            }
            rotate(now.minute * 6f, c) {
                drawLine(Color.White, c, Offset(c.x, c.y - r * 0.75f), strokeWidth = r * 0.05f, cap = StrokeCap.Round)
            }
            drawCircle(Color(0xFFFF9500), r * 0.05f, c)
        }
    }
}

@Composable
fun WeatherWidget(modifier: Modifier = Modifier) {
    Box(
        modifier.aspectRatio(1f).clip(RoundedCornerShape(26.dp))
            .background(Brush.verticalGradient(listOf(Color(0xFF3A8DEB), Color(0xFF1E5FC0))))
    ) {
        Column(Modifier.fillMaxSize().padding(14.dp)) {
            Text("My Location", color = Color.White, fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
            Text("28°", color = Color.White, fontSize = 42.sp, fontWeight = FontWeight.Light)
            Spacer(Modifier.weight(1f))
            Text("Sunny", color = Color.White, fontSize = 13.sp, fontWeight = FontWeight.SemiBold)
            Text("H:31°  L:22°  · demo", color = Color(0xCCFFFFFF), fontSize = 11.sp)
        }
    }
}
