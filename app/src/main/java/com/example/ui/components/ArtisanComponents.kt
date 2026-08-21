package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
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
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material.icons.outlined.StarOutline
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.AmberContainer
import com.example.ui.theme.AmberTertiary
import com.example.ui.theme.SageContainer
import com.example.ui.theme.SageSecondary
import com.example.ui.theme.SandBorder
import com.example.ui.theme.SandSurface
import com.example.ui.theme.SandSurfaceVariant
import com.example.ui.theme.SuccessGreen
import com.example.ui.theme.SuccessGreenContainer
import com.example.ui.theme.TerracottaContainer
import com.example.ui.theme.TerracottaDark
import com.example.ui.theme.TerracottaPrimary
import com.example.ui.theme.TextMuted
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary
import com.example.ui.theme.WarningAmber

/**
 * Procedural tactile illustration for artisan handmade products
 */
@Composable
fun ProductIllustrationBox(
  themeKey: String,
  modifier: Modifier = Modifier,
  badgeText: String? = null
) {
  Box(
    modifier = modifier
      .clip(RoundedCornerShape(16.dp))
      .background(
        when (themeKey) {
          "pottery_mug" -> Brush.verticalGradient(listOf(Color(0xFFFBF4EE), Color(0xFFF3E2D5)))
          "leather_journal" -> Brush.verticalGradient(listOf(Color(0xFFF5EFEA), Color(0xFFE8D7C7)))
          "scented_candle" -> Brush.verticalGradient(listOf(Color(0xFFFCF7EE), Color(0xFFF3E7CF)))
          "macrame_hanging" -> Brush.verticalGradient(listOf(Color(0xFFF4F7F4), Color(0xFFDCE6DF)))
          "wooden_bowl" -> Brush.verticalGradient(listOf(Color(0xFFF8F2EC), Color(0xFFE4D3C0)))
          "silver_pendant" -> Brush.verticalGradient(listOf(Color(0xFFEFF5F3), Color(0xFFD5E5E0)))
          "ceramic_vase" -> Brush.verticalGradient(listOf(Color(0xFFFAF2ED), Color(0xFFEBD3C4)))
          else -> Brush.verticalGradient(listOf(Color(0xFFF6F3EE), Color(0xFFE8E0D5)))
        }
      ),
    contentAlignment = Alignment.Center
  ) {
    Canvas(modifier = Modifier.fillMaxSize().padding(16.dp)) {
      val w = size.width
      val h = size.height
      val cx = w / 2f
      val cy = h / 2f

      when (themeKey) {
        "pottery_mug" -> {
          // Ceramic mug body
          val mugPath = Path().apply {
            moveTo(cx - w * 0.28f, cy - h * 0.22f)
            lineTo(cx + w * 0.22f, cy - h * 0.22f)
            lineTo(cx + w * 0.18f, cy + h * 0.25f)
            cubicTo(
              cx + w * 0.15f, cy + h * 0.32f,
              cx - w * 0.25f, cy + h * 0.32f,
              cx - w * 0.28f, cy + h * 0.25f
            )
            close()
          }
          drawPath(mugPath, color = Color(0xFFD97746))

          // Raw clay bottom
          val rawBottom = Path().apply {
            moveTo(cx - w * 0.27f, cy + h * 0.16f)
            lineTo(cx + w * 0.19f, cy + h * 0.16f)
            lineTo(cx + w * 0.18f, cy + h * 0.25f)
            cubicTo(
              cx + w * 0.15f, cy + h * 0.32f,
              cx - w * 0.25f, cy + h * 0.32f,
              cx - w * 0.28f, cy + h * 0.25f
            )
            close()
          }
          drawPath(rawBottom, color = Color(0xFFA85124))

          // Glaze drip & rim
          drawOval(
            color = Color(0xFFFFF7EF),
            topLeft = Offset(cx - w * 0.28f, cy - h * 0.27f),
            size = androidx.compose.ui.geometry.Size(w * 0.50f, h * 0.10f)
          )

          // Handle
          val handlePath = Path().apply {
            moveTo(cx + w * 0.20f, cy - h * 0.12f)
            cubicTo(
              cx + w * 0.40f, cy - h * 0.10f,
              cx + w * 0.40f, cy + h * 0.18f,
              cx + w * 0.18f, cy + h * 0.16f
            )
          }
          drawPath(handlePath, color = Color(0xFFD97746), style = Stroke(width = w * 0.07f))

          // Speckles
          drawCircle(Color(0xFF4A342B), radius = 2.5f, center = Offset(cx - w * 0.1f, cy - h * 0.05f))
          drawCircle(Color(0xFF4A342B), radius = 3f, center = Offset(cx + w * 0.08f, cy + h * 0.02f))
          drawCircle(Color(0xFF4A342B), radius = 2f, center = Offset(cx - w * 0.18f, cy + h * 0.08f))
          drawCircle(Color(0xFF4A342B), radius = 3.5f, center = Offset(cx, cy + h * 0.09f))
        }

        "leather_journal" -> {
          // Leather notebook cover
          val cover = Path().apply {
            moveTo(cx - w * 0.30f, cy - h * 0.32f)
            lineTo(cx + w * 0.28f, cy - h * 0.28f)
            lineTo(cx + w * 0.24f, cy + h * 0.32f)
            lineTo(cx - w * 0.34f, cy + h * 0.28f)
            close()
          }
          drawPath(cover, color = Color(0xFF8B4513))

          // Leather wrap flap & strap
          val strap = Path().apply {
            moveTo(cx - w * 0.33f, cy - h * 0.04f)
            lineTo(cx + w * 0.32f, cy - h * 0.01f)
            lineTo(cx + w * 0.32f, cy + h * 0.06f)
            lineTo(cx - w * 0.33f, cy + h * 0.03f)
            close()
          }
          drawPath(strap, color = Color(0xFF5C2C10))

          // Brass buckle
          drawCircle(Color(0xFFD4AF37), radius = w * 0.05f, center = Offset(cx + w * 0.15f, cy + h * 0.02f))
          drawCircle(Color(0xFF331D08), radius = w * 0.02f, center = Offset(cx + w * 0.15f, cy + h * 0.02f))

          // Saddle stitching lines
          drawLine(
            color = Color(0xFFEEDBB2),
            start = Offset(cx - w * 0.28f, cy - h * 0.29f),
            end = Offset(cx - w * 0.32f, cy + h * 0.25f),
            strokeWidth = 2.5f
          )
        }

        "scented_candle" -> {
          // Amber Glass Jar
          val jar = Path().apply {
            moveTo(cx - w * 0.24f, cy - h * 0.12f)
            lineTo(cx + w * 0.24f, cy - h * 0.12f)
            lineTo(cx + w * 0.22f, cy + h * 0.28f)
            lineTo(cx - w * 0.22f, cy + h * 0.28f)
            close()
          }
          drawPath(jar, color = Color(0xFFC07025))

          // Soy wax top
          drawOval(
            color = Color(0xFFFFF9EE),
            topLeft = Offset(cx - w * 0.23f, cy - h * 0.16f),
            size = androidx.compose.ui.geometry.Size(w * 0.46f, h * 0.08f)
          )

          // Wooden wick
          drawLine(
            color = Color(0xFF5A3825),
            start = Offset(cx, cy - h * 0.13f),
            end = Offset(cx, cy - h * 0.20f),
            strokeWidth = 4.5f
          )

          // Glowing Candle Flame
          val flame = Path().apply {
            moveTo(cx, cy - h * 0.35f)
            cubicTo(
              cx + w * 0.10f, cy - h * 0.26f,
              cx + w * 0.08f, cy - h * 0.18f,
              cx, cy - h * 0.18f
            )
            cubicTo(
              cx - w * 0.08f, cy - h * 0.18f,
              cx - w * 0.10f, cy - h * 0.26f,
              cx, cy - h * 0.35f
            )
            close()
          }
          drawPath(flame, color = Color(0xFFFFB300))
          drawCircle(Color(0xFFFFF176), radius = w * 0.04f, center = Offset(cx, cy - h * 0.24f))
        }

        "macrame_hanging" -> {
          // Wooden branch
          drawLine(
            color = Color(0xFF795548),
            start = Offset(cx - w * 0.35f, cy - h * 0.25f),
            end = Offset(cx + w * 0.35f, cy - h * 0.22f),
            strokeWidth = 8f
          )

          // Hanging cords
          for (i in -4..4) {
            val startX = cx + (i * w * 0.07f)
            val path = Path().apply {
              moveTo(startX, cy - h * 0.23f)
              lineTo(startX, cy + h * 0.15f)
              lineTo(cx, cy + h * 0.32f)
            }
            drawPath(path, color = Color(0xFFECE5D8), style = Stroke(width = 3.5f))
          }
          // Central diamond knot
          val diamond = Path().apply {
            moveTo(cx, cy - h * 0.15f)
            lineTo(cx + w * 0.16f, cy)
            lineTo(cx, cy + h * 0.15f)
            lineTo(cx - w * 0.16f, cy)
            close()
          }
          drawPath(diamond, color = Color(0xFFDED3C1))
        }

        "wooden_bowl" -> {
          // Walnut bowl silhouette
          val bowl = Path().apply {
            moveTo(cx - w * 0.38f, cy - h * 0.05f)
            cubicTo(
              cx - w * 0.30f, cy + h * 0.30f,
              cx + w * 0.30f, cy + h * 0.30f,
              cx + w * 0.38f, cy - h * 0.05f
            )
            close()
          }
          drawPath(bowl, color = Color(0xFF4E2C1D))

          // Live edge grain rings
          drawOval(
            color = Color(0xFF6D3E29),
            topLeft = Offset(cx - w * 0.36f, cy - h * 0.12f),
            size = androidx.compose.ui.geometry.Size(w * 0.72f, h * 0.14f)
          )
          drawOval(
            color = Color(0xFF8B5138),
            topLeft = Offset(cx - w * 0.28f, cy - h * 0.09f),
            size = androidx.compose.ui.geometry.Size(w * 0.56f, h * 0.09f)
          )
        }

        "silver_pendant" -> {
          // Silver chain
          drawCircle(
            color = Color(0xFFB0BEC5),
            radius = w * 0.25f,
            center = Offset(cx, cy - h * 0.15f),
            style = Stroke(width = 2.5f)
          )
          // Emerald Bezel
          val gem = Path().apply {
            moveTo(cx, cy - h * 0.08f)
            lineTo(cx + w * 0.16f, cy + h * 0.05f)
            lineTo(cx + w * 0.10f, cy + h * 0.25f)
            lineTo(cx - w * 0.10f, cy + h * 0.25f)
            lineTo(cx - w * 0.16f, cy + h * 0.05f)
            close()
          }
          drawPath(gem, color = Color(0xFF1B5E20))
          drawPath(gem, color = Color(0xFF81C784), style = Stroke(width = 3.5f))
          // Facet shine
          drawCircle(Color(0xFFA5D6A7), radius = 5f, center = Offset(cx - 8f, cy + 10f))
        }

        "ceramic_vase" -> {
          // Dune Vase
          val vase = Path().apply {
            moveTo(cx - w * 0.12f, cy - h * 0.32f)
            lineTo(cx + w * 0.12f, cy - h * 0.32f)
            cubicTo(
              cx + w * 0.35f, cy - h * 0.10f,
              cx + w * 0.30f, cy + h * 0.22f,
              cx + w * 0.18f, cy + h * 0.32f
            )
            lineTo(cx - w * 0.18f, cy + h * 0.32f)
            cubicTo(
              cx - w * 0.30f, cy + h * 0.22f,
              cx - w * 0.35f, cy - h * 0.10f,
              cx - w * 0.12f, cy - h * 0.32f
            )
            close()
          }
          drawPath(vase, color = Color(0xFFC97C5D))
          // Organic curve texture
          val line1 = Path().apply {
            moveTo(cx - w * 0.18f, cy - h * 0.05f)
            cubicTo(cx - w * 0.05f, cy, cx + w * 0.15f, cy - h * 0.08f, cx + w * 0.24f, cy - h * 0.02f)
          }
          drawPath(line1, color = Color(0xFFE9B49E), style = Stroke(width = 3.5f))
        }

        else -> {
          // Handwoven Throw Blanket
          val blanket = Path().apply {
            moveTo(cx - w * 0.32f, cy - h * 0.25f)
            lineTo(cx + w * 0.32f, cy - h * 0.25f)
            lineTo(cx + w * 0.28f, cy + h * 0.25f)
            lineTo(cx - w * 0.28f, cy + h * 0.25f)
            close()
          }
          drawPath(blanket, color = Color(0xFF8D6E63))
          // Weave cross patterns
          for (j in -2..2) {
            drawLine(
              color = Color(0xFFD7CCC8),
              start = Offset(cx - w * 0.30f, cy + (j * h * 0.08f)),
              end = Offset(cx + w * 0.30f, cy + (j * h * 0.08f)),
              strokeWidth = 3f
            )
          }
        }
      }
    }

    if (badgeText != null) {
      Surface(
        modifier = Modifier
          .align(Alignment.TopStart)
          .padding(8.dp),
        shape = RoundedCornerShape(8.dp),
        color = TerracottaPrimary,
        contentColor = Color.White
      ) {
        Text(
          text = badgeText,
          style = MaterialTheme.typography.labelSmall,
          fontWeight = FontWeight.Bold,
          modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
        )
      }
    }
  }
}

/**
 * 5-Star Rating component
 */
@Composable
fun StarRatingBar(
  rating: Float,
  modifier: Modifier = Modifier,
  starSize: Dp = 16.dp,
  showValue: Boolean = true,
  interactive: Boolean = false,
  onRatingChanged: ((Int) -> Unit)? = null
) {
  Row(
    modifier = modifier,
    verticalAlignment = Alignment.CenterVertically
  ) {
    for (i in 1..5) {
      val isFilled = i <= rating
      Icon(
        imageVector = if (isFilled) Icons.Default.Star else Icons.Outlined.StarOutline,
        contentDescription = "$i Stars",
        tint = if (isFilled) AmberTertiary else SandBorder,
        modifier = Modifier
          .size(starSize)
          .then(
            if (interactive && onRatingChanged != null) {
              Modifier.clickable { onRatingChanged(i) }
            } else Modifier
          )
      )
      if (i < 5) Spacer(modifier = Modifier.width(2.dp))
    }
    if (showValue) {
      Spacer(modifier = Modifier.width(6.dp))
      Text(
        text = String.format("%.1f", rating),
        style = MaterialTheme.typography.labelMedium,
        fontWeight = FontWeight.Bold,
        color = TextPrimary
      )
    }
  }
}

/**
 * Floating Animated Push Notification Banner
 */
@Composable
fun PushNotificationBanner(
  title: String,
  body: String,
  visible: Boolean,
  onDismiss: () -> Unit,
  onClick: () -> Unit,
  modifier: Modifier = Modifier
) {
  AnimatedVisibility(
    visible = visible,
    enter = slideInVertically(initialOffsetY = { -it }),
    exit = slideOutVertically(targetOffsetY = { -it }),
    modifier = modifier
  ) {
    Card(
      modifier = Modifier
        .fillMaxWidth()
        .padding(horizontal = 16.dp, vertical = 8.dp)
        .shadow(12.dp, RoundedCornerShape(16.dp))
        .clickable { onClick() }
        .testTag("push_notification_banner"),
      shape = RoundedCornerShape(16.dp),
      colors = CardDefaults.cardColors(
        containerColor = SandSurfaceVariant
      ),
      elevation = CardDefaults.cardElevation(8.dp)
    ) {
      Row(
        modifier = Modifier
          .fillMaxWidth()
          .padding(14.dp),
        verticalAlignment = Alignment.CenterVertically
      ) {
        Box(
          modifier = Modifier
            .size(42.dp)
            .clip(CircleShape)
            .background(TerracottaContainer),
          contentAlignment = Alignment.Center
        ) {
          Icon(
            imageVector = Icons.Default.Notifications,
            contentDescription = "Notification",
            tint = TerracottaPrimary,
            modifier = Modifier.size(22.dp)
          )
        }

        Spacer(modifier = Modifier.width(12.dp))

        Column(modifier = Modifier.weight(1f)) {
          Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
              text = title,
              style = MaterialTheme.typography.titleSmall,
              fontWeight = FontWeight.Bold,
              color = TextPrimary,
              maxLines = 1,
              overflow = TextOverflow.Ellipsis
            )
            Spacer(modifier = Modifier.width(4.dp))
            Surface(
              shape = RoundedCornerShape(4.dp),
              color = TerracottaPrimary
            ) {
              Text(
                text = "LIVE",
                style = MaterialTheme.typography.labelSmall,
                color = Color.White,
                fontSize = 9.sp,
                modifier = Modifier.padding(horizontal = 4.dp, vertical = 1.dp)
              )
            }
          }
          Spacer(modifier = Modifier.height(2.dp))
          Text(
            text = body,
            style = MaterialTheme.typography.bodySmall,
            color = TextSecondary,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis
          )
        }

        IconButton(
          onClick = onDismiss,
          modifier = Modifier.size(28.dp)
        ) {
          Icon(
            imageVector = Icons.Default.Close,
            contentDescription = "Dismiss",
            tint = TextMuted,
            modifier = Modifier.size(16.dp)
          )
        }
      }
    }
  }
}

/**
 * Interactive Real-Time Courier Map Canvas
 */
@Composable
fun RealTimeTrackingRouteCanvas(
  progressPercent: Float,
  statusCode: Int,
  modifier: Modifier = Modifier
) {
  val infiniteTransition = rememberInfiniteTransition(label = "pulse")
  val pulseRadius by infiniteTransition.animateFloat(
    initialValue = 8f,
    targetValue = 22f,
    animationSpec = infiniteRepeatable(
      animation = tween(1400, easing = FastOutSlowInEasing),
      repeatMode = RepeatMode.Restart
    ),
    label = "pulseRadius"
  )
  val pulseAlpha by infiniteTransition.animateFloat(
    initialValue = 0.6f,
    targetValue = 0.0f,
    animationSpec = infiniteRepeatable(
      animation = tween(1400, easing = FastOutSlowInEasing),
      repeatMode = RepeatMode.Restart
    ),
    label = "pulseAlpha"
  )

  Card(
    modifier = modifier
      .fillMaxWidth()
      .height(180.dp)
      .clip(RoundedCornerShape(16.dp)),
    shape = RoundedCornerShape(16.dp),
    colors = CardDefaults.cardColors(containerColor = Color(0xFFF1EAE0))
  ) {
    Box(modifier = Modifier.fillMaxSize()) {
      Canvas(modifier = Modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height

        // Draw Stylized Street Grid Lines
        val gridColor = Color(0xFFE2D6C6)
        for (i in 1..6) {
          val y = (h / 7f) * i
          drawLine(gridColor, Offset(0f, y), Offset(w, y), strokeWidth = 3f)
        }
        for (i in 1..8) {
          val x = (w / 9f) * i
          drawLine(gridColor, Offset(x, 0f), Offset(x, h), strokeWidth = 3f)
        }

        // River / Parkland Accent
        val parkPath = Path().apply {
          moveTo(0f, h * 0.7f)
          cubicTo(w * 0.3f, h * 0.85f, w * 0.6f, h * 0.65f, w, h * 0.8f)
          lineTo(w, h)
          lineTo(0f, h)
          close()
        }
        drawPath(parkPath, color = Color(0xFFDEE8E0))

        // Waypoints:
        // P0: Artisan Studio (Left)
        // P1: Packaging Hub (Mid-left)
        // P2: Courier Dispatch Route (Mid)
        // P3: Neighborhood Turn (Mid-right)
        // P4: Customer Home (Right)
        val p0 = Offset(w * 0.12f, h * 0.40f)
        val p1 = Offset(w * 0.32f, h * 0.28f)
        val p2 = Offset(w * 0.54f, h * 0.55f)
        val p3 = Offset(w * 0.74f, h * 0.35f)
        val p4 = Offset(w * 0.90f, h * 0.50f)

        val fullRoute = Path().apply {
          moveTo(p0.x, p0.y)
          lineTo(p1.x, p1.y)
          lineTo(p2.x, p2.y)
          lineTo(p3.x, p3.y)
          lineTo(p4.x, p4.y)
        }

        // Base route path (Inactive)
        drawPath(
          path = fullRoute,
          color = Color(0xFFB0A294),
          style = Stroke(width = 8f)
        )

        // Traversed route path (Active Terracotta)
        val currentCoord = when {
          progressPercent <= 0.25f -> {
            val t = progressPercent / 0.25f
            Offset(p0.x + (p1.x - p0.x) * t, p0.y + (p1.y - p0.y) * t)
          }
          progressPercent <= 0.50f -> {
            val t = (progressPercent - 0.25f) / 0.25f
            Offset(p1.x + (p2.x - p1.x) * t, p1.y + (p2.y - p1.y) * t)
          }
          progressPercent <= 0.75f -> {
            val t = (progressPercent - 0.50f) / 0.25f
            Offset(p2.x + (p3.x - p2.x) * t, p2.y + (p3.y - p2.y) * t)
          }
          else -> {
            val t = ((progressPercent - 0.75f) / 0.25f).coerceAtMost(1f)
            Offset(p3.x + (p4.x - p3.x) * t, p3.y + (p4.y - p3.y) * t)
          }
        }

        val activeRoute = Path().apply {
          moveTo(p0.x, p0.y)
          if (progressPercent > 0.25f) lineTo(p1.x, p1.y)
          if (progressPercent > 0.50f) lineTo(p2.x, p2.y)
          if (progressPercent > 0.75f) lineTo(p3.x, p3.y)
          lineTo(currentCoord.x, currentCoord.y)
        }
        drawPath(
          path = activeRoute,
          color = TerracottaPrimary,
          style = Stroke(width = 8f)
        )

        // Draw Studio Origin Pin
        drawCircle(color = SageSecondary, radius = 9f, center = p0)
        drawCircle(color = Color.White, radius = 4f, center = p0)

        // Draw Destination Home Pin
        drawCircle(color = Color(0xFF2E7D32), radius = 10f, center = p4)
        drawCircle(color = Color.White, radius = 5f, center = p4)

        // Draw Animated Courier Pulse & Pin
        drawCircle(
          color = TerracottaPrimary.copy(alpha = pulseAlpha),
          radius = pulseRadius,
          center = currentCoord
        )
        drawCircle(
          color = TerracottaDark,
          radius = 12f,
          center = currentCoord
        )
        drawCircle(
          color = Color.White,
          radius = 6f,
          center = currentCoord
        )
      }

      // Map Overlays
      Row(
        modifier = Modifier
          .align(Alignment.TopStart)
          .padding(12.dp),
        verticalAlignment = Alignment.CenterVertically
      ) {
        Surface(
          shape = RoundedCornerShape(8.dp),
          color = SandSurface.copy(alpha = 0.92f),
          shadowElevation = 2.dp
        ) {
          Row(
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically
          ) {
            Box(
              modifier = Modifier
                .size(8.dp)
                .clip(CircleShape)
                .background(if (statusCode >= 4) SuccessGreen else TerracottaPrimary)
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text(
              text = if (statusCode == 5) "DELIVERED" else if (statusCode == 4) "OUT FOR DELIVERY" else "IN ARTISAN TRANSIT",
              style = MaterialTheme.typography.labelSmall,
              fontWeight = FontWeight.Bold,
              color = TextPrimary
            )
          }
        }
      }

      // Bottom Legend
      Row(
        modifier = Modifier
          .align(Alignment.BottomCenter)
          .fillMaxWidth()
          .background(SandSurface.copy(alpha = 0.90f))
          .padding(horizontal = 12.dp, vertical = 6.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
      ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
          Text(text = "🏺 Studio Origin", style = MaterialTheme.typography.labelSmall, color = TextSecondary)
          Text(text = " ➔ ", style = MaterialTheme.typography.labelSmall, color = TextMuted)
          Text(text = "🚚 EcoCourier", style = MaterialTheme.typography.labelSmall, color = TerracottaPrimary, fontWeight = FontWeight.Bold)
          Text(text = " ➔ ", style = MaterialTheme.typography.labelSmall, color = TextMuted)
          Text(text = "🏡 Your Home", style = MaterialTheme.typography.labelSmall, color = TextSecondary)
        }
      }
    }
  }
}

/**
 * Trust & Security Guarantee Badge Row
 */
@Composable
fun SecurityBadgeRow(modifier: Modifier = Modifier) {
  Row(
    modifier = modifier
      .fillMaxWidth()
      .clip(RoundedCornerShape(12.dp))
      .background(SandSurfaceVariant)
      .border(1.dp, SandBorder, RoundedCornerShape(12.dp))
      .padding(horizontal = 12.dp, vertical = 10.dp),
    horizontalArrangement = Arrangement.SpaceEvenly,
    verticalAlignment = Alignment.CenterVertically
  ) {
    Row(verticalAlignment = Alignment.CenterVertically) {
      Icon(
        imageVector = Icons.Default.Lock,
        contentDescription = "256-Bit SSL",
        tint = TerracottaPrimary,
        modifier = Modifier.size(16.dp)
      )
      Spacer(modifier = Modifier.width(4.dp))
      Text(
        text = "256-Bit SSL Encrypted",
        style = MaterialTheme.typography.labelSmall,
        fontWeight = FontWeight.Medium,
        color = TextPrimary
      )
    }

    Box(
      modifier = Modifier
        .width(1.dp)
        .height(14.dp)
        .background(SandBorder)
    )

    Row(verticalAlignment = Alignment.CenterVertically) {
      Icon(
        imageVector = Icons.Default.Shield,
        contentDescription = "Artisan Guarantee",
        tint = SageSecondary,
        modifier = Modifier.size(16.dp)
      )
      Spacer(modifier = Modifier.width(4.dp))
      Text(
        text = "Handmade Guarantee",
        style = MaterialTheme.typography.labelSmall,
        fontWeight = FontWeight.Medium,
        color = TextPrimary
      )
    }
  }
}

/**
 * Customer Review Photo Preview Thumbnail
 */
@Composable
fun ReviewPhotoThumbnail(
  photoKeyOrUri: String,
  onClick: () -> Unit,
  modifier: Modifier = Modifier
) {
  Box(
    modifier = modifier
      .size(72.dp)
      .clip(RoundedCornerShape(12.dp))
      .border(1.dp, SandBorder, RoundedCornerShape(12.dp))
      .clickable { onClick() },
    contentAlignment = Alignment.Center
  ) {
    when {
      photoKeyOrUri.contains("mug") -> {
        ProductIllustrationBox(themeKey = "pottery_mug", modifier = Modifier.fillMaxSize())
      }
      photoKeyOrUri.contains("journal") -> {
        ProductIllustrationBox(themeKey = "leather_journal", modifier = Modifier.fillMaxSize())
      }
      photoKeyOrUri.contains("candle") -> {
        ProductIllustrationBox(themeKey = "scented_candle", modifier = Modifier.fillMaxSize())
      }
      else -> {
        Box(
          modifier = Modifier
            .fillMaxSize()
            .background(SageContainer),
          contentAlignment = Alignment.Center
        ) {
          Text(text = "📸 Photo", style = MaterialTheme.typography.labelSmall, color = SageSecondary)
        }
      }
    }
  }
}
