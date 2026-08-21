package com.example.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Fill
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

val GoldenYellow = Color(0xFFF5B800) // Authentic sunny golden yellow matching uploaded logo
val LeafLightGreen = Color(0xFF22C55E) // Bright fresh leaf green
val LeafDarkGreen = Color(0xFF15803D) // Forest leaf green accent

/**
 * Pixel-Perfect Authentic NETHAJI superm@rt Store Logo
 * Matches the uploaded reference with golden orbit ring, dual directional arrows, organic leaves, and typography.
 */
@Composable
fun NethajiLogo(
  modifier: Modifier = Modifier,
  onDarkBackground: Boolean = true,
  size: Dp = 48.dp
) {
  val secondaryTextColor = if (onDarkBackground) Color.White else Color(0xFF1E293B)
  val logoWidth = size * 1.55f
  val logoHeight = size

  Box(
    modifier = modifier.size(width = logoWidth, height = logoHeight),
    contentAlignment = Alignment.Center
  ) {
    // 1. Vector Orbit Ring, Arrow Heads, and Leaf Accents
    Canvas(modifier = Modifier.fillMaxSize()) {
      val w = this.size.width
      val h = this.size.height
      val strokePx = (size.value * 0.026f).dp.toPx().coerceAtLeast(2.5f)

      // A. Oval Ellipse Orbit Line
      val ellipseRect = Size(w * 0.94f, h * 0.84f)
      val ellipseTopLeft = Offset(w * 0.03f, h * 0.08f)

      // Top arc
      drawArc(
        color = GoldenYellow,
        startAngle = 185f,
        sweepAngle = 170f,
        useCenter = false,
        topLeft = ellipseTopLeft,
        size = ellipseRect,
        style = Stroke(width = strokePx, cap = StrokeCap.Round)
      )

      // Bottom arc
      drawArc(
        color = GoldenYellow,
        startAngle = 5f,
        sweepAngle = 170f,
        useCenter = false,
        topLeft = ellipseTopLeft,
        size = ellipseRect,
        style = Stroke(width = strokePx, cap = StrokeCap.Round)
      )

      // B. Top Arrow Head (Pointing Left at ~ top center)
      val topArrowX = w * 0.58f
      val topArrowY = h * 0.08f
      val arrowSize = (size.value * 0.09f).dp.toPx().coerceAtLeast(6f)

      val topArrowPath = Path().apply {
        moveTo(topArrowX, topArrowY - arrowSize * 0.7f)
        lineTo(topArrowX - arrowSize * 1.1f, topArrowY)
        lineTo(topArrowX, topArrowY + arrowSize * 0.7f)
        close()
      }
      drawPath(topArrowPath, color = GoldenYellow, style = Fill)

      // C. Bottom Arrow Head (Pointing Right at ~ bottom left)
      val botArrowX = w * 0.28f
      val botArrowY = h * 0.92f

      val botArrowPath = Path().apply {
        moveTo(botArrowX, botArrowY - arrowSize * 0.7f)
        lineTo(botArrowX - arrowSize * 1.1f, botArrowY)
        lineTo(botArrowX, botArrowY + arrowSize * 0.7f)
        close()
      }
      drawPath(botArrowPath, color = GoldenYellow, style = Fill)

      // D. Fresh Organic Leaves at Top-Right
      val leafOriginX = w * 0.76f
      val leafOriginY = h * 0.15f
      val leafLen = (size.value * 0.18f).dp.toPx()

      // Left Leaf (Tilted upwards)
      val leaf1 = Path().apply {
        moveTo(leafOriginX, leafOriginY)
        cubicTo(
          leafOriginX - leafLen * 0.5f, leafOriginY - leafLen * 0.6f,
          leafOriginX - leafLen * 0.2f, leafOriginY - leafLen * 1.2f,
          leafOriginX + leafLen * 0.1f, leafOriginY - leafLen * 1.1f
        )
        cubicTo(
          leafOriginX + leafLen * 0.3f, leafOriginY - leafLen * 0.5f,
          leafOriginX + leafLen * 0.1f, leafOriginY - leafLen * 0.2f,
          leafOriginX, leafOriginY
        )
        close()
      }
      drawPath(leaf1, color = LeafDarkGreen, style = Fill)

      // Right Leaf (Tilted right)
      val leaf2 = Path().apply {
        moveTo(leafOriginX + leafLen * 0.05f, leafOriginY - leafLen * 0.1f)
        cubicTo(
          leafOriginX + leafLen * 0.4f, leafOriginY - leafLen * 0.7f,
          leafOriginX + leafLen * 1.0f, leafOriginY - leafLen * 0.7f,
          leafOriginX + leafLen * 0.9f, leafOriginY - leafLen * 0.3f
        )
        cubicTo(
          leafOriginX + leafLen * 0.6f, leafOriginY - leafLen * 0.05f,
          leafOriginX + leafLen * 0.2f, leafOriginY,
          leafOriginX + leafLen * 0.05f, leafOriginY - leafLen * 0.1f
        )
        close()
      }
      drawPath(leaf2, color = LeafLightGreen, style = Fill)
    }

    // 2. Centered Typography ("NETHAJI" & "superm@rt")
    Column(
      horizontalAlignment = Alignment.CenterHorizontally,
      verticalArrangement = Arrangement.Center,
      modifier = Modifier.padding(horizontal = (size.value * 0.12f).dp)
    ) {
      // "NETHAJI"
      Text(
        text = "NETHAJI",
        fontWeight = FontWeight.Black,
        color = GoldenYellow,
        fontSize = (size.value * 0.30f).sp,
        letterSpacing = 1.2.sp,
        lineHeight = (size.value * 0.32f).sp
      )

      Spacer(modifier = Modifier.height((size.value * 0.01f).dp))

      // "superm@rt"
      Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center
      ) {
        Text(
          text = "superm",
          fontWeight = FontWeight.Bold,
          color = secondaryTextColor,
          fontSize = (size.value * 0.20f).sp,
          letterSpacing = 0.4.sp
        )
        Text(
          text = "@",
          fontWeight = FontWeight.Black,
          color = GoldenYellow,
          fontSize = (size.value * 0.24f).sp
        )
        Text(
          text = "rt",
          fontWeight = FontWeight.Bold,
          color = secondaryTextColor,
          fontSize = (size.value * 0.20f).sp,
          letterSpacing = 0.4.sp
        )
      }
    }
  }
}

/**
 * Large Decorative Banner Logo for Drawer Header
 */
@Composable
fun NethajiDrawerBrandCard(
  modifier: Modifier = Modifier
) {
  Surface(
    modifier = modifier,
    shape = RoundedCornerShape(14.dp),
    color = Color(0xFF0C381E), // Deep emerald supermarket background
    shadowElevation = 4.dp
  ) {
    Column(
      modifier = Modifier
        .fillMaxWidth()
        .padding(horizontal = 16.dp, vertical = 14.dp),
      horizontalAlignment = Alignment.CenterHorizontally
    ) {
      NethajiLogo(size = 56.dp, onDarkBackground = true)
      Spacer(modifier = Modifier.height(6.dp))
      Surface(
        shape = RoundedCornerShape(6.dp),
        color = Color.White.copy(alpha = 0.15f)
      ) {
        Text(
          text = "DAILY FRESH • 30 MIN EXPRESS DELIVERY",
          color = Color.White,
          fontWeight = FontWeight.Bold,
          fontSize = 8.5.sp,
          letterSpacing = 0.8.sp,
          modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
        )
      }
    }
  }
}
