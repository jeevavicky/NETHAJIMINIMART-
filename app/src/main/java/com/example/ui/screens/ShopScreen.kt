package com.example.ui.screens

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.animation.togetherWith
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.ElectricBolt
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableIntStateOf
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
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
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.AddPhotoAlternate
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.CreateNewFolder
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.PostAdd
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.data.local.entities.ProductEntity
import com.example.data.model.SupermarketCategory
import com.example.ui.AppTab
import com.example.ui.ArtisanViewModel
import com.example.ui.components.CategoryCard
import com.example.ui.components.FullscreenReelViewerModal
import com.example.ui.components.ImagePickerBottomSheet
import com.example.ui.components.SupermarketProductIllustration
import com.example.ui.components.SupermarketReel
import com.example.ui.components.SupermarketReelStoriesRow
import com.example.ui.theme.SandBorder
import com.example.ui.theme.SandSurface
import com.example.ui.theme.SandSurfaceVariant
import com.example.ui.theme.TextMuted
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary

import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.LocationOn

import android.content.Intent
import android.net.Uri
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.outlined.Inventory2
import androidx.compose.material.icons.outlined.ShoppingBag
import androidx.compose.ui.platform.LocalContext

private val HeaderGreen = Color(0xFF135E35)
private val GridBackgroundGreen = Color(0xFF3E7554)
private val CoralAccent = Color(0xFFE50914)
private val GroceryGreen = Color(0xFF00875A)
private val DiscountBlue = Color(0xFF0066FF)
private val WhatsAppGreen = Color(0xFF25D366)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ShopScreen(
  viewModel: ArtisanViewModel,
  onProductClick: (Long) -> Unit,
  onOpenDrawer: () -> Unit = {},
  modifier: Modifier = Modifier
) {
  val viewingCategory by viewModel.viewingCategory.collectAsState()
  val allCategories by viewModel.allSupermarketCategories.collectAsState()
  val products by viewModel.filteredProducts.collectAsState()
  val rawCartItems by viewModel.rawCartItems.collectAsState()
  val searchQuery by viewModel.searchQuery.collectAsState()
  val selectedSort by viewModel.selectedSort.collectAsState()
  val inStockOnly by viewModel.inStockOnly.collectAsState()
  val deliveryLocation by viewModel.deliveryLocation.collectAsState()
  val allOrders by viewModel.repository.allOrders.collectAsState(initial = emptyList())
  val storeReels by viewModel.storeReels.collectAsState()

  val totalCartQty = rawCartItems.sumOf { it.quantity }
  val cartWithProducts by viewModel.cartWithProducts.collectAsState()
  val cartTotalAmount = cartWithProducts.sumOf { it.product.price * it.cartItem.quantity }

  val focusManager = LocalFocusManager.current
  val context = LocalContext.current
  val scope = rememberCoroutineScope()

  var showFilterSheet by remember { mutableStateOf(false) }
  var isSpeedDialOpen by remember { mutableStateOf(false) }
  var showBuyAgainSheet by remember { mutableStateOf(false) }
  var showCallStoreDialog by remember { mutableStateOf(false) }
  var showWhatsAppDialog by remember { mutableStateOf(false) }
  var activeReel by remember { mutableStateOf<SupermarketReel?>(null) }

  // Quick Commerce Add-to-Cart Animation States
  var lastAddedToast by remember { mutableStateOf<String?>(null) }
  val cartScale = remember { Animatable(1f) }
  val cartRotation = remember { Animatable(0f) }
  val flyingBadgeAlpha = remember { Animatable(0f) }
  val flyingBadgeOffsetY = remember { Animatable(0f) }
  val flyingBadgeScale = remember { Animatable(0.5f) }
  var showFlyingBadge by remember { mutableStateOf(false) }

  fun triggerAddToCartAnimation(productTitle: String) {
    lastAddedToast = productTitle
    scope.launch {
      delay(2200)
      if (lastAddedToast == productTitle) {
        lastAddedToast = null
      }
    }
    // Flying +1 Particle
    scope.launch {
      showFlyingBadge = true
      flyingBadgeAlpha.snapTo(1f)
      flyingBadgeOffsetY.snapTo(260f)
      flyingBadgeScale.snapTo(1.2f)
      launch {
        flyingBadgeOffsetY.animateTo(-60f, tween(550, easing = FastOutSlowInEasing))
      }
      launch {
        flyingBadgeScale.animateTo(0.6f, tween(550))
      }
      launch {
        delay(250)
        flyingBadgeAlpha.animateTo(0f, tween(300))
      }
      delay(550)
      showFlyingBadge = false
    }
    // Cart Icon Bounce & Wiggle
    scope.launch {
      delay(180)
      launch {
        cartScale.animateTo(1.35f, spring(dampingRatio = Spring.DampingRatioMediumBouncy, stiffness = Spring.StiffnessMedium))
        cartScale.animateTo(1.0f, spring(dampingRatio = Spring.DampingRatioMediumBouncy))
      }
      launch {
        cartRotation.animateTo(-14f, tween(70))
        cartRotation.animateTo(14f, tween(80))
        cartRotation.animateTo(-8f, tween(60))
        cartRotation.animateTo(0f, tween(60))
      }
    }
  }

  val sheetState = rememberModalBottomSheetState()
  val buyAgainSheetState = rememberModalBottomSheetState()

  val isViewingCategoryList = viewingCategory != null || searchQuery.isNotBlank()

  Box(modifier = modifier.fillMaxSize()) {
    Column(modifier = Modifier.fillMaxSize()) {
      // 1. TOP APP BAR
      if (!isViewingCategoryList) {
        // HOME SCREEN: Green Top Bar
        Column(
          modifier = Modifier
            .fillMaxWidth()
            .background(HeaderGreen)
            .padding(top = 10.dp, bottom = 10.dp, start = 14.dp, end = 14.dp)
        ) {
          Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
          ) {
            IconButton(
              onClick = onOpenDrawer,
              modifier = Modifier.size(38.dp).testTag("home_hamburger_menu_btn")
            ) {
              Icon(
                imageVector = Icons.Default.Menu,
                contentDescription = "Side Navigation Menu",
                tint = Color.White
              )
            }

            Text(
              text = "Nethaji Supermarket",
              style = MaterialTheme.typography.titleLarge,
              fontWeight = FontWeight.Bold,
              color = Color.White,
              fontSize = 20.sp,
              modifier = Modifier
                .weight(1f)
                .padding(horizontal = 8.dp),
              maxLines = 1,
              overflow = TextOverflow.Ellipsis
            )

            IconButton(
              onClick = { viewModel.setTab(AppTab.CART) },
              modifier = Modifier
                .size(38.dp)
                .graphicsLayer {
                  scaleX = cartScale.value
                  scaleY = cartScale.value
                  rotationZ = cartRotation.value
                }
            ) {
              BadgedBox(
                badge = {
                  if (totalCartQty > 0) {
                    Badge(
                      containerColor = CoralAccent,
                      contentColor = Color.White
                    ) {
                      Text("$totalCartQty", fontSize = 10.sp, fontWeight = FontWeight.Bold)
                    }
                  }
                }
              ) {
                Icon(
                  imageVector = Icons.Filled.ShoppingCart,
                  contentDescription = "Cart",
                  tint = Color.White,
                  modifier = Modifier.size(24.dp)
                )
              }
            }
          }

          Spacer(modifier = Modifier.height(10.dp))

          // Search Bar with Red Search Button
          Surface(
            modifier = Modifier
              .fillMaxWidth()
              .height(46.dp),
            shape = RoundedCornerShape(10.dp),
            color = Color.White,
            shadowElevation = 2.dp
          ) {
            Row(
              modifier = Modifier
                .fillMaxSize()
                .padding(start = 12.dp),
              verticalAlignment = Alignment.CenterVertically
            ) {
              Box(
                modifier = Modifier.weight(1f),
                contentAlignment = Alignment.CenterStart
              ) {
                if (searchQuery.isEmpty()) {
                  Text(
                    text = "Search groceries, milk, fruits...",
                    color = Color(0xFF94A3B8),
                    fontSize = 14.sp
                  )
                }
                BasicTextField(
                  value = searchQuery,
                  onValueChange = { viewModel.searchQuery.value = it },
                  singleLine = true,
                  textStyle = TextStyle(
                    color = Color(0xFF0F172A),
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium
                  ),
                  modifier = Modifier
                    .fillMaxWidth()
                    .testTag("search_input"),
                  cursorBrush = SolidColor(HeaderGreen),
                  keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
                  keyboardActions = KeyboardActions(onSearch = { focusManager.clearFocus() })
                )
              }

              if (searchQuery.isNotEmpty()) {
                IconButton(
                  onClick = { viewModel.searchQuery.value = "" },
                  modifier = Modifier.size(36.dp)
                ) {
                  Icon(
                    imageVector = Icons.Default.Clear,
                    contentDescription = "Clear",
                    tint = Color(0xFF64748B),
                    modifier = Modifier.size(18.dp)
                  )
                }
              }

              // Red Search Action Button on the right
              Box(
                modifier = Modifier
                  .size(46.dp)
                  .background(CoralAccent)
                  .clickable { focusManager.clearFocus() }
                  .testTag("search_submit_btn"),
                contentAlignment = Alignment.Center
              ) {
                Icon(
                  imageVector = Icons.Default.Search,
                  contentDescription = "Search",
                  tint = Color.White,
                  modifier = Modifier.size(22.dp)
                )
              }
            }
          }

          Spacer(modifier = Modifier.height(8.dp))

          // Delivery Location Bar (matching screenshot)
          Row(
            modifier = Modifier
              .fillMaxWidth()
              .clip(RoundedCornerShape(6.dp))
              .background(Color.White.copy(alpha = 0.15f))
              .clickable { onOpenDrawer() }
              .padding(horizontal = 10.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically
          ) {
            Icon(
              imageVector = Icons.Filled.LocationOn,
              contentDescription = "Location",
              tint = Color.White,
              modifier = Modifier.size(14.dp)
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text(
              text = deliveryLocation,
              color = Color.White,
              fontSize = 12.sp,
              fontWeight = FontWeight.SemiBold,
              maxLines = 1,
              overflow = TextOverflow.Ellipsis,
              modifier = Modifier.weight(1f)
            )
            Icon(
              imageVector = Icons.Default.KeyboardArrowDown,
              contentDescription = "Change Location",
              tint = Color.White,
              modifier = Modifier.size(16.dp)
            )
          }
        }
      } else {
        // PRODUCT LISTING SCREEN: Clean White Top Bar with Back Arrow & Category Title
        Surface(
          modifier = Modifier.fillMaxWidth(),
          color = Color.White,
          shadowElevation = 2.dp
        ) {
          Row(
            modifier = Modifier
              .fillMaxWidth()
              .padding(horizontal = 8.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically
          ) {
            IconButton(
              onClick = { viewModel.closeCategory() },
              modifier = Modifier.testTag("category_back_button")
            ) {
              Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                contentDescription = "Back to Categories",
                tint = Color(0xFF0F172A)
              )
            }

            Column(modifier = Modifier.weight(1f)) {
              Text(
                text = viewingCategory ?: "Search: \"$searchQuery\"",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF0F172A),
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
              )
              Text(
                text = "${products.size} Products available",
                style = MaterialTheme.typography.bodySmall,
                color = Color(0xFF64748B),
                fontSize = 12.sp
              )
            }

            IconButton(
              onClick = { viewModel.setTab(AppTab.CART) },
              modifier = Modifier
                .size(38.dp)
                .graphicsLayer {
                  scaleX = cartScale.value
                  scaleY = cartScale.value
                  rotationZ = cartRotation.value
                }
            ) {
              BadgedBox(
                badge = {
                  if (totalCartQty > 0) {
                    Badge(containerColor = GroceryGreen, contentColor = Color.White) {
                      Text("$totalCartQty", fontSize = 10.sp, fontWeight = FontWeight.Bold)
                    }
                  }
                }
              ) {
                Icon(
                  imageVector = Icons.Filled.ShoppingCart,
                  contentDescription = "Cart",
                  tint = Color(0xFF0F172A),
                  modifier = Modifier.size(24.dp)
                )
              }
            }
          }
        }
      }

      // 2. MAIN BODY
      if (!isViewingCategoryList) {
        // HOME SCREEN: Show Reel Stories Row & Categories Grid
        Column(
          modifier = Modifier
            .fillMaxSize()
            .background(GridBackgroundGreen)
        ) {
          // Instagram-style Supermarket Reels Stories Bar
          SupermarketReelStoriesRow(
            reels = storeReels,
            onReelClick = { activeReel = it }
          )

          LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            contentPadding = PaddingValues(start = 12.dp, end = 12.dp, top = 4.dp, bottom = 90.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.fillMaxSize()
          ) {
            items(allCategories, key = { it.id }) { category ->
              CategoryCard(
                category = category,
                onClick = { viewModel.openCategory(category.id) }
              )
            }
          }
        }
      } else {
        // PRODUCT LISTING: Matching user screenshot (Clean white background, 2-column grid, veg symbol, + button, discount badge)
        Column(
          modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF8FAFC))
        ) {
          // Filter Chips Row
          Row(
            modifier = Modifier
              .fillMaxWidth()
              .horizontalScroll(rememberScrollState())
              .padding(horizontal = 14.dp, vertical = 6.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
          ) {
            FilterChip(
              selected = inStockOnly,
              onClick = { viewModel.inStockOnly.value = !inStockOnly },
              label = { Text("In Stock", fontSize = 12.sp) },
              colors = FilterChipDefaults.filterChipColors(
                selectedContainerColor = GroceryGreen,
                selectedLabelColor = Color.White
              )
            )

            val sortList = listOf("Featured", "Price: Low-High", "Price: High-Low", "Highest Rated")
            sortList.forEach { sortOption ->
              FilterChip(
                selected = selectedSort == sortOption,
                onClick = { viewModel.selectedSort.value = sortOption },
                label = { Text(sortOption, fontSize = 12.sp) },
                colors = FilterChipDefaults.filterChipColors(
                  selectedContainerColor = GroceryGreen,
                  selectedLabelColor = Color.White
                )
              )
            }
          }

          if (products.isEmpty()) {
            Box(
              modifier = Modifier
                .fillMaxSize()
                .padding(32.dp),
              contentAlignment = Alignment.Center
            ) {
              Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(text = "🛒", fontSize = 44.sp)
                Spacer(modifier = Modifier.height(10.dp))
                Text(
                  text = "No Products in this Category",
                  style = MaterialTheme.typography.titleMedium,
                  fontWeight = FontWeight.Bold,
                  color = TextPrimary
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                  text = "Check back soon or explore other departments.",
                  style = MaterialTheme.typography.bodySmall,
                  color = TextSecondary
                )
              }
            }
          } else {
            LazyVerticalGrid(
              columns = GridCells.Fixed(2),
              contentPadding = PaddingValues(start = 12.dp, end = 12.dp, top = 8.dp, bottom = 90.dp),
              horizontalArrangement = Arrangement.spacedBy(12.dp),
              verticalArrangement = Arrangement.spacedBy(14.dp),
              modifier = Modifier.fillMaxSize()
            ) {
              items(products, key = { it.id }) { product ->
                val cartItem = rawCartItems.find { it.productId == product.id }

                ProductCard(
                  product = product,
                  currentCartQty = cartItem?.quantity ?: 0,
                  onClick = { onProductClick(product.id) },
                  onAddToCart = {
                    viewModel.addToCart(product.id, 1)
                    triggerAddToCartAnimation(product.title)
                  },
                  onIncreaseQty = {
                    if (cartItem != null) {
                      viewModel.updateCartQty(cartItem.id, cartItem.quantity + 1)
                    } else {
                      viewModel.addToCart(product.id, 1)
                    }
                    triggerAddToCartAnimation(product.title)
                  },
                  onDecreaseQty = {
                    if (cartItem != null) {
                      if (cartItem.quantity > 1) {
                        viewModel.updateCartQty(cartItem.id, cartItem.quantity - 1)
                      } else {
                        viewModel.removeCartItem(cartItem.id)
                      }
                    }
                  }
                )
              }
            }
          }
        }
      }
    }

    // 3. SEMI-TRANSPARENT SCRIM WHEN SPEED DIAL IS OPEN
    AnimatedVisibility(
      visible = isSpeedDialOpen,
      enter = fadeIn(),
      exit = fadeOut()
    ) {
      Box(
        modifier = Modifier
          .fillMaxSize()
          .background(Color.Black.copy(alpha = 0.35f))
          .clickable { isSpeedDialOpen = false }
      )
    }

    // 4. STICKY BOTTOM QUICK-CART BAR (Slide-up animated bar)
    AnimatedVisibility(
      visible = totalCartQty > 0 && !isSpeedDialOpen,
      enter = slideInVertically(initialOffsetY = { it * 2 }) + fadeIn(),
      exit = slideOutVertically(targetOffsetY = { it * 2 }) + fadeOut(),
      modifier = Modifier
        .align(Alignment.BottomCenter)
        .padding(start = 14.dp, end = 14.dp, bottom = 12.dp)
        .fillMaxWidth()
    ) {
      Surface(
        modifier = Modifier
          .fillMaxWidth()
          .height(56.dp)
          .shadow(10.dp, RoundedCornerShape(14.dp))
          .clip(RoundedCornerShape(14.dp))
          .clickable { viewModel.setTab(AppTab.CART) },
        color = HeaderGreen,
        shape = RoundedCornerShape(14.dp)
      ) {
        Row(
          modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 14.dp),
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
              Icon(
                imageVector = Icons.Filled.ShoppingCart,
                contentDescription = "Cart",
                tint = Color.White,
                modifier = Modifier.size(18.dp)
              )
            }
            Spacer(modifier = Modifier.width(10.dp))
            Column {
              Text(
                text = "$totalCartQty ${if (totalCartQty == 1) "Item" else "Items"} • ₹${cartTotalAmount.toInt()}",
                color = Color.White,
                fontWeight = FontWeight.Bold,
                fontSize = 14.sp
              )
              Text(
                text = "⚡ Express 30-min Delivery",
                color = Color(0xFF86EFAC),
                fontWeight = FontWeight.SemiBold,
                fontSize = 11.sp
              )
            }
          }

          Surface(
            shape = RoundedCornerShape(8.dp),
            color = Color.White
          ) {
            Row(
              modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
              verticalAlignment = Alignment.CenterVertically
            ) {
              Text(
                text = "View Cart",
                color = HeaderGreen,
                fontWeight = FontWeight.Black,
                fontSize = 12.5.sp
              )
              Spacer(modifier = Modifier.width(4.dp))
              Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                contentDescription = null,
                tint = HeaderGreen,
                modifier = Modifier.size(14.dp)
              )
            }
          }
        }
      }
    }

    // 5. FLOATING SPEED DIAL MENU (Matching reference image)
    Column(
      modifier = Modifier
        .align(Alignment.BottomEnd)
        .padding(
          end = 18.dp,
          bottom = if (totalCartQty > 0) 78.dp else 24.dp
        ),
      horizontalAlignment = Alignment.CenterHorizontally
    ) {
      // Expanded Items Stack
      AnimatedVisibility(
        visible = isSpeedDialOpen,
        enter = fadeIn() + slideInVertically { it / 2 },
        exit = fadeOut() + slideOutVertically { it / 2 }
      ) {
        Column(
          horizontalAlignment = Alignment.CenterHorizontally,
          verticalArrangement = Arrangement.spacedBy(14.dp),
          modifier = Modifier.padding(bottom = 14.dp)
        ) {
          // Item 1: Whatsapp
          SpeedDialItem(
            label = "Whatsapp",
            onClick = {
              isSpeedDialOpen = false
              try {
                val waUrl = "https://wa.me/919876543210?text=" + Uri.encode("Hello NETHAJI MINI MART, I would like to order groceries.")
                val intent = Intent(Intent.ACTION_VIEW, Uri.parse(waUrl))
                context.startActivity(intent)
              } catch (e: Exception) {
                showWhatsAppDialog = true
              }
            },
            iconContent = {
              // WhatsApp green circular icon with white phone handset
              Box(
                modifier = Modifier
                  .size(38.dp)
                  .clip(CircleShape)
                  .background(WhatsAppGreen),
                contentAlignment = Alignment.Center
              ) {
                Icon(
                  imageVector = Icons.Filled.Call,
                  contentDescription = "WhatsApp",
                  tint = Color.White,
                  modifier = Modifier.size(20.dp)
                )
              }
            },
            testTag = "speed_dial_whatsapp"
          )

          // Item 2: Buy Again
          SpeedDialItem(
            label = "Buy Again",
            onClick = {
              isSpeedDialOpen = false
              showBuyAgainSheet = true
            },
            iconContent = {
              Icon(
                imageVector = Icons.Outlined.Inventory2,
                contentDescription = "Buy Again",
                tint = CoralAccent,
                modifier = Modifier.size(28.dp)
              )
            },
            testTag = "speed_dial_buy_again"
          )

          // Item 3: Call
          SpeedDialItem(
            label = "Call",
            onClick = {
              isSpeedDialOpen = false
              try {
                val intent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:+919876543210"))
                context.startActivity(intent)
              } catch (e: Exception) {
                showCallStoreDialog = true
              }
            },
            iconContent = {
              Icon(
                imageVector = Icons.Filled.Call,
                contentDescription = "Call",
                tint = CoralAccent,
                modifier = Modifier.size(26.dp)
              )
            },
            testTag = "speed_dial_call"
          )
        }
      }

      // Main 3-Line Floating Action Button
      FloatingActionButton(
        onClick = { isSpeedDialOpen = !isSpeedDialOpen },
        containerColor = CoralAccent,
        contentColor = Color.White,
        shape = CircleShape,
        modifier = Modifier
          .size(56.dp)
          .shadow(8.dp, CircleShape)
          .testTag("home_speed_dial_fab")
      ) {
        Icon(
          imageVector = if (isSpeedDialOpen) Icons.Default.Close else Icons.Default.Menu,
          contentDescription = "3-Line Quick Action Menu",
          modifier = Modifier.size(26.dp)
        )
      }
    }

    // 6. FLOATING FLYING +1 BADGE PARTICLE ANIMATION
    if (showFlyingBadge) {
      Box(
        modifier = Modifier
          .align(Alignment.TopEnd)
          .padding(top = 24.dp, end = 18.dp)
          .graphicsLayer {
            translationY = flyingBadgeOffsetY.value
            alpha = flyingBadgeAlpha.value
            scaleX = flyingBadgeScale.value
            scaleY = flyingBadgeScale.value
          }
      ) {
        Surface(
          shape = CircleShape,
          color = GroceryGreen,
          shadowElevation = 8.dp
        ) {
          Text(
            text = "+1",
            color = Color.White,
            fontWeight = FontWeight.Black,
            fontSize = 13.sp,
            modifier = Modifier.padding(horizontal = 9.dp, vertical = 4.dp)
          )
        }
      }
    }

    // 7. SLEEK TOP FLOATING TOAST NOTIFICATION
    AnimatedVisibility(
      visible = lastAddedToast != null,
      enter = fadeIn() + slideInVertically { -it },
      exit = fadeOut() + slideOutVertically { -it },
      modifier = Modifier
        .align(Alignment.TopCenter)
        .padding(top = 64.dp, start = 20.dp, end = 20.dp)
    ) {
      Surface(
        shape = RoundedCornerShape(24.dp),
        color = Color(0xFF0F172A).copy(alpha = 0.94f),
        shadowElevation = 8.dp
      ) {
        Row(
          modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp),
          verticalAlignment = Alignment.CenterVertically
        ) {
          Text(text = "✨", fontSize = 15.sp)
          Spacer(modifier = Modifier.width(8.dp))
          Text(
            text = "Added \"$lastAddedToast\" to cart",
            color = Color.White,
            fontSize = 13.sp,
            fontWeight = FontWeight.Bold,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
          )
        }
      }
    }
  }

  // Buy Again Bottom Sheet (Quick Re-order)
  if (showBuyAgainSheet) {
    ModalBottomSheet(
      onDismissRequest = { showBuyAgainSheet = false },
      sheetState = buyAgainSheetState,
      containerColor = Color.White
    ) {
      Column(
        modifier = Modifier
          .fillMaxWidth()
          .padding(horizontal = 20.dp, vertical = 8.dp)
          .padding(bottom = 36.dp)
      ) {
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically
        ) {
          Column {
            Text(
              text = "Buy Again",
              style = MaterialTheme.typography.titleLarge,
              fontWeight = FontWeight.Bold,
              color = Color(0xFF0F172A)
            )
            Text(
              text = "Quick 1-tap re-order for your supermarket essentials",
              style = MaterialTheme.typography.bodySmall,
              color = Color(0xFF64748B)
            )
          }
          IconButton(onClick = { showBuyAgainSheet = false }) {
            Icon(Icons.Default.Close, contentDescription = "Close")
          }
        }

        Spacer(modifier = Modifier.height(16.dp))

        val buyAgainList = products.take(6)
        Column(
          verticalArrangement = Arrangement.spacedBy(10.dp),
          modifier = Modifier.verticalScroll(rememberScrollState())
        ) {
          buyAgainList.forEach { product ->
            val cartItem = rawCartItems.find { it.productId == product.id }
            val cartQty = cartItem?.quantity ?: 0

            Surface(
              modifier = Modifier.fillMaxWidth(),
              shape = RoundedCornerShape(12.dp),
              color = Color(0xFFF8FAFC),
              border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFE2E8F0))
            ) {
              Row(
                modifier = Modifier
                  .fillMaxWidth()
                  .padding(10.dp),
                verticalAlignment = Alignment.CenterVertically
              ) {
                // Product Thumbnail
                Box(
                  modifier = Modifier
                    .size(54.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .background(Color.White),
                  contentAlignment = Alignment.Center
                ) {
                  if (!product.customImageUri.isNullOrBlank()) {
                    AsyncImage(
                      model = product.customImageUri,
                      contentDescription = product.title,
                      modifier = Modifier.fillMaxSize(),
                      contentScale = ContentScale.Crop
                    )
                  } else {
                    SupermarketProductIllustration(
                      themeKey = product.imageThemeKey,
                      modifier = Modifier.fillMaxSize()
                    )
                  }
                }

                Spacer(modifier = Modifier.width(12.dp))

                Column(modifier = Modifier.weight(1f)) {
                  Text(
                    text = product.title,
                    fontWeight = FontWeight.Bold,
                    fontSize = 14.sp,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    color = Color(0xFF0F172A)
                  )
                  Text(
                    text = product.dimensions,
                    fontSize = 12.sp,
                    color = Color(0xFF64748B)
                  )
                  Text(
                    text = "₹${product.price.toInt()}",
                    fontWeight = FontWeight.Black,
                    fontSize = 14.sp,
                    color = Color(0xFF0F172A)
                  )
                }

                // Add / Qty Control
                if (cartQty == 0) {
                  Button(
                    onClick = { viewModel.addToCart(product.id, 1) },
                    colors = ButtonDefaults.buttonColors(containerColor = CoralAccent),
                    shape = RoundedCornerShape(8.dp),
                    contentPadding = PaddingValues(horizontal = 14.dp, vertical = 6.dp),
                    modifier = Modifier.height(34.dp)
                  ) {
                    Text("+ Add", fontWeight = FontWeight.Bold, fontSize = 12.sp)
                  }
                } else {
                  Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                      .clip(RoundedCornerShape(8.dp))
                      .background(CoralAccent)
                      .padding(horizontal = 4.dp, vertical = 2.dp)
                  ) {
                    IconButton(
                      onClick = {
                        if (cartItem != null) {
                          if (cartItem.quantity > 1) {
                            viewModel.updateCartQty(cartItem.id, cartItem.quantity - 1)
                          } else {
                            viewModel.removeCartItem(cartItem.id)
                          }
                        }
                      },
                      modifier = Modifier.size(28.dp)
                    ) {
                      Icon(Icons.Default.Remove, contentDescription = "Decrease", tint = Color.White, modifier = Modifier.size(14.dp))
                    }
                    Text(
                      text = "$cartQty",
                      fontWeight = FontWeight.Bold,
                      color = Color.White,
                      fontSize = 13.sp,
                      modifier = Modifier.padding(horizontal = 6.dp)
                    )
                    IconButton(
                      onClick = {
                        if (cartItem != null) {
                          viewModel.updateCartQty(cartItem.id, cartItem.quantity + 1)
                        } else {
                          viewModel.addToCart(product.id, 1)
                        }
                      },
                      modifier = Modifier.size(28.dp)
                    ) {
                      Icon(Icons.Default.Add, contentDescription = "Increase", tint = Color.White, modifier = Modifier.size(14.dp))
                    }
                  }
                }
              }
            }
          }
        }
      }
    }
  }

  // Call Store Dialog
  if (showCallStoreDialog) {
    AlertDialog(
      onDismissRequest = { showCallStoreDialog = false },
      title = {
        Row(verticalAlignment = Alignment.CenterVertically) {
          Icon(Icons.Filled.Call, contentDescription = null, tint = CoralAccent, modifier = Modifier.size(22.dp))
          Spacer(modifier = Modifier.width(8.dp))
          Text("Call NETHAJI MINI MART", fontWeight = FontWeight.Bold)
        }
      },
      text = {
        Column {
          Text("Store Helpline & Orders:")
          Spacer(modifier = Modifier.height(6.dp))
          Text("+91 98765 43210 / 04179-224466", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = Color(0xFF0F172A))
          Spacer(modifier = Modifier.height(4.dp))
          Text("Available Daily: 7:00 AM – 10:30 PM", fontSize = 12.sp, color = Color(0xFF64748B))
        }
      },
      confirmButton = {
        Button(
          onClick = {
            showCallStoreDialog = false
            try {
              val intent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:+919876543210"))
              context.startActivity(intent)
            } catch (e: Exception) { }
          },
          colors = ButtonDefaults.buttonColors(containerColor = CoralAccent)
        ) {
          Text("Dial Now")
        }
      },
      dismissButton = {
        TextButton(onClick = { showCallStoreDialog = false }) {
          Text("Close")
        }
      }
    )
  }

  // WhatsApp Dialog
  if (showWhatsAppDialog) {
    AlertDialog(
      onDismissRequest = { showWhatsAppDialog = false },
      title = {
        Row(verticalAlignment = Alignment.CenterVertically) {
          Icon(Icons.Filled.Call, contentDescription = null, tint = WhatsAppGreen, modifier = Modifier.size(22.dp))
          Spacer(modifier = Modifier.width(8.dp))
          Text("WhatsApp Ordering", fontWeight = FontWeight.Bold)
        }
      },
      text = {
        Column {
          Text("Order directly on WhatsApp with NETHAJI MINI MART:")
          Spacer(modifier = Modifier.height(6.dp))
          Text("+91 98765 43210", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = WhatsAppGreen)
          Spacer(modifier = Modifier.height(4.dp))
          Text("Send grocery list or photo to get doorstep delivery in 30 mins.", fontSize = 12.sp, color = Color(0xFF64748B))
        }
      },
      confirmButton = {
        Button(
          onClick = {
            showWhatsAppDialog = false
            try {
              val waUrl = "https://wa.me/919876543210?text=" + Uri.encode("Hello NETHAJI MINI MART, I would like to order groceries.")
              val intent = Intent(Intent.ACTION_VIEW, Uri.parse(waUrl))
              context.startActivity(intent)
            } catch (e: Exception) { }
          },
          colors = ButtonDefaults.buttonColors(containerColor = WhatsAppGreen)
        ) {
          Text("Chat on WhatsApp")
        }
      },
      dismissButton = {
        TextButton(onClick = { showWhatsAppDialog = false }) {
          Text("Cancel")
        }
      }
    )
  }

  // Category Selector Bottom Sheet
  if (showFilterSheet) {
    ModalBottomSheet(
      onDismissRequest = { showFilterSheet = false },
      sheetState = sheetState,
      containerColor = SandSurface
    ) {
      Column(
        modifier = Modifier
          .fillMaxWidth()
          .padding(horizontal = 20.dp, vertical = 8.dp)
          .padding(bottom = 32.dp)
      ) {
        Text(
          text = "Supermarket Catalog & Filters",
          style = MaterialTheme.typography.titleLarge,
          fontWeight = FontWeight.Bold,
          color = TextPrimary
        )

        Spacer(modifier = Modifier.height(14.dp))

        Text(
          text = "Jump to Department",
          style = MaterialTheme.typography.titleSmall,
          fontWeight = FontWeight.SemiBold,
          color = TextPrimary
        )
        Spacer(modifier = Modifier.height(8.dp))

        Row(
          modifier = Modifier
            .fillMaxWidth()
            .horizontalScroll(rememberScrollState()),
          horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
          allCategories.forEach { cat ->
            FilterChip(
              selected = viewingCategory == cat.id,
              onClick = {
                viewModel.openCategory(cat.id)
                showFilterSheet = false
              },
              label = { Text("${cat.iconEmoji} ${cat.title}", fontSize = 12.sp) },
              colors = FilterChipDefaults.filterChipColors(
                selectedContainerColor = HeaderGreen,
                selectedLabelColor = Color.White
              )
            )
          }
        }

        Spacer(modifier = Modifier.height(20.dp))

        Button(
          onClick = { showFilterSheet = false },
          modifier = Modifier
            .fillMaxWidth()
            .height(48.dp),
          shape = RoundedCornerShape(12.dp),
          colors = ButtonDefaults.buttonColors(containerColor = HeaderGreen)
        ) {
          Text("Done", fontWeight = FontWeight.Bold)
        }
      }
    }
  }

  // Fullscreen Instagram-Style Reel Viewer Modal
  activeReel?.let { reel ->
    FullscreenReelViewerModal(
      reel = reel,
      onDismiss = { activeReel = null },
      onAddToCart = { productTitle ->
        val matchedProd = products.find { it.title.contains(productTitle, ignoreCase = true) || productTitle.contains(it.title, ignoreCase = true) }
        if (matchedProd != null) {
          viewModel.addToCart(matchedProd.id, 1)
        } else if (products.isNotEmpty()) {
          viewModel.addToCart(products.first().id, 1)
        }
        triggerAddToCartAnimation(productTitle)
      }
    )
  }
}

/**
 * 2-Column Product Card with custom image rendering
 */
@Composable
fun ProductCard(
  product: ProductEntity,
  currentCartQty: Int,
  onClick: () -> Unit,
  onAddToCart: () -> Unit,
  onIncreaseQty: () -> Unit,
  onDecreaseQty: () -> Unit,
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
      .testTag("product_card_${product.id}")
  ) {
    Column(
      modifier = Modifier
        .fillMaxWidth()
        .padding(10.dp)
    ) {
      // 1. TOP MEDIA BOX (Graphic/Photo + Veg Symbol + + Add Button + Discount Badge)
      Box(
        modifier = Modifier
          .fillMaxWidth()
          .height(145.dp)
      ) {
        // Center Product Graphic or Custom Photo
        if (!product.customImageUri.isNullOrBlank()) {
          if (product.customImageUri.startsWith("theme://")) {
            val key = product.customImageUri.removePrefix("theme://")
            SupermarketProductIllustration(
              themeKey = key,
              modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 6.dp, vertical = 4.dp)
            )
          } else {
            AsyncImage(
              model = product.customImageUri,
              contentDescription = product.title,
              contentScale = ContentScale.Fit,
              modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 6.dp, vertical = 4.dp)
            )
          }
        } else {
          SupermarketProductIllustration(
            themeKey = product.imageThemeKey,
            modifier = Modifier
              .fillMaxSize()
              .padding(horizontal = 6.dp, vertical = 4.dp)
          )
        }

        // Top-Left: FSSAI Vegetarian Square Symbol
        VegSymbol(
          modifier = Modifier
            .align(Alignment.TopStart)
            .padding(2.dp)
        )

        // Top-Right: Green Circular '+' Button with Soft Mint Radial Glow & Spring Animations
        Box(
          modifier = Modifier.align(Alignment.TopEnd),
          contentAlignment = Alignment.Center
        ) {
          // Soft mint radial ambient aura
          Box(
            modifier = Modifier
              .size(44.dp)
              .background(
                Brush.radialGradient(
                  listOf(Color(0x334ADE80), Color(0x1122C55E), Color.Transparent)
                ),
                CircleShape
              )
          )

          AnimatedContent(
            targetState = currentCartQty > 0,
            transitionSpec = {
              (fadeIn(animationSpec = tween(220, delayMillis = 50)) +
                scaleIn(initialScale = 0.8f, animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy)))
                .togetherWith(fadeOut(animationSpec = tween(150)) + scaleOut(targetScale = 0.8f))
            },
            label = "cart_btn_morph_${product.id}"
          ) { inCart ->
            if (inCart) {
              // Interactive Stepper Pill
              Row(
                modifier = Modifier
                  .background(GroceryGreen, RoundedCornerShape(16.dp))
                  .padding(horizontal = 3.dp, vertical = 2.dp),
                verticalAlignment = Alignment.CenterVertically
              ) {
                IconButton(
                  onClick = onDecreaseQty,
                  modifier = Modifier.size(24.dp)
                ) {
                  Icon(
                    imageVector = Icons.Default.Remove,
                    contentDescription = "Decrease",
                    tint = Color.White,
                    modifier = Modifier.size(13.dp)
                  )
                }

                AnimatedContent(
                  targetState = currentCartQty,
                  transitionSpec = {
                    (slideInVertically { it / 2 } + fadeIn()).togetherWith(slideOutVertically { -it / 2 } + fadeOut())
                  },
                  label = "qty_num_${product.id}"
                ) { qty ->
                  Text(
                    text = "$qty",
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    fontSize = 12.sp,
                    modifier = Modifier.padding(horizontal = 3.dp)
                  )
                }

                IconButton(
                  onClick = onIncreaseQty,
                  modifier = Modifier.size(24.dp)
                ) {
                  Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = "Increase",
                    tint = Color.White,
                    modifier = Modifier.size(13.dp)
                  )
                }
              }
            } else {
              // Green '+' Circle Action Button with spring scale
              Surface(
                modifier = Modifier
                  .size(34.dp)
                  .testTag("add_cart_btn_${product.id}"),
                shape = CircleShape,
                color = GroceryGreen,
                shadowElevation = 3.dp,
                onClick = onAddToCart
              ) {
                Box(
                  modifier = Modifier.fillMaxSize(),
                  contentAlignment = Alignment.Center
                ) {
                  Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = "Add to Cart",
                    tint = Color.White,
                    modifier = Modifier.size(20.dp)
                  )
                }
              }
            }
          }
        }

        // Bottom-Left: Bright Blue Discount Pill
        val discountText = product.customBadge?.takeIf { it.isNotBlank() }
          ?: if (product.originalPrice != null && product.originalPrice > product.price) {
            val pct = ((product.originalPrice - product.price) / product.originalPrice * 100).toInt()
            "$pct% off"
          } else null

        if (discountText != null) {
          Surface(
            shape = RoundedCornerShape(6.dp),
            color = DiscountBlue,
            modifier = Modifier
              .align(Alignment.BottomStart)
              .padding(bottom = 2.dp)
          ) {
            Text(
              text = if (discountText.contains("off", ignoreCase = true)) discountText else "$discountText off",
              color = Color.White,
              fontWeight = FontWeight.Bold,
              fontSize = 10.5.sp,
              modifier = Modifier.padding(horizontal = 7.dp, vertical = 3.dp)
            )
          }
        }
      }

      Spacer(modifier = Modifier.height(8.dp))

      // 2. PRODUCT TITLE
      Text(
        text = product.title,
        style = MaterialTheme.typography.bodyMedium,
        color = Color(0xFF1E293B),
        fontWeight = FontWeight.SemiBold,
        fontSize = 14.sp,
        maxLines = 2,
        overflow = TextOverflow.Ellipsis,
        lineHeight = 18.sp
      )

      Spacer(modifier = Modifier.height(3.dp))

      // 3. PACK WEIGHT / DIMENSIONS
      Text(
        text = product.dimensions,
        color = Color(0xFF94A3B8),
        fontSize = 12.sp,
        fontWeight = FontWeight.Normal
      )

      Spacer(modifier = Modifier.height(6.dp))

      // 4. PRICE ROW (₹ Selling Price + Strikethrough MRP)
      Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(6.dp)
      ) {
        val priceFormatted = if (product.price % 1.0 == 0.0) {
          "${product.price.toInt()}"
        } else {
          String.format("%.2f", product.price)
        }

        Text(
          text = "₹$priceFormatted",
          style = MaterialTheme.typography.titleMedium,
          fontWeight = FontWeight.Bold,
          color = Color(0xFF0F172A),
          fontSize = 16.sp
        )

        if (product.originalPrice != null && product.originalPrice > product.price) {
          val origFormatted = if (product.originalPrice % 1.0 == 0.0) {
            "${product.originalPrice.toInt()}"
          } else {
            String.format("%.2f", product.originalPrice)
          }

          Text(
            text = "₹$origFormatted",
            fontSize = 12.sp,
            color = Color(0xFF94A3B8),
            textDecoration = TextDecoration.LineThrough
          )
        }
      }
    }
  }
}

/**
 * Standard Indian FSSAI Vegetarian Indicator Symbol (Square with centered green dot)
 */
@Composable
fun VegSymbol(modifier: Modifier = Modifier) {
  Box(
    modifier = modifier
      .size(15.dp)
      .border(1.2.dp, Color(0xFF16A34A), RoundedCornerShape(2.dp))
      .padding(2.5.dp),
    contentAlignment = Alignment.Center
  ) {
    Box(
      modifier = Modifier
        .size(6.dp)
        .background(Color(0xFF16A34A), CircleShape)
    )
  }
}

/**
 * Speed Dial Action Button with Icon Card and Bold Text Label matching user reference image
 */
@Composable
fun SpeedDialItem(
  label: String,
  onClick: () -> Unit,
  iconContent: @Composable () -> Unit,
  testTag: String,
  modifier: Modifier = Modifier
) {
  Column(
    horizontalAlignment = Alignment.CenterHorizontally,
    modifier = modifier
  ) {
    Surface(
      modifier = Modifier
        .size(56.dp)
        .testTag(testTag),
      shape = RoundedCornerShape(16.dp),
      color = Color.White,
      shadowElevation = 6.dp,
      onClick = onClick
    ) {
      Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
      ) {
        iconContent()
      }
    }

    Spacer(modifier = Modifier.height(4.dp))

    Text(
      text = label,
      style = MaterialTheme.typography.labelMedium,
      fontWeight = FontWeight.Bold,
      color = Color.Black,
      fontSize = 13.sp
    )
  }
}

