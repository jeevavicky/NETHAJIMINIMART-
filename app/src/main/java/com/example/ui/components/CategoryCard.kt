package com.example.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddPhotoAlternate
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.data.model.SupermarketCategory

@Composable
fun CategoryCard(
  category: SupermarketCategory,
  onClick: () -> Unit,
  onEditImage: (() -> Unit)? = null,
  modifier: Modifier = Modifier
) {
  Card(
    shape = RoundedCornerShape(16.dp),
    colors = CardDefaults.cardColors(containerColor = Color.White),
    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp, pressedElevation = 6.dp),
    modifier = modifier
      .fillMaxWidth()
      .clip(RoundedCornerShape(16.dp))
      .clickable(onClick = onClick)
      .testTag("category_card_${category.id}")
  ) {
    Column(modifier = Modifier.fillMaxWidth()) {
      // Top visual collage / illustration / custom image box
      Box(
        modifier = Modifier
          .fillMaxWidth()
          .height(145.dp)
      ) {
        if (!category.customImageUri.isNullOrBlank()) {
          if (category.customImageUri.startsWith("theme://")) {
            val key = category.customImageUri.removePrefix("theme://")
            Box(
              modifier = Modifier
                .fillMaxSize()
                .background(Brush.verticalGradient(category.gradientColors)),
              contentAlignment = Alignment.Center
            ) {
              SupermarketProductIllustration(
                themeKey = key,
                modifier = Modifier
                  .fillMaxSize()
                  .padding(16.dp)
              )
            }
          } else {
            AsyncImage(
              model = category.customImageUri,
              contentDescription = category.title,
              contentScale = ContentScale.Crop,
              modifier = Modifier
                .fillMaxSize()
                .clip(RoundedCornerShape(topStart = 14.dp, topEnd = 14.dp))
            )
          }
        } else {
          CategoryCardIllustration(
            categoryId = category.id,
            gradientColors = category.gradientColors,
            modifier = Modifier.fillMaxSize()
          )
        }

        // Quick Image Add / Edit Camera Button in top right
        if (onEditImage != null) {
          Surface(
            shape = CircleShape,
            color = Color(0xCCFFFFFF),
            shadowElevation = 2.dp,
            modifier = Modifier
              .align(Alignment.TopEnd)
              .padding(6.dp)
              .size(28.dp)
              .clickable(onClick = onEditImage)
              .testTag("edit_category_image_${category.id}")
          ) {
            Box(contentAlignment = Alignment.Center, modifier = Modifier.fillMaxSize()) {
              Icon(
                imageVector = Icons.Default.CameraAlt,
                contentDescription = "Add/Change Category Image",
                tint = Color(0xFF0F172A),
                modifier = Modifier.size(15.dp)
              )
            }
          }
        }
      }

      // Bottom information section
      Column(
        modifier = Modifier
          .fillMaxWidth()
          .background(Color.White)
          .padding(horizontal = 12.dp, vertical = 12.dp)
      ) {
        Text(
          text = category.title,
          style = MaterialTheme.typography.titleMedium,
          fontWeight = FontWeight.Bold,
          color = Color(0xFF1E293B),
          fontSize = 15.sp,
          maxLines = 1,
          overflow = TextOverflow.Ellipsis
        )

        Spacer(modifier = Modifier.height(4.dp))

        Text(
          text = category.subtitles,
          style = MaterialTheme.typography.bodySmall,
          color = Color(0xFF64748B),
          fontSize = 11.5.sp,
          lineHeight = 15.sp,
          maxLines = 2,
          overflow = TextOverflow.Ellipsis
        )
      }
    }
  }
}
