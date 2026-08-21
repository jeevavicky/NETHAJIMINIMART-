package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.AddAPhoto
import androidx.compose.material.icons.filled.AddShoppingCart
import androidx.compose.material.icons.filled.CardGiftcard
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Handyman
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.RateReview
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.ThumbUp
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.example.data.local.entities.ProductEntity
import com.example.data.local.entities.ReviewEntity
import com.example.ui.ArtisanViewModel
import com.example.ui.components.ProductIllustrationBox
import com.example.ui.components.ReviewPhotoThumbnail
import com.example.ui.components.SecurityBadgeRow
import com.example.ui.components.StarRatingBar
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

import androidx.compose.ui.layout.ContentScale
import coil.compose.AsyncImage
import com.example.ui.components.ImagePickerBottomSheet

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProductDetailScreen(
  productId: Long,
  viewModel: ArtisanViewModel,
  onBack: () -> Unit,
  modifier: Modifier = Modifier
) {
  val products by viewModel.products.collectAsState()
  val product = products.find { it.id == productId }

  val productReviews by viewModel.repository.getReviewsForProduct(productId)
    .collectAsState(initial = emptyList())

  var quantity by remember { mutableIntStateOf(1) }
  var customGiftNote by remember { mutableStateOf("") }
  var customEngraving by remember { mutableStateOf("") }
  var showPersonalization by remember { mutableStateOf(false) }

  // Review Sheet State
  val isWritingReview by viewModel.isWritingReview.collectAsState()
  val reviewRating by viewModel.reviewRating.collectAsState()
  val reviewComment by viewModel.reviewComment.collectAsState()
  val reviewTag by viewModel.reviewTag.collectAsState()
  val attachedPhotos by viewModel.reviewImageAttachments.collectAsState()

  // Photo Zoom Dialog
  val activePhotoZoom by viewModel.activePhotoZoom.collectAsState()

  // Review filter
  var reviewFilter by remember { mutableStateOf("All") }

  if (product == null) {
    Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
      Text("Artisan item not found")
    }
    return
  }

  val filteredReviews = when (reviewFilter) {
    "With Photos" -> productReviews.filter { !it.imageUri.isNullOrBlank() }
    "5 Stars" -> productReviews.filter { it.rating == 5 }
    else -> productReviews
  }

  Scaffold(
    topBar = {
      TopAppBar(
        title = {
          Text(
            text = product.category,
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold
          )
        },
        navigationIcon = {
          IconButton(onClick = onBack, modifier = Modifier.testTag("back_button")) {
            Icon(
              imageVector = Icons.AutoMirrored.Filled.ArrowBack,
              contentDescription = "Back",
              tint = TextPrimary
            )
          }
        },
        colors = TopAppBarDefaults.topAppBarColors(containerColor = SandSurface)
      )
    },
    bottomBar = {
      // Sticky Add to Cart Bottom Bar
      Surface(
        modifier = Modifier
          .fillMaxWidth()
          .background(SandSurface),
        shadowElevation = 8.dp,
        color = SandSurface
      ) {
        Row(
          modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 12.dp),
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
          // Quantity Stepper
          Row(
            modifier = Modifier
              .clip(RoundedCornerShape(12.dp))
              .background(SandSurfaceVariant)
              .border(1.dp, SandBorder, RoundedCornerShape(12.dp))
              .padding(4.dp),
            verticalAlignment = Alignment.CenterVertically
          ) {
            IconButton(
              onClick = { if (quantity > 1) quantity-- },
              modifier = Modifier.size(32.dp)
            ) {
              Icon(Icons.Default.Remove, contentDescription = "Decrease", tint = TextPrimary)
            }
            Text(
              text = "$quantity",
              style = MaterialTheme.typography.titleMedium,
              fontWeight = FontWeight.Bold,
              modifier = Modifier.padding(horizontal = 8.dp)
            )
            IconButton(
              onClick = { if (quantity < product.stockQuantity) quantity++ },
              modifier = Modifier.size(32.dp)
            ) {
              Icon(Icons.Default.Add, contentDescription = "Increase", tint = TextPrimary)
            }
          }

          // Add to Cart Button
          Button(
            onClick = {
              viewModel.addToCart(
                productId = product.id,
                qty = quantity,
                note = customGiftNote,
                engraving = customEngraving
              )
            },
            modifier = Modifier
              .weight(1f)
              .height(48.dp)
              .testTag("add_to_cart_cta"),
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF00875A))
          ) {
            Icon(Icons.Default.AddShoppingCart, contentDescription = null, modifier = Modifier.size(18.dp))
            Spacer(modifier = Modifier.width(8.dp))
            val totalFormatted = if ((product.price * quantity) % 1.0 == 0.0) {
              "${(product.price * quantity).toInt()}"
            } else {
              String.format("%.2f", product.price * quantity)
            }
            Text(
              text = "Add to Cart • ₹$totalFormatted",
              fontWeight = FontWeight.Bold
            )
          }
        }
      }
    }
  ) { paddingValues ->
    LazyColumn(
      modifier = modifier
        .fillMaxSize()
        .background(MaterialTheme.colorScheme.background)
        .padding(paddingValues),
      contentPadding = androidx.compose.foundation.layout.PaddingValues(bottom = 32.dp)
    ) {
      // Large Product Illustration / Custom Image Card
      item {
        Card(
          modifier = Modifier
            .fillMaxWidth()
            .height(260.dp)
            .padding(16.dp),
          shape = RoundedCornerShape(20.dp),
          colors = CardDefaults.cardColors(containerColor = Color.White),
          elevation = CardDefaults.cardElevation(2.dp)
        ) {
          Box(modifier = Modifier.fillMaxSize()) {
            if (!product.customImageUri.isNullOrBlank()) {
              if (product.customImageUri.startsWith("theme://")) {
                val themeKey = product.customImageUri.removePrefix("theme://")
                com.example.ui.components.SupermarketProductIllustration(
                  themeKey = themeKey,
                  modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp)
                )
              } else {
                AsyncImage(
                  model = product.customImageUri,
                  contentDescription = product.title,
                  contentScale = ContentScale.Fit,
                  modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp)
                )
              }
            } else {
              com.example.ui.components.SupermarketProductIllustration(
                themeKey = product.imageThemeKey,
                modifier = Modifier
                  .fillMaxSize()
                  .padding(16.dp)
              )
            }

            // Top-Left: Veg Symbol
            com.example.ui.screens.VegSymbol(
              modifier = Modifier
                .align(Alignment.TopStart)
                .padding(14.dp)
            )
          }
        }
      }

      // Title & Price Section
      item {
        Column(modifier = Modifier.padding(horizontal = 16.dp)) {
          Text(
            text = product.title,
            style = MaterialTheme.typography.headlineLarge,
            fontWeight = FontWeight.Bold,
            color = TextPrimary
          )

          Spacer(modifier = Modifier.height(4.dp))

          Text(
            text = product.dimensions,
            color = Color(0xFF64748B),
            fontSize = 14.sp,
            fontWeight = FontWeight.Medium
          )

          Spacer(modifier = Modifier.height(8.dp))

          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
          ) {
            Row(verticalAlignment = Alignment.Bottom) {
              val priceFormatted = if (product.price % 1.0 == 0.0) {
                "${product.price.toInt()}"
              } else {
                String.format("%.2f", product.price)
              }
              Text(
                text = "₹$priceFormatted",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF00875A)
              )
              if (product.originalPrice != null) {
                Spacer(modifier = Modifier.width(8.dp))
                val origFormatted = if (product.originalPrice % 1.0 == 0.0) {
                  "${product.originalPrice.toInt()}"
                } else {
                  String.format("%.2f", product.originalPrice)
                }
                Text(
                  text = "₹$origFormatted",
                  style = MaterialTheme.typography.titleMedium,
                  color = TextMuted,
                  textDecoration = TextDecoration.LineThrough
                )
              }
            }

            Row(verticalAlignment = Alignment.CenterVertically) {
              StarRatingBar(rating = product.rating, starSize = 18.dp)
              Spacer(modifier = Modifier.width(4.dp))
              Text(
                text = "(${product.reviewCount} reviews)",
                style = MaterialTheme.typography.bodySmall,
                color = TextSecondary
              )
            }
          }

          Spacer(modifier = Modifier.height(12.dp))

          // Stock Status Indicator
          if (product.stockQuantity <= 3) {
            Surface(
              shape = RoundedCornerShape(8.dp),
              color = AmberContainer,
              border = androidx.compose.foundation.BorderStroke(1.dp, WarningAmber)
            ) {
              Row(
                modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                verticalAlignment = Alignment.CenterVertically
              ) {
                Icon(
                  imageVector = Icons.Default.LocalFireDepartment,
                  contentDescription = null,
                  tint = WarningAmber,
                  modifier = Modifier.size(16.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                  text = "Limited Small Batch: Only ${product.stockQuantity} units left in stock",
                  style = MaterialTheme.typography.labelSmall,
                  fontWeight = FontWeight.Bold,
                  color = AmberTertiary
                )
              }
            }
          } else {
            Row(verticalAlignment = Alignment.CenterVertically) {
              Icon(Icons.Default.CheckCircle, contentDescription = null, tint = SuccessGreen, modifier = Modifier.size(16.dp))
              Spacer(modifier = Modifier.width(6.dp))
              Text(
                text = "In Stock (${product.stockQuantity} units available from studio)",
                style = MaterialTheme.typography.labelSmall,
                color = SuccessGreen,
                fontWeight = FontWeight.Medium
              )
            }
          }

          Spacer(modifier = Modifier.height(16.dp))
        }
      }

      // Artisan Profile Card
      item {
        Card(
          modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 6.dp),
          shape = RoundedCornerShape(16.dp),
          colors = CardDefaults.cardColors(containerColor = SandSurfaceVariant)
        ) {
          Row(
            modifier = Modifier
              .fillMaxWidth()
              .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
          ) {
            Box(
              modifier = Modifier
                .size(48.dp)
                .clip(CircleShape)
                .background(SageContainer),
              contentAlignment = Alignment.Center
            ) {
              Text(
                text = product.artisanName.split(" ").mapNotNull { it.firstOrNull() }.take(2).joinToString(""),
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = SageSecondary
              )
            }

            Spacer(modifier = Modifier.width(12.dp))

            Column(modifier = Modifier.weight(1f)) {
              Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                  text = product.artisanName,
                  style = MaterialTheme.typography.titleMedium,
                  fontWeight = FontWeight.Bold,
                  color = TextPrimary
                )
                Spacer(modifier = Modifier.width(4.dp))
                Icon(
                  imageVector = Icons.Default.Verified,
                  contentDescription = "Verified Maker",
                  tint = SageSecondary,
                  modifier = Modifier.size(16.dp)
                )
              }
              Spacer(modifier = Modifier.height(2.dp))
              Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                  imageVector = Icons.Default.LocationOn,
                  contentDescription = "Location",
                  tint = TextMuted,
                  modifier = Modifier.size(12.dp)
                )
                Spacer(modifier = Modifier.width(2.dp))
                Text(
                  text = product.artisanLocation,
                  style = MaterialTheme.typography.bodySmall,
                  color = TextSecondary
                )
              }
            }

            Surface(
              shape = RoundedCornerShape(8.dp),
              color = SageContainer
            ) {
              Text(
                text = "Master Artisan",
                style = MaterialTheme.typography.labelSmall,
                color = SageSecondary,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
              )
            }
          }
        }
      }

      // Specifications & Crafting Details
      item {
        Card(
          modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 6.dp),
          shape = RoundedCornerShape(16.dp),
          colors = CardDefaults.cardColors(containerColor = SandSurface)
        ) {
          Column(modifier = Modifier.padding(16.dp)) {
            Text(
              text = "Craft Story & Process",
              style = MaterialTheme.typography.titleMedium,
              fontWeight = FontWeight.Bold,
              color = TextPrimary
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
              text = product.description,
              style = MaterialTheme.typography.bodyMedium,
              color = TextSecondary,
              lineHeight = 22.sp
            )

            Spacer(modifier = Modifier.height(14.dp))

            // Specs grid
            Row(modifier = Modifier.fillMaxWidth()) {
              Column(modifier = Modifier.weight(1f)) {
                Text(text = "Materials", style = MaterialTheme.typography.labelSmall, color = TextMuted)
                Text(text = product.materials, style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.SemiBold, color = TextPrimary)
              }
              Column(modifier = Modifier.weight(1f)) {
                Text(text = "Dimensions", style = MaterialTheme.typography.labelSmall, color = TextMuted)
                Text(text = product.dimensions, style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.SemiBold, color = TextPrimary)
              }
            }

            Spacer(modifier = Modifier.height(10.dp))

            Row(modifier = Modifier.fillMaxWidth()) {
              Column(modifier = Modifier.weight(1f)) {
                Text(text = "Technique", style = MaterialTheme.typography.labelSmall, color = TextMuted)
                Text(text = product.craftTechnique, style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.SemiBold, color = TextPrimary)
              }
              Column(modifier = Modifier.weight(1f)) {
                Text(text = "Studio Craft Time", style = MaterialTheme.typography.labelSmall, color = TextMuted)
                Text(text = "${product.craftingTimeDays} days (${product.leadTimeDesc})", style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.SemiBold, color = TextPrimary)
              }
            }
          }
        }
      }

      // Security Badges
      item {
        SecurityBadgeRow(modifier = Modifier.padding(horizontal = 16.dp, vertical = 6.dp))
      }

      // Custom Personalization & Gift Option
      item {
        Card(
          modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 6.dp),
          shape = RoundedCornerShape(16.dp),
          colors = CardDefaults.cardColors(containerColor = SandSurface)
        ) {
          Column(modifier = Modifier.padding(16.dp)) {
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.SpaceBetween,
              verticalAlignment = Alignment.CenterVertically
            ) {
              Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.CardGiftcard, contentDescription = null, tint = TerracottaPrimary)
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                  text = "Free Gift Wrapping & Engraving",
                  style = MaterialTheme.typography.titleSmall,
                  fontWeight = FontWeight.Bold,
                  color = TextPrimary
                )
              }
              Button(
                onClick = { showPersonalization = !showPersonalization },
                colors = ButtonDefaults.buttonColors(containerColor = TerracottaContainer, contentColor = TerracottaDark),
                shape = RoundedCornerShape(8.dp)
              ) {
                Text(if (showPersonalization) "Hide" else "Add Note", fontSize = 12.sp)
              }
            }

            if (showPersonalization) {
              Spacer(modifier = Modifier.height(12.dp))
              OutlinedTextField(
                value = customGiftNote,
                onValueChange = { customGiftNote = it },
                label = { Text("Handwritten Gift Note (Included in box)") },
                modifier = Modifier.fillMaxWidth(),
                placeholder = { Text("e.g. Happy Housewarming, Maya!") },
                shape = RoundedCornerShape(10.dp)
              )
              Spacer(modifier = Modifier.height(8.dp))
              OutlinedTextField(
                value = customEngraving,
                onValueChange = { customEngraving = it },
                label = { Text("Custom Wood/Leather Initials Engraving") },
                modifier = Modifier.fillMaxWidth(),
                placeholder = { Text("e.g. KV • 2026") },
                shape = RoundedCornerShape(10.dp)
              )
            }
          }
        }
      }

      // REVIEWS SECTION HEADER
      item {
        Column(
          modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 12.dp)
        ) {
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
          ) {
            Column {
              Text(
                text = "Artisan Reviews & Photos",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                color = TextPrimary
              )
              Row(verticalAlignment = Alignment.CenterVertically) {
                StarRatingBar(rating = product.rating, starSize = 16.dp)
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                  text = "${product.rating} / 5.0 (${productReviews.size} customer reviews)",
                  style = MaterialTheme.typography.bodySmall,
                  color = TextSecondary
                )
              }
            }

            Button(
              onClick = { viewModel.isWritingReview.value = true },
              shape = RoundedCornerShape(10.dp),
              colors = ButtonDefaults.buttonColors(containerColor = SageSecondary),
              modifier = Modifier.testTag("write_review_btn")
            ) {
              Icon(Icons.Default.RateReview, contentDescription = null, modifier = Modifier.size(16.dp))
              Spacer(modifier = Modifier.width(4.dp))
              Text("Review", fontSize = 12.sp, fontWeight = FontWeight.Bold)
            }
          }

          Spacer(modifier = Modifier.height(10.dp))

          // Filter Chips for reviews
          Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            listOf("All", "With Photos", "5 Stars").forEach { f ->
              FilterChip(
                selected = reviewFilter == f,
                onClick = { reviewFilter = f },
                label = { Text(f, style = MaterialTheme.typography.labelSmall) },
                colors = FilterChipDefaults.filterChipColors(
                  selectedContainerColor = TerracottaPrimary,
                  selectedLabelColor = Color.White
                )
              )
            }
          }
        }
      }

      // REVIEW LIST ITEMS
      if (filteredReviews.isEmpty()) {
        item {
          Box(
            modifier = Modifier
              .fillMaxWidth()
              .padding(24.dp),
            contentAlignment = Alignment.Center
          ) {
            Text("No reviews yet in this filter. Be the first to share your thoughts!", color = TextSecondary)
          }
        }
      } else {
        items(filteredReviews, key = { it.id }) { review ->
          ReviewItemCard(
            review = review,
            onPhotoClick = { photoKey -> viewModel.activePhotoZoom.value = photoKey },
            onUpvote = { viewModel.upvoteReview(review.id) }
          )
        }
      }
    }
  }

  // WRITE A REVIEW BOTTOM SHEET MODAL
  if (isWritingReview) {
    ModalBottomSheet(
      onDismissRequest = { viewModel.isWritingReview.value = false },
      containerColor = SandSurface,
      shape = RoundedCornerShape(topStart = 20.dp, topEnd = 20.dp)
    ) {
      Column(
        modifier = Modifier
          .fillMaxWidth()
          .padding(horizontal = 20.dp, vertical = 8.dp)
          .padding(bottom = 32.dp)
          .verticalScroll(rememberScrollState())
      ) {
        Text(
          text = "Write a Review & Upload Photos",
          style = MaterialTheme.typography.titleLarge,
          fontWeight = FontWeight.Bold,
          color = TextPrimary
        )
        Text(
          text = "Share your experience with ${product.title} crafted by ${product.artisanName}",
          style = MaterialTheme.typography.bodySmall,
          color = TextSecondary
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Interactive Star Rating
        Text("Your Rating", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.SemiBold)
        Spacer(modifier = Modifier.height(6.dp))
        StarRatingBar(
          rating = reviewRating.toFloat(),
          starSize = 32.dp,
          interactive = true,
          onRatingChanged = { viewModel.reviewRating.value = it }
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Craft Quality Tag Selector
        Text("Craft Quality Highlights", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.SemiBold)
        Spacer(modifier = Modifier.height(6.dp))
        val craftTags = listOf(
          "Exceptional Craftsmanship",
          "Heirloom Quality",
          "Gift Packaging",
          "Authentic Scent",
          "High Durability",
          "Exquisite Glaze"
        )
        Row(
          modifier = Modifier
            .fillMaxWidth()
            .horizontalScroll(rememberScrollState()),
          horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
          craftTags.forEach { tag ->
            FilterChip(
              selected = reviewTag == tag,
              onClick = { viewModel.reviewTag.value = tag },
              label = { Text(tag, fontSize = 12.sp) },
              colors = FilterChipDefaults.filterChipColors(
                selectedContainerColor = SageSecondary,
                selectedLabelColor = Color.White
              )
            )
          }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Review Text
        OutlinedTextField(
          value = reviewComment,
          onValueChange = { viewModel.reviewComment.value = it },
          label = { Text("What did you love about this handmade piece?") },
          placeholder = { Text("Tell other supporters about the texture, finish, packaging, and craftsmanship...") },
          modifier = Modifier
            .fillMaxWidth()
            .height(110.dp)
            .testTag("review_comment_input"),
          shape = RoundedCornerShape(12.dp),
          colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = TerracottaPrimary)
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Photo Upload Section
        Text("Upload Customer Photos", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.SemiBold)
        Spacer(modifier = Modifier.height(8.dp))

        Row(
          modifier = Modifier
            .fillMaxWidth()
            .horizontalScroll(rememberScrollState()),
          horizontalArrangement = Arrangement.spacedBy(8.dp),
          verticalAlignment = Alignment.CenterVertically
        ) {
          // Add photo button
          Surface(
            modifier = Modifier
              .size(72.dp)
              .clip(RoundedCornerShape(12.dp))
              .border(1.dp, TerracottaPrimary, RoundedCornerShape(12.dp))
              .clickable {
                // Simulate attaching a photo based on item
                val sampleKey = when (product.imageThemeKey) {
                  "pottery_mug" -> "sample_mug_review_${attachedPhotos.size + 1}"
                  "leather_journal" -> "sample_journal_review_${attachedPhotos.size + 1}"
                  else -> "sample_candle_review_${attachedPhotos.size + 1}"
                }
                viewModel.addReviewPhoto(sampleKey)
              }
              .testTag("add_photo_button"),
            color = TerracottaContainer
          ) {
            Column(
              horizontalAlignment = Alignment.CenterHorizontally,
              verticalArrangement = Arrangement.Center
            ) {
              Icon(Icons.Default.AddAPhoto, contentDescription = "Add Photo", tint = TerracottaDark, modifier = Modifier.size(22.dp))
              Spacer(modifier = Modifier.height(2.dp))
              Text("Add Photo", style = MaterialTheme.typography.labelSmall, fontSize = 10.sp, color = TerracottaDark)
            }
          }

          // Attached Photos Thumbnails
          attachedPhotos.forEach { photoKey ->
            Box(modifier = Modifier.size(72.dp)) {
              ReviewPhotoThumbnail(photoKeyOrUri = photoKey, onClick = {})
              IconButton(
                onClick = { viewModel.removeReviewPhoto(photoKey) },
                modifier = Modifier
                  .align(Alignment.TopEnd)
                  .size(22.dp)
                  .background(Color.Black.copy(alpha = 0.6f), CircleShape)
              ) {
                Icon(Icons.Default.Close, contentDescription = "Remove", tint = Color.White, modifier = Modifier.size(14.dp))
              }
            }
          }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Submit Button
        Button(
          onClick = { viewModel.submitReview(product.id) },
          modifier = Modifier
            .fillMaxWidth()
            .height(50.dp)
            .testTag("submit_review_btn"),
          shape = RoundedCornerShape(12.dp),
          colors = ButtonDefaults.buttonColors(containerColor = TerracottaPrimary)
        ) {
          Text("Submit Verified Review", fontWeight = FontWeight.Bold)
        }
      }
    }
  }

  // PHOTO LIGHTBOX ZOOM DIALOG
  if (activePhotoZoom != null) {
    Dialog(onDismissRequest = { viewModel.activePhotoZoom.value = null }) {
      Card(
        modifier = Modifier
          .fillMaxWidth()
          .padding(16.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = SandSurface)
      ) {
        Column(
          modifier = Modifier.padding(16.dp),
          horizontalAlignment = Alignment.CenterHorizontally
        ) {
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
          ) {
            Text(
              text = "Customer Photo Preview 📸",
              style = MaterialTheme.typography.titleMedium,
              fontWeight = FontWeight.Bold
            )
            IconButton(onClick = { viewModel.activePhotoZoom.value = null }) {
              Icon(Icons.Default.Close, contentDescription = "Close")
            }
          }

          Spacer(modifier = Modifier.height(12.dp))

          ProductIllustrationBox(
            themeKey = if (activePhotoZoom!!.contains("mug")) "pottery_mug" else if (activePhotoZoom!!.contains("journal")) "leather_journal" else "scented_candle",
            modifier = Modifier
              .fillMaxWidth()
              .height(220.dp)
          )

          Spacer(modifier = Modifier.height(12.dp))

          Text(
            text = "Verified Buyer Photo Submission",
            style = MaterialTheme.typography.bodySmall,
            color = TextSecondary
          )
        }
      }
    }
  }
}

@Composable
fun ReviewItemCard(
  review: ReviewEntity,
  onPhotoClick: (String) -> Unit,
  onUpvote: () -> Unit,
  modifier: Modifier = Modifier
) {
  Card(
    modifier = modifier
      .fillMaxWidth()
      .padding(horizontal = 16.dp, vertical = 6.dp),
    shape = RoundedCornerShape(14.dp),
    colors = CardDefaults.cardColors(containerColor = SandSurface),
    elevation = CardDefaults.cardElevation(1.dp)
  ) {
    Column(modifier = Modifier.padding(14.dp)) {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
      ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
          Box(
            modifier = Modifier
              .size(32.dp)
              .clip(CircleShape)
              .background(TerracottaContainer),
            contentAlignment = Alignment.Center
          ) {
            Text(
              text = review.reviewerName.take(1),
              style = MaterialTheme.typography.titleSmall,
              color = TerracottaDark,
              fontWeight = FontWeight.Bold
            )
          }

          Spacer(modifier = Modifier.width(8.dp))

          Column {
            Row(verticalAlignment = Alignment.CenterVertically) {
              Text(
                text = review.reviewerName,
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold,
                color = TextPrimary
              )
              if (review.isVerifiedPurchase) {
                Spacer(modifier = Modifier.width(4.dp))
                Icon(
                  imageVector = Icons.Default.Verified,
                  contentDescription = "Verified Purchase",
                  tint = SuccessGreen,
                  modifier = Modifier.size(14.dp)
                )
              }
            }
            Text(
              text = review.dateFormatted,
              style = MaterialTheme.typography.labelSmall,
              color = TextMuted
            )
          }
        }

        StarRatingBar(rating = review.rating.toFloat(), starSize = 14.dp, showValue = false)
      }

      Spacer(modifier = Modifier.height(8.dp))

      // Craft tag badge
      Surface(
        shape = RoundedCornerShape(6.dp),
        color = SageContainer
      ) {
        Text(
          text = review.craftQualityTag,
          style = MaterialTheme.typography.labelSmall,
          color = SageSecondary,
          fontWeight = FontWeight.SemiBold,
          modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
        )
      }

      Spacer(modifier = Modifier.height(6.dp))

      // Comment
      Text(
        text = review.comment,
        style = MaterialTheme.typography.bodyMedium,
        color = TextPrimary,
        lineHeight = 20.sp
      )

      // Attached Photo if exists
      if (!review.imageUri.isNullOrBlank()) {
        Spacer(modifier = Modifier.height(8.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
          ReviewPhotoThumbnail(
            photoKeyOrUri = review.imageUri,
            onClick = { onPhotoClick(review.imageUri) }
          )
          Spacer(modifier = Modifier.width(8.dp))
          Text(
            text = "Tap to enlarge photo 🔍",
            style = MaterialTheme.typography.labelSmall,
            color = TextMuted
          )
        }
      }

      Spacer(modifier = Modifier.height(10.dp))

      // Helpful Button
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.End,
        verticalAlignment = Alignment.CenterVertically
      ) {
        Surface(
          shape = RoundedCornerShape(8.dp),
          color = SandSurfaceVariant,
          modifier = Modifier.clickable { onUpvote() }
        ) {
          Row(
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically
          ) {
            Icon(Icons.Default.ThumbUp, contentDescription = "Helpful", tint = TextSecondary, modifier = Modifier.size(14.dp))
            Spacer(modifier = Modifier.width(4.dp))
            Text(
              text = "Helpful (${review.helpfulVotes})",
              style = MaterialTheme.typography.labelSmall,
              color = TextSecondary
            )
          }
        }
      }
    }
  }
}
