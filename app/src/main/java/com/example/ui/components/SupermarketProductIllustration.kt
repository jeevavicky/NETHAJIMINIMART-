package com.example.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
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
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Fill
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.dp

@Composable
fun SupermarketProductIllustration(
  themeKey: String,
  modifier: Modifier = Modifier
) {
  Box(
    modifier = modifier
      .fillMaxSize()
      .background(Color.White),
    contentAlignment = Alignment.Center
  ) {
    Canvas(modifier = Modifier.fillMaxSize().padding(10.dp)) {
      val w = size.width
      val h = size.height
      val cx = w / 2f
      val cy = h / 2f

      when (themeKey) {
        "raw_green_banana" -> drawRawGreenBanana(cx, cy, w, h)
        "banana_yellaki" -> drawBananaYellaki(cx, cy, w, h)
        "red_onion" -> drawRedOnions(cx, cy, w, h)
        "banana_robusta" -> drawBananaRobusta(cx, cy, w, h)
        "fresh_tomato" -> drawFreshTomatoes(cx, cy, w, h)
        "sweet_lime" -> drawSweetLime(cx, cy, w, h)
        "fresh_paneer", "dairy" -> drawPaneerBlock(cx, cy, w, h)
        "milk_packet" -> drawMilkCarton(cx, cy, w, h)
        "bread_loaf", "pottery_mug" -> drawBreadLoaf(cx, cy, w, h)
        "potato_chips", "leather_journal" -> drawSnackPack(cx, cy, w, h)
        "atta_flour" -> drawAttaBag(cx, cy, w, h)
        "tea_leaf" -> drawTeaPack(cx, cy, w, h)
        "baby_cereal" -> drawBabyCereal(cx, cy, w, h)
        "corn_flakes" -> drawCornFlakes(cx, cy, w, h)
        "toor_dal" -> drawDalBowl(cx, cy, w, h)
        "spices" -> drawSpices(cx, cy, w, h)
        "personal_care" -> drawPersonalCare(cx, cy, w, h)
        else -> drawGenericProduce(cx, cy, w, h, themeKey)
      }
    }
  }
}

// 1. Raw Green Banana Bunch
private fun DrawScope.drawRawGreenBanana(cx: Float, cy: Float, w: Float, h: Float) {
  val stemColor = Color(0xFF4D7C0F)
  val bananaGreen = Color(0xFF84CC16)
  val bananaLightGreen = Color(0xFFA3E635)
  val darkTip = Color(0xFF3F6212)

  // Banana bunch crown / stem
  drawRoundRect(
    color = stemColor,
    topLeft = Offset(cx - w * 0.12f, cy - h * 0.38f),
    size = Size(w * 0.24f, h * 0.14f),
    cornerRadius = CornerRadius(8f, 8f)
  )

  // 4 Green Bananas in bunch
  val bananaOffsets = listOf(
    Pair(-0.25f, -0.05f),
    Pair(-0.10f, 0.02f),
    Pair(0.08f, 0.04f),
    Pair(0.24f, -0.03f)
  )

  bananaOffsets.forEachIndexed { i, (ox, oy) ->
    val path = Path().apply {
      moveTo(cx + ox * w * 0.5f, cy - h * 0.28f)
      cubicTo(
        cx + (ox - 0.12f) * w, cy + oy * h,
        cx + (ox - 0.08f) * w, cy + h * 0.32f,
        cx + ox * w * 0.8f, cy + h * 0.36f
      )
      cubicTo(
        cx + (ox + 0.12f) * w, cy + h * 0.28f,
        cx + (ox + 0.08f) * w, cy + oy * h,
        cx + (ox + 0.04f) * w, cy - h * 0.28f
      )
      close()
    }
    val color = if (i % 2 == 0) bananaGreen else bananaLightGreen
    drawPath(path, color = color)

    // Banana ridge line
    val ridge = Path().apply {
      moveTo(cx + (ox + 0.02f) * w, cy - h * 0.25f)
      cubicTo(
        cx + (ox - 0.03f) * w, cy + oy * h,
        cx + (ox - 0.02f) * w, cy + h * 0.28f,
        cx + ox * w * 0.78f, cy + h * 0.34f
      )
    }
    drawPath(ridge, color = darkTip.copy(alpha = 0.35f), style = Stroke(width = 3f, cap = StrokeCap.Round))

    // Tip
    drawCircle(darkTip, radius = 5f, center = Offset(cx + ox * w * 0.8f, cy + h * 0.36f))
  }
}

// 2. Banana Yellaki (Golden small bananas)
private fun DrawScope.drawBananaYellaki(cx: Float, cy: Float, w: Float, h: Float) {
  val stemColor = Color(0xFF78350F)
  val yellowMain = Color(0xFFFACC15)
  val yellowHighlight = Color(0xFFFEF08A)
  val tipColor = Color(0xFF854D0E)

  // Crown
  drawRoundRect(
    color = stemColor,
    topLeft = Offset(cx - w * 0.15f, cy - h * 0.35f),
    size = Size(w * 0.30f, h * 0.12f),
    cornerRadius = CornerRadius(6f, 6f)
  )

  // Small curved yellaki bananas
  val angles = listOf(-0.32f, -0.18f, -0.05f, 0.08f, 0.22f, 0.34f)
  angles.forEachIndexed { i, ox ->
    val path = Path().apply {
      moveTo(cx + ox * w * 0.4f, cy - h * 0.24f)
      cubicTo(
        cx + (ox - 0.14f) * w, cy - h * 0.02f,
        cx + (ox - 0.10f) * w, cy + h * 0.26f,
        cx + ox * w * 0.9f, cy + h * 0.32f
      )
      cubicTo(
        cx + (ox + 0.10f) * w, cy + h * 0.22f,
        cx + (ox + 0.06f) * w, cy - h * 0.02f,
        cx + (ox + 0.04f) * w, cy - h * 0.24f
      )
      close()
    }
    drawPath(path, color = if (i % 2 == 0) yellowMain else yellowHighlight)
    drawCircle(tipColor, radius = 4.5f, center = Offset(cx + ox * w * 0.9f, cy + h * 0.32f))
  }
}

// 3. Red Onions (Crisp red-purple onions)
private fun DrawScope.drawRedOnions(cx: Float, cy: Float, w: Float, h: Float) {
  val onionPurple = Color(0xFFBE185D)
  val onionPink = Color(0xFFF43F5E)
  val rootColor = Color(0xFFD97706)
  val tipColor = Color(0xFF15803D)

  // Back top onion
  drawOval(
    brush = Brush.radialGradient(
      listOf(onionPink, onionPurple, Color(0xFF881337)),
      center = Offset(cx, cy - h * 0.12f),
      radius = w * 0.28f
    ),
    topLeft = Offset(cx - w * 0.25f, cy - h * 0.35f),
    size = Size(w * 0.50f, h * 0.44f)
  )
  // Top sprout
  drawLine(tipColor, Offset(cx, cy - h * 0.35f), Offset(cx - 5f, cy - h * 0.44f), strokeWidth = 5f, cap = StrokeCap.Round)

  // Left bottom onion
  drawOval(
    brush = Brush.radialGradient(
      listOf(Color(0xFFFB7185), onionPurple, Color(0xFF4C0519)),
      center = Offset(cx - w * 0.20f, cy + h * 0.12f),
      radius = w * 0.30f
    ),
    topLeft = Offset(cx - w * 0.44f, cy - h * 0.08f),
    size = Size(w * 0.48f, h * 0.42f)
  )

  // Right bottom onion
  drawOval(
    brush = Brush.radialGradient(
      listOf(Color(0xFFFDA4AF), onionPurple, Color(0xFF4C0519)),
      center = Offset(cx + w * 0.18f, cy + h * 0.12f),
      radius = w * 0.30f
    ),
    topLeft = Offset(cx - w * 0.04f, cy - h * 0.08f),
    size = Size(w * 0.48f, h * 0.42f)
  )

  // Onion skin ridges and roots
  drawCircle(rootColor, radius = 5f, center = Offset(cx - w * 0.22f, cy + h * 0.30f))
  drawCircle(rootColor, radius = 5f, center = Offset(cx + w * 0.20f, cy + h * 0.30f))
}

// 4. Banana Robusta (Large plump yellow bananas)
private fun DrawScope.drawBananaRobusta(cx: Float, cy: Float, w: Float, h: Float) {
  val yellowRobusta = Color(0xFFEAB308)
  val yellowHighlight = Color(0xFFFDE047)
  val stem = Color(0xFF65A30D)
  val brownTip = Color(0xFF713F12)

  // Stem
  drawRoundRect(
    color = stem,
    topLeft = Offset(cx - w * 0.18f, cy - h * 0.32f),
    size = Size(w * 0.36f, h * 0.12f),
    cornerRadius = CornerRadius(6f, 6f)
  )

  val curves = listOf(-0.35f, -0.18f, 0.02f, 0.22f, 0.38f)
  curves.forEachIndexed { i, ox ->
    val path = Path().apply {
      moveTo(cx + ox * w * 0.45f, cy - h * 0.22f)
      cubicTo(
        cx + (ox - 0.16f) * w, cy + h * 0.05f,
        cx + (ox - 0.12f) * w, cy + h * 0.32f,
        cx + ox * w * 0.85f, cy + h * 0.36f
      )
      cubicTo(
        cx + (ox + 0.12f) * w, cy + h * 0.25f,
        cx + (ox + 0.08f) * w, cy + h * 0.02f,
        cx + (ox + 0.05f) * w, cy - h * 0.22f
      )
      close()
    }
    drawPath(path, color = if (i % 2 == 0) yellowRobusta else yellowHighlight)
    drawCircle(brownTip, radius = 5f, center = Offset(cx + ox * w * 0.85f, cy + h * 0.36f))
  }
}

// 5. Fresh Red Tomatoes
private fun DrawScope.drawFreshTomatoes(cx: Float, cy: Float, w: Float, h: Float) {
  val red1 = Color(0xFFEF4444)
  val red2 = Color(0xFFDC2626)
  val redDark = Color(0xFF991B1B)
  val stemGreen = Color(0xFF16A34A)

  // Left tomato
  drawOval(
    brush = Brush.radialGradient(
      listOf(Color(0xFFFCA5A5), red1, redDark),
      center = Offset(cx - w * 0.20f, cy + h * 0.12f),
      radius = w * 0.30f
    ),
    topLeft = Offset(cx - w * 0.44f, cy - h * 0.06f),
    size = Size(w * 0.48f, h * 0.42f)
  )

  // Right tomato
  drawOval(
    brush = Brush.radialGradient(
      listOf(Color(0xFFFECACA), red1, redDark),
      center = Offset(cx + w * 0.18f, cy + h * 0.10f),
      radius = w * 0.32f
    ),
    topLeft = Offset(cx - w * 0.06f, cy - h * 0.08f),
    size = Size(w * 0.50f, h * 0.44f)
  )

  // Top Cut Half / Center tomato
  drawOval(
    brush = Brush.radialGradient(
      listOf(Color(0xFFFED7AA), Color(0xFFF87171), red2),
      center = Offset(cx, cy - h * 0.10f),
      radius = w * 0.28f
    ),
    topLeft = Offset(cx - w * 0.26f, cy - h * 0.34f),
    size = Size(w * 0.52f, h * 0.42f)
  )

  // Green calyx leaves on top
  for (i in 0..4) {
    val leafPath = Path().apply {
      moveTo(cx, cy - h * 0.34f)
      val angle = (i * 72 - 90) * (Math.PI / 180.0)
      lineTo(
        cx + (Math.cos(angle) * w * 0.14f).toFloat(),
        (cy - h * 0.34f + (Math.sin(angle) * h * 0.10f)).toFloat()
      )
      lineTo(cx + 4f, cy - h * 0.34f + 4f)
      close()
    }
    drawPath(leafPath, color = stemGreen)
  }
}

// 6. Sweet Lime / Mosambi
private fun DrawScope.drawSweetLime(cx: Float, cy: Float, w: Float, h: Float) {
  val limeGreen = Color(0xFF84CC16)
  val limeYellow = Color(0xFFFACC15)
  val pulpOrange = Color(0xFFFDBA74)
  val pulpWhite = Color(0xFFFFFBEB)

  // Top Lime
  drawOval(
    brush = Brush.radialGradient(
      listOf(Color(0xFFBEF264), limeGreen, Color(0xFF4D7C0F)),
      center = Offset(cx - w * 0.08f, cy - h * 0.16f),
      radius = w * 0.26f
    ),
    topLeft = Offset(cx - w * 0.28f, cy - h * 0.36f),
    size = Size(w * 0.42f, h * 0.38f)
  )

  // Bottom Left Lime
  drawOval(
    brush = Brush.radialGradient(
      listOf(Color(0xFFEAB308), limeGreen, Color(0xFF3F6212)),
      center = Offset(cx - w * 0.26f, cy + h * 0.14f),
      radius = w * 0.28f
    ),
    topLeft = Offset(cx - w * 0.44f, cy - h * 0.04f),
    size = Size(w * 0.44f, h * 0.40f)
  )

  // Cut Slice on Right
  drawCircle(
    color = Color(0xFF65A30D),
    radius = w * 0.22f,
    center = Offset(cx + w * 0.20f, cy + h * 0.12f)
  )
  drawCircle(
    color = pulpWhite,
    radius = w * 0.19f,
    center = Offset(cx + w * 0.20f, cy + h * 0.12f)
  )
  drawCircle(
    brush = Brush.radialGradient(
      listOf(Color(0xFFFEF08A), pulpOrange),
      center = Offset(cx + w * 0.20f, cy + h * 0.12f),
      radius = w * 0.17f
    ),
    radius = w * 0.17f,
    center = Offset(cx + w * 0.20f, cy + h * 0.12f)
  )
}

// 7. Fresh Paneer Block & Cubes
private fun DrawScope.drawPaneerBlock(cx: Float, cy: Float, w: Float, h: Float) {
  // Main paneer block
  drawRoundRect(
    color = Color(0xFFFFFBEB),
    topLeft = Offset(cx - w * 0.32f, cy - h * 0.22f),
    size = Size(w * 0.44f, h * 0.38f),
    cornerRadius = CornerRadius(8f, 8f)
  )
  drawRoundRect(
    color = Color(0xFFE2E8F0),
    topLeft = Offset(cx - w * 0.32f, cy - h * 0.22f),
    size = Size(w * 0.44f, h * 0.38f),
    cornerRadius = CornerRadius(8f, 8f),
    style = Stroke(width = 2f)
  )

  // Cut cubes
  val cubePositions = listOf(
    Offset(cx + w * 0.16f, cy - h * 0.15f),
    Offset(cx + w * 0.22f, cy + h * 0.08f),
    Offset(cx + w * 0.08f, cy + h * 0.20f)
  )
  cubePositions.forEach { pos ->
    drawRoundRect(
      color = Color(0xFFFEF9C3),
      topLeft = pos,
      size = Size(w * 0.16f, h * 0.14f),
      cornerRadius = CornerRadius(4f, 4f)
    )
    drawRoundRect(
      color = Color(0xFFCBD5E1),
      topLeft = pos,
      size = Size(w * 0.16f, h * 0.14f),
      cornerRadius = CornerRadius(4f, 4f),
      style = Stroke(width = 1.5f)
    )
  }
}

// 8. Milk Carton / Packet
private fun DrawScope.drawMilkCarton(cx: Float, cy: Float, w: Float, h: Float) {
  drawRoundRect(
    color = Color(0xFF38BDF8),
    topLeft = Offset(cx - w * 0.24f, cy - h * 0.28f),
    size = Size(w * 0.48f, h * 0.58f),
    cornerRadius = CornerRadius(10f, 10f)
  )
  drawRoundRect(
    color = Color.White,
    topLeft = Offset(cx - w * 0.20f, cy - h * 0.10f),
    size = Size(w * 0.40f, h * 0.28f),
    cornerRadius = CornerRadius(6f, 6f)
  )
  drawCircle(Color(0xFF0284C7), radius = w * 0.08f, center = Offset(cx, cy + h * 0.04f))
}

// 9. Sliced Bread Loaf
private fun DrawScope.drawBreadLoaf(cx: Float, cy: Float, w: Float, h: Float) {
  drawRoundRect(
    color = Color(0xFFB45309),
    topLeft = Offset(cx - w * 0.35f, cy - h * 0.22f),
    size = Size(w * 0.70f, h * 0.42f),
    cornerRadius = CornerRadius(16f, 16f)
  )
  drawRoundRect(
    color = Color(0xFFFEF3C7),
    topLeft = Offset(cx - w * 0.32f, cy - h * 0.18f),
    size = Size(w * 0.32f, h * 0.34f),
    cornerRadius = CornerRadius(12f, 12f)
  )
  // Slices
  drawLine(Color(0xFF92400E), Offset(cx - w * 0.05f, cy - h * 0.20f), Offset(cx - w * 0.05f, cy + h * 0.18f), strokeWidth = 3f)
  drawLine(Color(0xFF92400E), Offset(cx + w * 0.12f, cy - h * 0.20f), Offset(cx + w * 0.12f, cy + h * 0.18f), strokeWidth = 3f)
}

// 10. Snack Chips Pack
private fun DrawScope.drawSnackPack(cx: Float, cy: Float, w: Float, h: Float) {
  drawRoundRect(
    color = Color(0xFFDC2626),
    topLeft = Offset(cx - w * 0.28f, cy - h * 0.30f),
    size = Size(w * 0.56f, h * 0.60f),
    cornerRadius = CornerRadius(8f, 8f)
  )
  drawRoundRect(
    color = Color(0xFFFDE047),
    topLeft = Offset(cx - w * 0.22f, cy - h * 0.12f),
    size = Size(w * 0.44f, h * 0.24f),
    cornerRadius = CornerRadius(6f, 6f)
  )
  // Nacho / Chip Triangle
  val chipPath = Path().apply {
    moveTo(cx, cy - h * 0.06f)
    lineTo(cx + w * 0.12f, cy + h * 0.06f)
    lineTo(cx - w * 0.12f, cy + h * 0.06f)
    close()
  }
  drawPath(chipPath, color = Color(0xFFF59E0B))
}

// 11. Atta Sack
private fun DrawScope.drawAttaBag(cx: Float, cy: Float, w: Float, h: Float) {
  drawRoundRect(
    color = Color(0xFFF59E0B),
    topLeft = Offset(cx - w * 0.30f, cy - h * 0.28f),
    size = Size(w * 0.60f, h * 0.56f),
    cornerRadius = CornerRadius(12f, 12f)
  )
  drawCircle(Color(0xFFFEF3C7), radius = w * 0.14f, center = Offset(cx, cy))
  drawCircle(Color(0xFFB45309), radius = w * 0.08f, center = Offset(cx, cy))
}

// 12. Tea Pack
private fun DrawScope.drawTeaPack(cx: Float, cy: Float, w: Float, h: Float) {
  drawRoundRect(
    color = Color(0xFF15803D),
    topLeft = Offset(cx - w * 0.26f, cy - h * 0.30f),
    size = Size(w * 0.52f, h * 0.60f),
    cornerRadius = CornerRadius(10f, 10f)
  )
  drawRoundRect(
    color = Color(0xFFFDE047),
    topLeft = Offset(cx - w * 0.20f, cy - h * 0.12f),
    size = Size(w * 0.40f, h * 0.24f),
    cornerRadius = CornerRadius(6f, 6f)
  )
  drawCircle(Color(0xFF166534), radius = w * 0.08f, center = Offset(cx, cy))
}

// 13. Baby Cereal
private fun DrawScope.drawBabyCereal(cx: Float, cy: Float, w: Float, h: Float) {
  drawRoundRect(
    color = Color(0xFF3B82F6),
    topLeft = Offset(cx - w * 0.28f, cy - h * 0.30f),
    size = Size(w * 0.56f, h * 0.60f),
    cornerRadius = CornerRadius(12f, 12f)
  )
  drawCircle(Color(0xFFFEF08A), radius = w * 0.14f, center = Offset(cx, cy))
}

// 14. Corn Flakes
private fun DrawScope.drawCornFlakes(cx: Float, cy: Float, w: Float, h: Float) {
  drawRoundRect(
    color = Color(0xFF16A34A),
    topLeft = Offset(cx - w * 0.28f, cy - h * 0.32f),
    size = Size(w * 0.56f, h * 0.62f),
    cornerRadius = CornerRadius(10f, 10f)
  )
  drawCircle(Color(0xFFFEF08A), radius = w * 0.15f, center = Offset(cx, cy))
}

// 15. Toor Dal Bowl
private fun DrawScope.drawDalBowl(cx: Float, cy: Float, w: Float, h: Float) {
  drawRoundRect(
    color = Color(0xFF0284C7),
    topLeft = Offset(cx - w * 0.28f, cy - h * 0.30f),
    size = Size(w * 0.56f, h * 0.60f),
    cornerRadius = CornerRadius(10f, 10f)
  )
  drawCircle(Color(0xFFFBBF24), radius = w * 0.14f, center = Offset(cx, cy))
}

// 16. Spices
private fun DrawScope.drawSpices(cx: Float, cy: Float, w: Float, h: Float) {
  drawRoundRect(
    color = Color(0xFF92400E),
    topLeft = Offset(cx - w * 0.26f, cy - h * 0.30f),
    size = Size(w * 0.52f, h * 0.58f),
    cornerRadius = CornerRadius(8f, 8f)
  )
  drawCircle(Color(0xFFFDE68A), radius = w * 0.14f, center = Offset(cx, cy))
}

// 17. Personal Care
private fun DrawScope.drawPersonalCare(cx: Float, cy: Float, w: Float, h: Float) {
  drawRoundRect(
    color = Color(0xFF06B6D4),
    topLeft = Offset(cx - w * 0.22f, cy - h * 0.26f),
    size = Size(w * 0.44f, h * 0.54f),
    cornerRadius = CornerRadius(14f, 14f)
  )
  drawRoundRect(
    color = Color(0xFF0E7490),
    topLeft = Offset(cx - w * 0.12f, cy - h * 0.36f),
    size = Size(w * 0.24f, h * 0.12f),
    cornerRadius = CornerRadius(4f, 4f)
  )
}

// Generic Produce
private fun DrawScope.drawGenericProduce(cx: Float, cy: Float, w: Float, h: Float, key: String) {
  drawOval(
    brush = Brush.radialGradient(
      listOf(Color(0xFF86EFAC), Color(0xFF16A34A), Color(0xFF14532D)),
      center = Offset(cx, cy),
      radius = w * 0.32f
    ),
    topLeft = Offset(cx - w * 0.30f, cy - h * 0.26f),
    size = Size(w * 0.60f, h * 0.52f)
  )
}
