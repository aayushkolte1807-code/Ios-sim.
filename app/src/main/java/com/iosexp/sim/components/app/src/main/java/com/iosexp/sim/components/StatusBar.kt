package com.iosexp.sim.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.time.LocalTime

@Composable
fun IosStatusBar(modifier: Modifier = Modifier) {
    val now = remember { LocalTime.now() }
    val h = if (now.hour % 12 == 0) 12 else now.hour % 12
    val time = "%d:%02d".format(h, now.minute)
    Box(modifier.fillMaxWidth().height(44.dp).padding(horizontal = 26.dp)) {
        Text(
            time, color = Color.White, fontSize = 16.sp, fontWeight = FontWeight.SemiBold,
            modifier = Modifier.align(Alignment.CenterStart)
        )
        Box(
            Modifier.align(Alignment.Center).width(118.dp).height(34.dp)
                .clip(RoundedCornerShape(17.dp)).background(Color.Black)
        )
        Row(Modifier.align(Alignment.CenterEnd), verticalAlignment = Alignment.CenterVertically) {
            SignalBars()
            Spacer(Modifier.width(6.dp))
            WifiIcon()
            Spacer(Modifier.width(6.dp))
            BatteryIcon()
        }
    }
}

@Composable
private fun SignalBars() {
    Canvas(Modifier.size(18.dp, 12.dp)) {
        for (i in 0..3) {
            val bh = size.height * (0.35f + 0.22f * i)
            drawRoundRect(
                Color.White,
                Offset(i * size.width / 4f, size.height - bh),
                Size(size.width / 4f * 0.7f, bh),
                CornerRadius(1.5f)
            )
        }
    }
}

@Composable
private fun WifiIcon() {
    Canvas(Modifier.size(16.dp, 12.dp)) {
        val cx = size.width / 2
        val by = size.height
        for (i in 1..3) {
            val r = size.width * 0.16f * i
            drawArc(
                Color.White, 225f, 90f, false,
                Offset(cx - r, by - r), Size(2 * r, 2 * r),
                style = Stroke(size.width * 0.12f, cap = StrokeCap.Round)
            )
        }
        drawCircle(Color.White, size.width * 0.06f, Offset(cx, by - size.width * 0.03f))
    }
}

@Composable
private fun BatteryIcon() {
    Canvas(Modifier.size(26.dp, 13.dp)) {
        val bodyW = size.width * 0.92f
        drawRoundRect(
            Color(0x99FFFFFF), Offset.Zero, Size(bodyW, size.height),
            CornerRadius(size.height * 0.3f), style = Stroke(2f)
        )
        drawRoundRect(
            Color.White, Offset(3f, 3f), Size((bodyW - 6f) * 0.8f, size.height - 6f),
            CornerRadius(size.height * 0.2f)
        )
        drawRoundRect(
            Color(0x99FFFFFF), Offset(size.width * 0.94f, size.height * 0.33f),
            Size(size.width * 0.05f, size.height * 0.34f), CornerRadius(1f)
        )
    }
}
