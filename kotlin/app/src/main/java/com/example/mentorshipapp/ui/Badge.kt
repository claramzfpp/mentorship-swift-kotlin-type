package com.example.mentorshipapp.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

val BadgeGreen = Color(0xFF34C759)
val BadgeRed = Color(0xFFFF3B30)

// Article 2, section 3
@Composable
fun Badge(label: String, color: Color, modifier: Modifier = Modifier) {
    Text(
        text = label,
        color = Color.White,
        fontSize = 12.sp,
        fontWeight = FontWeight.Bold,
        // Order matters (Article 2, section 5.3): the background comes first so it also covers the padding.
        modifier = modifier
            .background(color, CircleShape)
            .padding(horizontal = 10.dp, vertical = 4.dp)
    )
}
