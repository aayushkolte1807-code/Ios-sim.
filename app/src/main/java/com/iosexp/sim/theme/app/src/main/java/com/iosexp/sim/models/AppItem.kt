package com.iosexp.sim.models

import androidx.compose.ui.graphics.Color

data class AppItem(val name: String, val top: Color, val bottom: Color, val glyph: String)

val allApps = listOf(
    AppItem("Phone", Color(0xFF5BE17A), Color(0xFF1FAE4B), "☎"),
    AppItem("Messages", Color(0xFF6BEA7B), Color(0xFF22B14C), "✉"),
    AppItem("Browser", Color(0xFF4FB3FF), Color(0xFF0A6CFF), "◎"),
    AppItem("Camera", Color(0xFFB8BCC4), Color(0xFF6E737C), "◉"),
    AppItem("Photos", Color(0xFFFFD66B), Color(0xFFFF6B8A), "✿"),
    AppItem("Settings", Color(0xFFA3A8B0), Color(0xFF5E636B), "⚙"),
    AppItem("Clock", Color(0xFF2B2B2E), Color(0xFF000000), "◴"),
    AppItem("Calendar", Color(0xFFFFFFFF), Color(0xFFEDEDED), "21"),
    AppItem("Calculator", Color(0xFFFFB340), Color(0xFFFF8A00), "±"),
    AppItem("Music", Color(0xFFFF6A7F), Color(0xFFFA2D48), "♪"),
    AppItem("Weather", Color(0xFF5AC8FA), Color(0xFF1E7BE0), "☀"),
    AppItem("Maps", Color(0xFF7ED48B), Color(0xFF2E9BEA), "➤"),
    AppItem("Notes", Color(0xFFFFE680), Color(0xFFFFCC1F), "✎"),
    AppItem("Files", Color(0xFF58AEFF), Color(0xFF0A74F0), "▤"),
)
