package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import coil.compose.AsyncImage
import kotlinx.coroutines.delay

data class SupermarketReel(
  val id: String,
  val title: String,
  val subtitle: String,
  val emoji: String,
  val offerText: String,
  val bgGradient: List<Color>,
  val productTitle: String,
  val productPrice: Double,
  val productOriginalPrice: Double,
  val category: String,
  val customImageUri: String? = null
)

data class ReelGradientPreset(
  val name: String,
  val colors: List<Color>
)

val reelGradientPresets = listOf(
  ReelGradientPreset("Forest Green", listOf(Color(0xFF0F3A22), Color(0xFF166534), Color(0xFF14532D))),
  ReelGradientPreset("Royal Crimson", listOf(Color(0xFF881337), Color(0xFFBE123C), Color(0xFFE11D48))),
  ReelGradientPreset("Golden Harvest", listOf(Color(0xFF78350F), Color(0xFFB45309), Color(0xFFD97706))),
  ReelGradientPreset("Midnight Indigo", listOf(Color(0xFF1E1B4B), Color(0xFF4338CA), Color(0xFF6366F1))),
  ReelGradientPreset("Emerald Mint", listOf(Color(0xFF064E3B), Color(0xFF047857), Color(0xFF10B981))),
  ReelGradientPreset("Sunset Orange", listOf(Color(0xFF9A3412), Color(0xFFEA580C), Color(0xFFF97316))),
  ReelGradientPreset("Deep Violet", listOf(Color(0xFF581C87), Color(0xFF7E22CE), Color(0xFFA855F7)))
)

val sampleSupermarketReels = listOf(
  SupermarketReel(
    id = "reel_1",
    title = "Fresh Farm Milk",
    subtitle = "Directly from local dairy farms every morning at 5 AM",
    emoji = "🥛",
    offerText = "FLAT 20% OFF",
    bgGradient = listOf(Color(0xFF0F3A22), Color(0xFF166534), Color(0xFF14532D)),
    productTitle = "Aavin Fresh Cow Milk (500ml)",
    productPrice = 28.0,
    productOriginalPrice = 35.0,
    category = "Dairy"
  ),
  SupermarketReel(
    id = "reel_2",
    title = "Crisp Apples & Berries",
    subtitle = "Sweet Shimla apples & fresh strawberries freshly unboxed",
    emoji = "🍎",
    offerText = "BUY 1 GET 1",
    bgGradient = listOf(Color(0xFF881337), Color(0xFFBE123C), Color(0xFFE11D48)),
    productTitle = "Shimla Royal Apple (1kg)",
    productPrice = 140.0,
    productOriginalPrice = 190.0,
    category = "Fruits"
  ),
  SupermarketReel(
    id = "reel_3",
    title = "Organic Pulses & Rice",
    subtitle = "Premium aged Sona Masoori & organic Toor Dal",
    emoji = "🌾",
    offerText = "MEGA SAVER",
    bgGradient = listOf(Color(0xFF78350F), Color(0xFFB45309), Color(0xFFD97706)),
    productTitle = "Premium Toor Dal (1kg)",
    productPrice = 165.0,
    productOriginalPrice = 195.0,
    category = "Grocery"
  ),
  SupermarketReel(
    id = "reel_4",
    title = "Snacks & Cold Drinks",
    subtitle = "Chilled juices, wafer crisps, and festive namkeen packs",
    emoji = "🍿",
    offerText = "WEEKEND SPECIAL",
    bgGradient = listOf(Color(0xFF1E1B4B), Color(0xFF4338CA), Color(0xFF6366F1)),
    productTitle = "Lay's Magic Masala Party Pack",
    productPrice = 45.0,
    productOriginalPrice = 50.0,
    category = "Snacks"
  ),
  SupermarketReel(
    id = "reel_5",
    title = "30-Min Fast Delivery",
    subtitle = "Lightning-fast dispatch by Nethaji express delivery team",
    emoji = "⚡",
    offerText = "FREE DELIVERY",
    bgGradient = listOf(Color(0xFF064E3B), Color(0xFF047857), Color(0xFF10B981)),
    productTitle = "Express Daily Essentials Basket",
    productPrice = 299.0,
    productOriginalPrice = 380.0,
    category = "Daily"
  )
)

/**
 * Animated Horizontal Reel Story Row with Pulsating Instagram Rainbow Border
 */
@Composable
fun SupermarketReelStoriesRow(
  reels: List<SupermarketReel> = sampleSupermarketReels,
  modifier: Modifier = Modifier,
  onReelClick: (SupermarketReel) -> Unit
) {
  val infiniteTransition = rememberInfiniteTransition(label = "reel_glow")
  val borderAngle by infiniteTransition.animateFloat(
    initialValue = 0f,
    targetValue = 360f,
    animationSpec = infiniteRepeatable(
      animation = tween(4000, easing = LinearEasing),
      repeatMode = RepeatMode.Restart
    ),
    label = "reel_border"
  )

  Column(modifier = modifier.fillMaxWidth().padding(vertical = 8.dp)) {
    Row(
      modifier = Modifier
        .fillMaxWidth()
        .padding(horizontal = 14.dp, vertical = 4.dp),
      horizontalArrangement = Arrangement.SpaceBetween,
      verticalAlignment = Alignment.CenterVertically
    ) {
      Row(verticalAlignment = Alignment.CenterVertically) {
        Text(
          text = "🎬 Store Reels & Daily Deals",
          style = MaterialTheme.typography.titleSmall,
          fontWeight = FontWeight.Bold,
          color = Color(0xFF0F172A),
          fontSize = 14.sp
        )
      }
      Text(
        text = "Tap to Watch",
        color = Color(0xFF16A34A),
        fontWeight = FontWeight.Bold,
        fontSize = 11.sp
      )
    }

    LazyRow(
      contentPadding = PaddingValues(horizontal = 12.dp),
      horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
      items(reels, key = { it.id }) { reel ->
        val instagramGradient = Brush.sweepGradient(
          listOf(
            Color(0xFFF59E0B),
            Color(0xFFEC4899),
            Color(0xFF8B5CF6),
            Color(0xFFF59E0B)
          )
        )

        Column(
          horizontalAlignment = Alignment.CenterHorizontally,
          modifier = Modifier
            .clickable { onReelClick(reel) }
            .padding(2.dp)
        ) {
          Box(
            modifier = Modifier
              .size(64.dp)
              .clip(CircleShape)
              .border(2.5.dp, instagramGradient, CircleShape)
              .padding(3.5.dp)
              .clip(CircleShape)
              .background(Brush.linearGradient(reel.bgGradient)),
            contentAlignment = Alignment.Center
          ) {
            if (!reel.customImageUri.isNullOrBlank()) {
              AsyncImage(
                model = reel.customImageUri,
                contentDescription = reel.title,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
              )
            } else {
              Text(text = reel.emoji, fontSize = 26.sp)
            }
          }

          Spacer(modifier = Modifier.height(4.dp))

          Text(
            text = reel.category,
            fontSize = 11.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF334155),
            maxLines = 1
          )
        }
      }
    }
  }
}

/**
 * Fullscreen Interactive Reel Viewer Dialog with Animated Progress, Hearts, and Add to Cart
 */
@Composable
fun FullscreenReelViewerModal(
  reel: SupermarketReel,
  onDismiss: () -> Unit,
  onAddToCart: (String) -> Unit
) {
  var isLiked by remember { mutableStateOf(false) }
  var heartScale by remember { mutableFloatStateOf(1f) }
  var progress by remember { mutableFloatStateOf(0f) }

  // Auto-progress animation
  LaunchedEffect(reel.id) {
    progress = 0f
    val totalTime = 6000L // 6 seconds per reel
    val interval = 50L
    val steps = totalTime / interval
    for (i in 1..steps) {
      delay(interval)
      progress = i.toFloat() / steps.toFloat()
    }
    onDismiss()
  }

  Dialog(
    onDismissRequest = onDismiss,
    properties = DialogProperties(usePlatformDefaultWidth = false)
  ) {
    Box(
      modifier = Modifier
        .fillMaxSize()
        .background(Brush.verticalGradient(reel.bgGradient))
    ) {
      // 1. Top Story Progress Bar & Close Button
      Column(
        modifier = Modifier
          .fillMaxWidth()
          .padding(top = 40.dp, start = 16.dp, end = 16.dp)
      ) {
        LinearProgressIndicator(
          progress = { progress },
          modifier = Modifier
            .fillMaxWidth()
            .height(3.dp)
            .clip(RoundedCornerShape(2.dp)),
          color = Color.White,
          trackColor = Color.White.copy(alpha = 0.3f)
        )

        Spacer(modifier = Modifier.height(12.dp))

        Row(
          modifier = Modifier.fillMaxWidth(),
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.SpaceBetween
        ) {
          Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
              modifier = Modifier
                .size(36.dp)
                .clip(CircleShape)
                .background(Color.White.copy(alpha = 0.2f)),
              contentAlignment = Alignment.Center
            ) {
              if (!reel.customImageUri.isNullOrBlank()) {
                AsyncImage(
                  model = reel.customImageUri,
                  contentDescription = null,
                  contentScale = ContentScale.Crop,
                  modifier = Modifier.fillMaxSize()
                )
              } else {
                Text(text = reel.emoji, fontSize = 20.sp)
              }
            }
            Spacer(modifier = Modifier.width(8.dp))
            Column {
              Text(
                text = "Nethaji Supermarket",
                color = Color.White,
                fontWeight = FontWeight.Bold,
                fontSize = 14.sp
              )
              Text(
                text = reel.offerText,
                color = Color(0xFFFBBF24),
                fontWeight = FontWeight.Black,
                fontSize = 11.sp
              )
            }
          }

          IconButton(onClick = onDismiss) {
            Icon(
              imageVector = Icons.Default.Close,
              contentDescription = "Close Reel",
              tint = Color.White
            )
          }
        }
      }

      // 2. Central Reel Visual Content
      Column(
        modifier = Modifier
          .align(Alignment.Center)
          .padding(horizontal = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
      ) {
        if (!reel.customImageUri.isNullOrBlank()) {
          Box(
            modifier = Modifier
              .size(160.dp)
              .clip(RoundedCornerShape(20.dp))
              .background(Color.White.copy(alpha = 0.15f))
              .padding(4.dp)
          ) {
            AsyncImage(
              model = reel.customImageUri,
              contentDescription = reel.title,
              contentScale = ContentScale.Crop,
              modifier = Modifier
                .fillMaxSize()
                .clip(RoundedCornerShape(16.dp))
            )
          }
          Spacer(modifier = Modifier.height(12.dp))
        } else {
          Text(
            text = reel.emoji,
            fontSize = 90.sp,
            modifier = Modifier.padding(bottom = 12.dp)
          )
        }

        Surface(
          shape = RoundedCornerShape(8.dp),
          color = Color(0xFFFBBF24)
        ) {
          Text(
            text = reel.offerText,
            color = Color(0xFF0F172A),
            fontWeight = FontWeight.Black,
            fontSize = 13.sp,
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
          )
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
          text = reel.title,
          color = Color.White,
          fontWeight = FontWeight.Black,
          fontSize = 26.sp,
          textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
          text = reel.subtitle,
          color = Color.White.copy(alpha = 0.9f),
          fontSize = 14.sp,
          textAlign = TextAlign.Center,
          lineHeight = 20.sp
        )
      }

      // 3. Right Side Actions (Heart, Share)
      Column(
        modifier = Modifier
          .align(Alignment.BottomEnd)
          .padding(bottom = 120.dp, end = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
      ) {
        IconButton(
          onClick = {
            isLiked = !isLiked
            heartScale = 1.4f
          }
        ) {
          Icon(
            imageVector = if (isLiked) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
            contentDescription = "Like Reel",
            tint = if (isLiked) Color(0xFFEF4444) else Color.White,
            modifier = Modifier
              .size(32.dp)
              .scale(
                animateFloatAsState(
                  targetValue = if (isLiked) 1.2f else 1f,
                  animationSpec = spring(),
                  label = "heart"
                ).value
              )
          )
        }

        IconButton(onClick = {}) {
          Icon(
            imageVector = Icons.Default.Share,
            contentDescription = "Share Reel",
            tint = Color.White,
            modifier = Modifier.size(28.dp)
          )
        }
      }

      // 4. Bottom Featured Product Card with Quick Add to Cart
      Surface(
        modifier = Modifier
          .align(Alignment.BottomCenter)
          .fillMaxWidth()
          .padding(horizontal = 16.dp, vertical = 24.dp),
        shape = RoundedCornerShape(16.dp),
        color = Color.White,
        shadowElevation = 8.dp
      ) {
        Row(
          modifier = Modifier
            .fillMaxWidth()
            .padding(14.dp),
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.SpaceBetween
        ) {
          Column(modifier = Modifier.weight(1f)) {
            Text(
              text = reel.productTitle,
              fontWeight = FontWeight.Bold,
              fontSize = 14.sp,
              color = Color(0xFF0F172A),
              maxLines = 1
            )
            Row(verticalAlignment = Alignment.CenterVertically) {
              Text(
                text = "₹${reel.productPrice.toInt()}",
                fontWeight = FontWeight.Black,
                fontSize = 16.sp,
                color = Color(0xFF15803D)
              )
              Spacer(modifier = Modifier.width(6.dp))
              Text(
                text = "₹${reel.productOriginalPrice.toInt()}",
                fontSize = 12.sp,
                color = Color(0xFF94A3B8)
              )
            }
          }

          Button(
            onClick = {
              onAddToCart(reel.productTitle)
              onDismiss()
            },
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFE11D48)),
            shape = RoundedCornerShape(8.dp)
          ) {
            Icon(
              imageVector = Icons.Default.ShoppingCart,
              contentDescription = "Add",
              modifier = Modifier.size(16.dp)
            )
            Spacer(modifier = Modifier.width(4.dp))
            Text(text = "+ ADD", fontWeight = FontWeight.Bold, fontSize = 12.sp)
          }
        }
      }
    }
  }
}
