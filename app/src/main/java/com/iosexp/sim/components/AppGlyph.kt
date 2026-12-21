package com.iosexp.sim.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.sp
import java.time.LocalDate
import java.time.LocalTime
import java.util.Locale
import java.time.format.TextStyle as JTextStyle

@Composable
fun AppGlyph(name: String, iconSize: Dp) {
    if (name == "Calendar") {
        val today = remember { LocalDate.now() }
        val day = today.dayOfWeek.getDisplayName(JTextStyle.SHORT, Locale.ENGLISH).uppercase()
        Column(
            Modifier.size(iconSize),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(day, color = Color(0xFFFF3B30), fontSize = (iconSize.value * 0.17f).sp, fontWeight = FontWeight.Bold)
            Text(today.dayOfMonth.toString(), color = Color.Black, fontSize = (iconSize.value * 0.52f).sp, fontWeight = FontWeight.Light)
        }
        return
    }
    val now = remember { LocalTime.now() }
    Canvas(Modifier.size(iconSize)) {
        val w = this.size.width
        when (name) {
            "Phone" -> phone(w)
            "Messages" -> messages(w)
            "Browser" -> browser(w)
            "Camera" -> camera(w)
            "Photos" -> photos(w)
            "Settings" -> settings(w)
            "Clock" -> clock(w, now)
            "Calculator" -> calculator(w)
            "Music" -> music(w)
            "Weather" -> weather(w)
            "Maps" -> maps(w)
            "Notes" -> notes(w)
            "Files" -> files(w)
        }
    }
}

private fun DrawScope.phone(w: Float) {
    rotate(-45f, Offset(w / 2, w / 2)) {
        drawRoundRect(Color.White, Offset(w * 0.43f, w * 0.20f), Size(w * 0.14f, w * 0.60f), CornerRadius(w * 0.07f))
        drawCircle(Color.White, w * 0.13f, Offset(w * 0.5f, w * 0.22f))
        drawCircle(Color.White, w * 0.13f, Offset(w * 0.5f, w * 0.78f))
    }
}

private fun DrawScope.messages(w: Float) {
    drawOval(Color.White, Offset(w * 0.16f, w * 0.22f), Size(w * 0.68f, w * 0.50f))
    val tail = Path().apply {
        moveTo(w * 0.28f, w * 0.62f)
        lineTo(w * 0.21f, w * 0.80f)
        lineTo(w * 0.46f, w * 0.69f)
        close()
    }
    drawPath(tail, Color.White)
}

private fun DrawScope.browser(w: Float) {
    drawCircle(Color.White, radius = w * 0.34f, style = Stroke(w * 0.05f))
    rotate(45f, Offset(w / 2, w / 2)) {
        val up = Path().apply {
            moveTo(w * 0.5f, w * 0.20f); lineTo(w * 0.42f, w * 0.5f); lineTo(w * 0.58f, w * 0.5f); close()
        }
        val down = Path().apply {
            moveTo(w * 0.5f, w * 0.80f); lineTo(w * 0.42f, w * 0.5f); lineTo(w * 0.58f, w * 0.5f); close()
        }
        drawPath(up, Color(0xFFFF3B30))
        drawPath(down, Color.White)
    }
}

private fun DrawScope.camera(w: Float) {
    val body = Color(0xFF2C2C2E)
    drawRoundRect(body, Offset(w * 0.14f, w * 0.28f), Size(w * 0.72f, w * 0.46f), CornerRadius(w * 0.08f))
    drawRoundRect(body, Offset(w * 0.34f, w * 0.22f), Size(w * 0.32f, w * 0.12f), CornerRadius(w * 0.04f))
    val c = Offset(w * 0.5f, w * 0.51f)
    drawCircle(Color(0xFFD1D1D6), w * 0.17f, c)
    drawCircle(Color(0xFF1C1C1E), w * 0.12f, c)
    drawCircle(Color(0xFF3A3A5C), w * 0.06f, c)
}

private fun DrawScope.photos(w: Float) {
    drawRect(Color.White)
    val cols = listOf(
        Color(0xFFFF9500), Color(0xFFFFCC00), Color(0xFF34C759), Color(0xFF30B0C7),
        Color(0xFF007AFF), Color(0xFFAF52DE), Color(0xFFFF2D55), Color(0xFFFF3B30)
    )
    for (i in 0 until 8) {
        rotate(i * 45f, Offset(w / 2, w / 2)) {
            drawCircle(cols[i].copy(alpha = 0.75f), w * 0.17f, Offset(w * 0.5f, w * 0.31f))
        }
    }
}

private fun DrawScope.settings(w: Float) {
    val metal = Color(0xFFE5E5EA)
    for (i in 0 until 8) {
        rotate(i * 45f, Offset(w / 2, w / 2)) {
            drawRoundRect(metal, Offset(w * 0.45f, w * 0.14f), Size(w * 0.10f, w * 0.15f), CornerRadius(w * 0.02f))
        }
    }
    drawCircle(metal, w * 0.27f, Offset(w / 2, w / 2))
    drawCircle(Color(0xFF7A7F87), w * 0.12f, Offset(w / 2, w / 2))
}

private fun DrawScope.clock(w: Float, now: LocalTime) {
    drawRect(Color.Black)
    val c = Offset(w / 2, w / 2)
    drawCircle(Color.White, w * 0.40f, c)
    for (i in 0 until 12) {
        rotate(i * 30f, c) {
            drawLine(Color.Black, Offset(w / 2, w * 0.12f), Offset(w / 2, w * 0.17f), strokeWidth = w * 0.015f)
        }
    }
    val hourAngle = ((now.hour % 12) + now.minute / 60f) * 30f
    val minAngle = now.minute * 6f
    rotate(hourAngle, c) {
        drawLine(Color.Black, c, Offset(w / 2, w * 0.28f), strokeWidth = w * 0.04f, cap = StrokeCap.Round)
    }
    rotate(minAngle, c) {
        drawLine(Color.Black, c, Offset(w / 2, w * 0.20f), strokeWidth = w * 0.03f, cap = StrokeCap.Round)
    }
    drawCircle(Color(0xFFFF9500), w * 0.025f, c)
}

private fun DrawScope.calculator(w: Float) {
    drawRect(Color(0xFF1C1C1E))
    for (r in 0..3) {
        for (c in 0..3) {
            val col = when {
                c == 3 -> Color(0xFFFF9500)
                r == 0 -> Color(0xFFA5A5A5)
                else -> Color(0xFF505055)
            }
            drawCircle(col, w * 0.085f, Offset(w * (0.2f + 0.2f * c), w * (0.2f + 0.2f * r)))
        }
    }
}

private fun DrawScope.music(w: Float) {
    drawCircle(Color.White, w * 0.11f, Offset(w * 0.38f, w * 0.68f))
    drawRect(Color.White, Offset(w * 0.46f, w * 0.24f), Size(w * 0.06f, w * 0.44f))
    drawLine(Color.White, Offset(w * 0.46f, w * 0.27f), Offset(w * 0.72f, w * 0.35f), strokeWidth = w * 0.09f, cap = StrokeCap.Round)
}

private fun DrawScope.weather(w: Float) {
    drawCircle(Color(0xFFFFD60A), w * 0.20f, Offset(w * 0.38f, w * 0.36f))
    drawCircle(Color.White, w * 0.14f, Offset(w * 0.40f, w * 0.62f))
    drawCircle(Color.White, w * 0.18f, Offset(w * 0.58f, w * 0.57f))
    drawRoundRect(Color.White, Offset(w * 0.24f, w * 0.62f), Size(w * 0.56f, w * 0.16f), CornerRadius(w * 0.08f))
}

private fun DrawScope.maps(w: Float) {
    drawRect(Color(0xFFE8F0E0))
    drawLine(Color.White, Offset(0f, w * 0.7f), Offset(w, w * 0.3f), strokeWidth = w * 0.12f)
    drawLine(Color(0xFF0A84FF), Offset(w * 0.15f, w * 0.85f), Offset(w * 0.55f, w * 0.45f), strokeWidth = w * 0.05f, cap = StrokeCap.Round)
    drawCircle(Color(0xFFFF3B30), w * 0.13f, Offset(w * 0.62f, w * 0.36f))
    drawCircle(Color.White, w * 0.05f, Offset(w * 0.62f, w * 0.36f))
}

private fun DrawScope.notes(w: Float) {
    drawRect(Color.White)
    drawRect(Color(0xFFFFCC1F), Offset.Zero, Size(w, w * 0.28f))
    for (i in 0..2) {
        val y = w * (0.45f + 0.15f * i)
        drawLine(Color(0xFFD1D1D6), Offset(w * 0.15f, y), Offset(w * 0.85f, y), strokeWidth = w * 0.02f)
    }
}

private fun DrawScope.files(w: Float) {
    drawRect(Color.White)
    val blue = Color(0xFF1E88FF)
    drawRoundRect(blue, Offset(w * 0.18f, w * 0.30f), Size(w * 0.64f, w * 0.46f), CornerRadius(w * 0.05f))
    drawRoundRect(blue, Offset(w * 0.18f, w * 0.24f), Size(w * 0.26f, w * 0.12f), CornerRadius(w * 0.04f))
}
