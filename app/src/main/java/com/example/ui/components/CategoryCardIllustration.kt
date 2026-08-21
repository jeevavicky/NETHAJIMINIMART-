package com.example.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun CategoryCardIllustration(
  categoryId: String,
  gradientColors: List<Color>,
  modifier: Modifier = Modifier
) {
  Box(
    modifier = modifier
      .clip(RoundedCornerShape(topStart = 14.dp, topEnd = 14.dp))
      .background(Brush.verticalGradient(gradientColors)),
    contentAlignment = Alignment.Center
  ) {
    Canvas(
      modifier = Modifier
        .fillMaxSize()
        .padding(8.dp)
    ) {
      val w = size.width
      val h = size.height

      when (categoryId) {
        "Bakery" -> {
          // 1. Tall Bread Loaf (Modern sweet plus) in center-back
          drawRoundRect(
            color = Color(0xFFF8FAFC),
            topLeft = Offset(w * 0.35f, h * 0.12f),
            size = Size(w * 0.30f, h * 0.65f),
            cornerRadius = CornerRadius(12f, 12f)
          )
          // Bread ribbon & branding
          drawRoundRect(
            color = Color(0xFF0D9488),
            topLeft = Offset(w * 0.35f, h * 0.30f),
            size = Size(w * 0.30f, h * 0.16f),
            cornerRadius = CornerRadius(4f, 4f)
          )
          drawRoundRect(
            color = Color(0xFFF97316),
            topLeft = Offset(w * 0.37f, h * 0.48f),
            size = Size(w * 0.26f, h * 0.18f),
            cornerRadius = CornerRadius(4f, 4f)
          )

          // 2. Hershey's Chocolate Spread Jar (Left)
          drawRoundRect(
            color = Color(0xFF451A03),
            topLeft = Offset(w * 0.08f, h * 0.42f),
            size = Size(w * 0.26f, h * 0.48f),
            cornerRadius = CornerRadius(10f, 10f)
          )
          // Jar cap
          drawRoundRect(
            color = Color(0xFF78716C),
            topLeft = Offset(w * 0.10f, h * 0.35f),
            size = Size(w * 0.22f, h * 0.09f),
            cornerRadius = CornerRadius(6f, 6f)
          )
          // Jar label
          drawRoundRect(
            color = Color(0xFFE2E8F0),
            topLeft = Offset(w * 0.10f, h * 0.50f),
            size = Size(w * 0.22f, h * 0.25f),
            cornerRadius = CornerRadius(4f, 4f)
          )

          // 3. Sundrop Peanut Butter Jar (Right)
          drawRoundRect(
            color = Color(0xFFD97706),
            topLeft = Offset(w * 0.66f, h * 0.38f),
            size = Size(w * 0.26f, h * 0.52f),
            cornerRadius = CornerRadius(12f, 12f)
          )
          // Cap
          drawRoundRect(
            color = Color(0xFF92400E),
            topLeft = Offset(w * 0.68f, h * 0.32f),
            size = Size(w * 0.22f, h * 0.08f),
            cornerRadius = CornerRadius(6f, 6f)
          )
          // Yellow Sun label
          drawCircle(
            color = Color(0xFFFDE047),
            radius = w * 0.07f,
            center = Offset(w * 0.79f, h * 0.56f)
          )

          // 4. Amul Butter block & Cake in foreground bottom
          drawRoundRect(
            color = Color(0xFFFACC15),
            topLeft = Offset(w * 0.14f, h * 0.68f),
            size = Size(w * 0.32f, h * 0.24f),
            cornerRadius = CornerRadius(6f, 6f)
          )
          drawRoundRect(
            color = Color(0xFF3B82F6),
            topLeft = Offset(w * 0.16f, h * 0.74f),
            size = Size(w * 0.18f, h * 0.12f),
            cornerRadius = CornerRadius(3f, 3f)
          )

          // Cake box
          drawRoundRect(
            color = Color(0xFF713F12),
            topLeft = Offset(w * 0.44f, h * 0.70f),
            size = Size(w * 0.38f, h * 0.22f),
            cornerRadius = CornerRadius(6f, 6f)
          )
        }

        "Snacks" -> {
          // 1. Red Doritos Nacho Bag (Center-back)
          val doritosPath = Path().apply {
            moveTo(w * 0.42f, h * 0.10f)
            lineTo(w * 0.78f, h * 0.10f)
            lineTo(w * 0.82f, h * 0.65f)
            lineTo(w * 0.38f, h * 0.65f)
            close()
          }
          drawPath(doritosPath, color = Color(0xFFDC2626))
          // Triangle nacho chip
          val chipPath = Path().apply {
            moveTo(w * 0.58f, h * 0.32f)
            lineTo(w * 0.68f, h * 0.48f)
            lineTo(w * 0.48f, h * 0.48f)
            close()
          }
          drawPath(chipPath, color = Color(0xFFFBBF24))

          // 2. Yellow Bingo / Lays bag (Left)
          val bingoPath = Path().apply {
            moveTo(w * 0.10f, h * 0.22f)
            lineTo(w * 0.44f, h * 0.20f)
            lineTo(w * 0.46f, h * 0.75f)
            lineTo(w * 0.08f, h * 0.75f)
            close()
          }
          drawPath(bingoPath, color = Color(0xFFF59E0B))
          // Bingo red logo
          drawCircle(color = Color(0xFFEF4444), radius = w * 0.08f, center = Offset(w * 0.26f, h * 0.42f))

          // 3. Blue Lays Magic Masala (Right)
          val laysPath = Path().apply {
            moveTo(w * 0.60f, h * 0.24f)
            lineTo(w * 0.92f, h * 0.22f)
            lineTo(w * 0.94f, h * 0.78f)
            lineTo(w * 0.58f, h * 0.78f)
            close()
          }
          drawPath(laysPath, color = Color(0xFF2563EB))
          // Yellow Sun logo on Lays
          drawCircle(color = Color(0xFFFDE047), radius = w * 0.09f, center = Offset(w * 0.76f, h * 0.42f))
          drawCircle(color = Color(0xFFDC2626), radius = w * 0.06f, center = Offset(w * 0.76f, h * 0.42f))

          // 4. Haldiram's mixture pack & Act II Popcorn in foreground
          drawRoundRect(
            color = Color(0xFFB45309),
            topLeft = Offset(w * 0.32f, h * 0.45f),
            size = Size(w * 0.32f, h * 0.48f),
            cornerRadius = CornerRadius(8f, 8f)
          )
          drawRoundRect(
            color = Color(0xFF0284C7),
            topLeft = Offset(w * 0.25f, h * 0.60f),
            size = Size(w * 0.28f, h * 0.32f),
            cornerRadius = CornerRadius(6f, 6f)
          )
        }

        "Beverages" -> {
          // 1. Red Complan Health Drink Box (Center)
          drawRoundRect(
            color = Color(0xFFDC2626),
            topLeft = Offset(w * 0.28f, h * 0.12f),
            size = Size(w * 0.44f, h * 0.68f),
            cornerRadius = CornerRadius(10f, 10f)
          )
          // Complan white banner
          drawRoundRect(
            color = Color.White,
            topLeft = Offset(w * 0.32f, h * 0.20f),
            size = Size(w * 0.36f, h * 0.15f),
            cornerRadius = CornerRadius(4f, 4f)
          )

          // 2. BRU Coffee Jar / Chakra Gold Tea (Left)
          drawRoundRect(
            color = Color(0xFF78350F),
            topLeft = Offset(w * 0.08f, h * 0.42f),
            size = Size(w * 0.26f, h * 0.48f),
            cornerRadius = CornerRadius(10f, 10f)
          )
          // Cap
          drawRoundRect(
            color = Color(0xFFDC2626),
            topLeft = Offset(w * 0.10f, h * 0.35f),
            size = Size(w * 0.22f, h * 0.09f),
            cornerRadius = CornerRadius(6f, 6f)
          )
          // Green tea pouch foreground left
          drawRoundRect(
            color = Color(0xFF15803D),
            topLeft = Offset(w * 0.20f, h * 0.58f),
            size = Size(w * 0.25f, h * 0.34f),
            cornerRadius = CornerRadius(6f, 6f)
          )
          drawCircle(color = Color(0xFFFDE047), radius = w * 0.06f, center = Offset(w * 0.32f, h * 0.72f))

          // 3. Appy Fizz Bottle (Right)
          drawRoundRect(
            color = Color(0xFF1E293B),
            topLeft = Offset(w * 0.68f, h * 0.32f),
            size = Size(w * 0.24f, h * 0.60f),
            cornerRadius = CornerRadius(14f, 14f)
          )
          // Red cap
          drawRoundRect(
            color = Color(0xFFEF4444),
            topLeft = Offset(w * 0.73f, h * 0.25f),
            size = Size(w * 0.14f, h * 0.08f),
            cornerRadius = CornerRadius(4f, 4f)
          )
          // Appy text label
          drawRoundRect(
            color = Color(0xFFDC2626),
            topLeft = Offset(w * 0.72f, h * 0.52f),
            size = Size(w * 0.16f, h * 0.18f),
            cornerRadius = CornerRadius(3f, 3f)
          )
        }

        "Dairy Products" -> {
          // 1. Amul Gold Milk Pouch (Center Back)
          drawRoundRect(
            color = Color(0xFFFFFFFF),
            topLeft = Offset(w * 0.30f, h * 0.12f),
            size = Size(w * 0.38f, h * 0.56f),
            cornerRadius = CornerRadius(10f, 10f)
          )
          drawRoundRect(
            color = Color(0xFFDC2626),
            topLeft = Offset(w * 0.34f, h * 0.18f),
            size = Size(w * 0.30f, h * 0.14f),
            cornerRadius = CornerRadius(4f, 4f)
          )

          // 2. Heritage Fresh Daily Milk (Right)
          drawRoundRect(
            color = Color(0xFF16A34A),
            topLeft = Offset(w * 0.60f, h * 0.30f),
            size = Size(w * 0.32f, h * 0.52f),
            cornerRadius = CornerRadius(10f, 10f)
          )
          drawCircle(color = Color.White, radius = w * 0.06f, center = Offset(w * 0.76f, h * 0.45f))

          // 3. Akshayakalpa Organic Curd (Left)
          drawRoundRect(
            color = Color(0xFF0284C7),
            topLeft = Offset(w * 0.08f, h * 0.40f),
            size = Size(w * 0.36f, h * 0.48f),
            cornerRadius = CornerRadius(10f, 10f)
          )
          drawRoundRect(
            color = Color(0xFFF97316),
            topLeft = Offset(w * 0.12f, h * 0.62f),
            size = Size(w * 0.28f, h * 0.20f),
            cornerRadius = CornerRadius(6f, 6f)
          )

          // 4. Gowardhan Dahi Cup (Foreground Right)
          drawRoundRect(
            color = Color(0xFFFEF08A),
            topLeft = Offset(w * 0.52f, h * 0.56f),
            size = Size(w * 0.38f, h * 0.36f),
            cornerRadius = CornerRadius(8f, 8f)
          )
          drawRoundRect(
            color = Color(0xFF15803D),
            topLeft = Offset(w * 0.56f, h * 0.64f),
            size = Size(w * 0.30f, h * 0.16f),
            cornerRadius = CornerRadius(4f, 4f)
          )
        }

        "Baby Care" -> {
          // Cerelac Baby Cereal box
          drawRoundRect(
            color = Color(0xFFDC2626),
            topLeft = Offset(w * 0.22f, h * 0.15f),
            size = Size(w * 0.56f, h * 0.65f),
            cornerRadius = CornerRadius(10f, 10f)
          )
          drawRoundRect(
            color = Color.White,
            topLeft = Offset(w * 0.28f, h * 0.24f),
            size = Size(w * 0.44f, h * 0.22f),
            cornerRadius = CornerRadius(6f, 6f)
          )
          drawCircle(color = Color(0xFF3B82F6), radius = w * 0.07f, center = Offset(w * 0.50f, h * 0.62f))
          // Baby lotion bottle
          drawRoundRect(
            color = Color(0xFFF472B6),
            topLeft = Offset(w * 0.08f, h * 0.40f),
            size = Size(w * 0.24f, h * 0.50f),
            cornerRadius = CornerRadius(12f, 12f)
          )
        }

        "Breakfast & Cereals" -> {
          // Kellogg's Cornflakes box
          drawRoundRect(
            color = Color(0xFFDC2626),
            topLeft = Offset(w * 0.18f, h * 0.15f),
            size = Size(w * 0.64f, h * 0.70f),
            cornerRadius = CornerRadius(10f, 10f)
          )
          // White Kellogg's text bar
          drawRoundRect(
            color = Color.White,
            topLeft = Offset(w * 0.24f, h * 0.25f),
            size = Size(w * 0.52f, h * 0.20f),
            cornerRadius = CornerRadius(6f, 6f)
          )
          // Golden bowl
          drawCircle(color = Color(0xFFFDE047), radius = w * 0.14f, center = Offset(w * 0.50f, h * 0.64f))
        }

        "Pantry Staples" -> {
          // Atta flour sack
          drawRoundRect(
            color = Color(0xFFD97706),
            topLeft = Offset(w * 0.15f, h * 0.20f),
            size = Size(w * 0.42f, h * 0.68f),
            cornerRadius = CornerRadius(14f, 14f)
          )
          drawRoundRect(
            color = Color(0xFFDC2626),
            topLeft = Offset(w * 0.20f, h * 0.35f),
            size = Size(w * 0.32f, h * 0.25f),
            cornerRadius = CornerRadius(6f, 6f)
          )
          // Oil bottle
          drawRoundRect(
            color = Color(0xFFFACC15),
            topLeft = Offset(w * 0.58f, h * 0.25f),
            size = Size(w * 0.28f, h * 0.65f),
            cornerRadius = CornerRadius(12f, 12f)
          )
          drawRoundRect(
            color = Color(0xFFDC2626),
            topLeft = Offset(w * 0.64f, h * 0.18f),
            size = Size(w * 0.16f, h * 0.08f),
            cornerRadius = CornerRadius(4f, 4f)
          )
        }

        "Fresh Produce" -> {
          // Fresh Red Apple
          drawCircle(color = Color(0xFFDC2626), radius = w * 0.16f, center = Offset(w * 0.32f, h * 0.45f))
          // Green leaf
          drawOval(color = Color(0xFF16A34A), topLeft = Offset(w * 0.32f, h * 0.24f), size = Size(w * 0.10f, h * 0.08f))

          // Orange Carrot
          val carrotPath = Path().apply {
            moveTo(w * 0.55f, h * 0.32f)
            lineTo(w * 0.72f, h * 0.30f)
            lineTo(w * 0.85f, h * 0.78f)
            lineTo(w * 0.80f, h * 0.80f)
            close()
          }
          drawPath(carrotPath, color = Color(0xFFEA580C))

          // Green Broccoli / Cabbage in foreground
          drawCircle(color = Color(0xFF15803D), radius = w * 0.16f, center = Offset(w * 0.52f, h * 0.68f))
          drawCircle(color = Color(0xFF22C55E), radius = w * 0.11f, center = Offset(w * 0.46f, h * 0.64f))
          drawCircle(color = Color(0xFF16A34A), radius = w * 0.11f, center = Offset(w * 0.58f, h * 0.64f))
        }

        "Personal Care" -> {
          // Shampoo bottle
          drawRoundRect(
            color = Color(0xFF9333EA),
            topLeft = Offset(w * 0.20f, h * 0.18f),
            size = Size(w * 0.32f, h * 0.70f),
            cornerRadius = CornerRadius(14f, 14f)
          )
          drawRoundRect(
            color = Color(0xFFFDE047),
            topLeft = Offset(w * 0.26f, h * 0.10f),
            size = Size(w * 0.20f, h * 0.09f),
            cornerRadius = CornerRadius(5f, 5f)
          )
          // Soap / Body wash
          drawRoundRect(
            color = Color(0xFF38BDF8),
            topLeft = Offset(w * 0.54f, h * 0.38f),
            size = Size(w * 0.32f, h * 0.50f),
            cornerRadius = CornerRadius(12f, 12f)
          )
        }

        else -> {
          // Spices & Gourmet
          drawRoundRect(
            color = Color(0xFFD97706),
            topLeft = Offset(w * 0.20f, h * 0.25f),
            size = Size(w * 0.35f, h * 0.60f),
            cornerRadius = CornerRadius(8f, 8f)
          )
          drawCircle(color = Color(0xFFDC2626), radius = w * 0.08f, center = Offset(w * 0.37f, h * 0.52f))
          // Honey jar
          drawRoundRect(
            color = Color(0xFFF59E0B),
            topLeft = Offset(w * 0.58f, h * 0.35f),
            size = Size(w * 0.30f, h * 0.50f),
            cornerRadius = CornerRadius(10f, 10f)
          )
          drawRoundRect(
            color = Color(0xFF78350F),
            topLeft = Offset(w * 0.62f, h * 0.28f),
            size = Size(w * 0.22f, h * 0.08f),
            cornerRadius = CornerRadius(4f, 4f)
          )
        }
      }
    }
  }
}
