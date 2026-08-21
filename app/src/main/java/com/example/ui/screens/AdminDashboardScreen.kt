package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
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
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.AddPhotoAlternate
import androidx.compose.material.icons.filled.AdminPanelSettings
import androidx.compose.material.icons.filled.Campaign
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material.icons.filled.Category
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.DeliveryDining
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Image
import androidx.compose.material.icons.filled.Inventory
import androidx.compose.material.icons.filled.Inventory2
import androidx.compose.material.icons.filled.LocalShipping
import androidx.compose.material.icons.filled.People
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.PlayCircleOutline
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Save
import androidx.compose.material.icons.filled.Send
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.material.icons.filled.Stars
import androidx.compose.material.icons.filled.Store
import androidx.compose.material.icons.filled.TrendingUp
import androidx.compose.material.icons.filled.VideoLibrary
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.ScrollableTabRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRowDefaults
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.data.local.entities.CustomerUserEntity
import com.example.data.local.entities.OrderEntity
import com.example.data.local.entities.ProductEntity
import com.example.data.model.SupermarketCategory
import com.example.ui.ArtisanViewModel
import com.example.ui.components.ImagePickerBottomSheet
import com.example.ui.components.ProductIllustrationBox
import com.example.ui.components.SupermarketProductIllustration
import com.example.ui.components.SupermarketReel
import com.example.ui.components.FullscreenReelViewerModal
import com.example.ui.components.reelGradientPresets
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

@Composable
fun AdminDashboardScreen(
  viewModel: ArtisanViewModel,
  onClose: () -> Unit,
  modifier: Modifier = Modifier
) {
  val activeTab by viewModel.adminActiveTab.collectAsState()
  val allProducts by viewModel.repository.allProducts.collectAsState(initial = emptyList())
  val lowStockProducts by viewModel.repository.lowStockProducts.collectAsState(initial = emptyList())
  val allOrders by viewModel.repository.allOrders.collectAsState(initial = emptyList())
  val allCustomers by viewModel.repository.allCustomers.collectAsState(initial = emptyList())
  val storeReels by viewModel.storeReels.collectAsState()

  var showProductEditModal by remember { mutableStateOf(false) }
  var productToDelete by remember { mutableStateOf<ProductEntity?>(null) }
  var orderToEditDriver by remember { mutableStateOf<OrderEntity?>(null) }
  var customerToEdit by remember { mutableStateOf<CustomerUserEntity?>(null) }
  var activeCategoryEditingId by remember { mutableStateOf<String?>(null) }
  var activeProductQuickImageEditId by remember { mutableStateOf<Long?>(null) }
  var showAddCategoryAdminDialog by remember { mutableStateOf(false) }

  // Reel Admin States
  var showReelEditModal by remember { mutableStateOf(false) }
  var reelToDelete by remember { mutableStateOf<SupermarketReel?>(null) }
  var activeReelQuickImageEditId by remember { mutableStateOf<String?>(null) }
  var previewReelInFullscreen by remember { mutableStateOf<SupermarketReel?>(null) }

  val allCategories by viewModel.allSupermarketCategories.collectAsState()
  val tabTitles = listOf("Products & Stock", "Store Reels 🎬", "Categories & Photos", "Live Orders", "Customers", "Alert Broadcast", "Analytics")

  Column(
    modifier = modifier
      .fillMaxSize()
      .background(MaterialTheme.colorScheme.background)
  ) {
    // Top Admin Header Bar
    Surface(
      color = TerracottaDark,
      modifier = Modifier.fillMaxWidth()
    ) {
      Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp)) {
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically
        ) {
          Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
              modifier = Modifier
                .size(36.dp)
                .clip(CircleShape)
                .background(TerracottaPrimary),
              contentAlignment = Alignment.Center
            ) {
              Icon(
                Icons.Default.AdminPanelSettings,
                contentDescription = null,
                tint = Color.White,
                modifier = Modifier.size(22.dp)
              )
            }
            Spacer(modifier = Modifier.width(10.dp))
            Column {
              Text(
                text = "Store Admin & Editor",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = Color.White
              )
              Text(
                text = "Central Supermarket & Image Management",
                style = MaterialTheme.typography.labelSmall,
                color = SageSecondary,
                fontSize = 11.sp
              )
            }
          }

          IconButton(
            onClick = onClose,
            modifier = Modifier.testTag("close_admin_dashboard_btn")
          ) {
            Icon(Icons.Default.Close, contentDescription = "Exit Admin", tint = Color.White)
          }
        }

        Spacer(modifier = Modifier.height(10.dp))

        // Quick Stats Summary Strip
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
          AdminMetricPill(label = "Catalog", value = "${allProducts.size}", icon = Icons.Default.Inventory2, modifier = Modifier.weight(1f))
          AdminMetricPill(label = "Categories", value = "${allCategories.size}", icon = Icons.Default.Category, modifier = Modifier.weight(1f))
          AdminMetricPill(label = "Orders", value = "${allOrders.size}", icon = Icons.Default.LocalShipping, modifier = Modifier.weight(1f))
          AdminMetricPill(label = "Low Stock", value = "${lowStockProducts.size}", icon = Icons.Default.Warning, isAlert = lowStockProducts.isNotEmpty(), modifier = Modifier.weight(1f))
        }
      }
    }

    // Scrollable Tab Row
    ScrollableTabRow(
      selectedTabIndex = activeTab,
      containerColor = SandSurfaceVariant,
      contentColor = TerracottaPrimary,
      edgePadding = 12.dp,
      indicator = { tabPositions ->
        TabRowDefaults.SecondaryIndicator(
          modifier = Modifier.tabIndicatorOffset(tabPositions[activeTab]),
          color = TerracottaPrimary
        )
      }
    ) {
      tabTitles.forEachIndexed { index, title ->
        Tab(
          selected = activeTab == index,
          onClick = { viewModel.setAdminActiveTab(index) },
          text = {
            Text(
              text = title,
              fontWeight = if (activeTab == index) FontWeight.Bold else FontWeight.Normal,
              fontSize = 13.sp
            )
          },
          modifier = Modifier.testTag("admin_tab_$index")
        )
      }
    }

    // Content Switcher
    Box(
      modifier = Modifier
        .fillMaxSize()
        .padding(horizontal = 14.dp, vertical = 12.dp)
    ) {
      when (activeTab) {
        0 -> AdminProductsTab(
          products = allProducts,
          lowStockCount = lowStockProducts.size,
          onAddNew = {
            viewModel.openProductEditor(null)
            showProductEditModal = true
          },
          onEdit = { product ->
            viewModel.openProductEditor(product)
            showProductEditModal = true
          },
          onDelete = { product -> productToDelete = product },
          onStockChange = { id, newStock -> viewModel.updateStock(id, newStock) },
          onBulkRestock = { viewModel.bulkRestockLowInventory(5, 15) },
          onEditPhoto = { product -> activeProductQuickImageEditId = product.id }
        )

        1 -> AdminReelsTab(
          reels = storeReels,
          onAddNew = {
            viewModel.openReelEditor(null)
            showReelEditModal = true
          },
          onEdit = { reel ->
            viewModel.openReelEditor(reel)
            showReelEditModal = true
          },
          onDelete = { reel -> reelToDelete = reel },
          onPreview = { reel -> previewReelInFullscreen = reel },
          onEditPhoto = { reel -> activeReelQuickImageEditId = reel.id },
          onResetDefaults = { viewModel.resetReelsToDefault() }
        )

        2 -> AdminCategoriesTab(
          categories = allCategories,
          onEditPhoto = { cat -> activeCategoryEditingId = cat.id },
          onAddNewCategory = { showAddCategoryAdminDialog = true }
        )

        3 -> AdminOrdersTab(
          orders = allOrders,
          onAdvanceStatus = { order, code, status, prog, loc, eta ->
            viewModel.updateOrderStatusAdmin(order.orderId, code, status, prog, loc, eta)
          },
          onEditDriver = { order -> orderToEditDriver = order },
          onDeleteOrder = { orderId -> viewModel.deleteOrderAdmin(orderId) }
        )

        4 -> AdminCustomersTab(
          customers = allCustomers,
          onEditCustomer = { customer -> customerToEdit = customer },
          onDeleteCustomer = { userId -> viewModel.deleteCustomerAdmin(userId) }
        )

        5 -> AdminBroadcastTab(
          viewModel = viewModel
        )

        6 -> AdminAnalyticsTab(
          products = allProducts,
          orders = allOrders,
          customers = allCustomers
        )
      }
    }
  }

  // --- MODALS & DIALOGS ---

  // 1. Product Editor Dialog
  if (showProductEditModal) {
    AdminProductEditDialog(
      viewModel = viewModel,
      onDismiss = { showProductEditModal = false },
      onSaved = { showProductEditModal = false }
    )
  }

  // 2. Product Delete Confirmation Dialog
  productToDelete?.let { prod ->
    AlertDialog(
      onDismissRequest = { productToDelete = null },
      title = { Text("Delete Product", fontWeight = FontWeight.Bold) },
      text = { Text("Are you sure you want to delete '${prod.title}' from the catalog? This cannot be undone.") },
      confirmButton = {
        Button(
          onClick = {
            viewModel.deleteProductAdmin(prod.id, prod.title)
            productToDelete = null
          },
          colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFC62828))
        ) {
          Text("Delete Product")
        }
      },
      dismissButton = {
        TextButton(onClick = { productToDelete = null }) {
          Text("Cancel")
        }
      }
    )
  }

  // 3. Driver Info Edit Dialog
  orderToEditDriver?.let { order ->
    var driverNameInput by remember { mutableStateOf(order.courierDriverName) }
    var driverPhoneInput by remember { mutableStateOf(order.courierPhone) }

    AlertDialog(
      onDismissRequest = { orderToEditDriver = null },
      title = { Text("Assign Courier / Driver", fontWeight = FontWeight.Bold) },
      text = {
        Column {
          Text(text = "Order #${order.orderId}", style = MaterialTheme.typography.labelSmall, color = TextSecondary)
          Spacer(modifier = Modifier.height(10.dp))
          OutlinedTextField(
            value = driverNameInput,
            onValueChange = { driverNameInput = it },
            label = { Text("Courier Driver Name") },
            modifier = Modifier.fillMaxWidth()
          )
          Spacer(modifier = Modifier.height(8.dp))
          OutlinedTextField(
            value = driverPhoneInput,
            onValueChange = { driverPhoneInput = it },
            label = { Text("Driver Contact Phone") },
            modifier = Modifier.fillMaxWidth()
          )
        }
      },
      confirmButton = {
        Button(
          onClick = {
            viewModel.updateOrderDriverAdmin(order.orderId, driverNameInput.trim(), driverPhoneInput.trim())
            orderToEditDriver = null
          },
          colors = ButtonDefaults.buttonColors(containerColor = TerracottaPrimary)
        ) {
          Text("Save Courier")
        }
      },
      dismissButton = {
        TextButton(onClick = { orderToEditDriver = null }) {
          Text("Cancel")
        }
      }
    )
  }

  // 4. Customer Points & Tier Edit Dialog
  customerToEdit?.let { customer ->
    var selectedTier by remember { mutableStateOf(customer.membershipTier) }
    var pointsInput by remember { mutableStateOf(customer.rewardPoints.toString()) }

    AlertDialog(
      onDismissRequest = { customerToEdit = null },
      title = { Text("Edit Customer Profile", fontWeight = FontWeight.Bold) },
      text = {
        Column {
          Text(text = customer.fullName, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
          Text(text = customer.email, style = MaterialTheme.typography.bodySmall, color = TextSecondary)
          Spacer(modifier = Modifier.height(12.dp))

          Text(text = "Membership Tier", style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold)
          Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(4.dp)) {
            FilterChip(
              selected = selectedTier == "More Club Member",
              onClick = { selectedTier = "More Club Member" },
              label = { Text("Member", fontSize = 11.sp) }
            )
            FilterChip(
              selected = selectedTier == "More Club Gold Member",
              onClick = { selectedTier = "More Club Gold Member" },
              label = { Text("Gold", fontSize = 11.sp) }
            )
            FilterChip(
              selected = selectedTier == "More Club Platinum",
              onClick = { selectedTier = "More Club Platinum" },
              label = { Text("Platinum", fontSize = 11.sp) }
            )
          }

          Spacer(modifier = Modifier.height(10.dp))

          OutlinedTextField(
            value = pointsInput,
            onValueChange = { pointsInput = it },
            label = { Text("Club Reward Points") },
            modifier = Modifier.fillMaxWidth(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
          )
        }
      },
      confirmButton = {
        Button(
          onClick = {
            val pts = pointsInput.toIntOrNull() ?: customer.rewardPoints
            viewModel.updateCustomerTierAndPointsAdmin(customer.userId, selectedTier, pts)
            customerToEdit = null
          },
          colors = ButtonDefaults.buttonColors(containerColor = TerracottaPrimary)
        ) {
          Text("Update Customer")
        }
      },
      dismissButton = {
        TextButton(onClick = { customerToEdit = null }) {
          Text("Cancel")
        }
      }
    )
  }

  // 5. Admin Category Photo Picker Sheet
  activeCategoryEditingId?.let { catId ->
    val cat = allCategories.find { it.id == catId }
    ImagePickerBottomSheet(
      title = "Change Photo for ${cat?.title ?: catId}",
      currentImage = cat?.customImageUri,
      onImageSelected = { newUri ->
        viewModel.updateCategoryImage(catId, newUri)
        activeCategoryEditingId = null
      },
      onDismiss = { activeCategoryEditingId = null }
    )
  }

  // 6. Admin Quick Product Photo Picker Sheet
  activeProductQuickImageEditId?.let { prodId ->
    val prod = allProducts.find { it.id == prodId }
    ImagePickerBottomSheet(
      title = "Update Photo: ${prod?.title ?: "Product #$prodId"}",
      currentImage = prod?.customImageUri,
      onImageSelected = { newUri ->
        viewModel.updateProductImage(prodId, newUri)
        activeProductQuickImageEditId = null
      },
      onDismiss = { activeProductQuickImageEditId = null }
    )
  }

  // 7. Add Category Admin Dialog
  if (showAddCategoryAdminDialog) {
    var catTitle by remember { mutableStateOf("") }
    var catSubtitle by remember { mutableStateOf("") }
    var catEmoji by remember { mutableStateOf("🛒") }
    var catImageUri by remember { mutableStateOf<String?>(null) }
    var showCategoryPickerInDialog by remember { mutableStateOf(false) }

    AlertDialog(
      onDismissRequest = { showAddCategoryAdminDialog = false },
      title = { Text("Add New Department", fontWeight = FontWeight.Bold) },
      text = {
        Column(modifier = Modifier.verticalScroll(rememberScrollState())) {
          Text("Create a new grocery department with custom photo and icon.", style = MaterialTheme.typography.bodySmall, color = TextSecondary)
          Spacer(modifier = Modifier.height(12.dp))

          OutlinedTextField(
            value = catTitle,
            onValueChange = { catTitle = it },
            label = { Text("Category Title *") },
            placeholder = { Text("e.g. Organic Dairy") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
          )

          Spacer(modifier = Modifier.height(8.dp))

          OutlinedTextField(
            value = catSubtitle,
            onValueChange = { catSubtitle = it },
            label = { Text("Subtitle / Description") },
            placeholder = { Text("e.g. Fresh milk, cheeses & yogurt") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
          )

          Spacer(modifier = Modifier.height(8.dp))

          OutlinedTextField(
            value = catEmoji,
            onValueChange = { catEmoji = it },
            label = { Text("Icon Emoji") },
            placeholder = { Text("🥦, 🍎, 🧀, 🥖, ☕") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
          )

          Spacer(modifier = Modifier.height(12.dp))

          Text("Category Photo Banner", style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold)
          Spacer(modifier = Modifier.height(6.dp))

          Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
              modifier = Modifier
                .size(60.dp)
                .clip(RoundedCornerShape(8.dp))
                .background(SandSurfaceVariant),
              contentAlignment = Alignment.Center
            ) {
              if (catImageUri != null) {
                if (catImageUri!!.startsWith("theme://")) {
                  SupermarketProductIllustration(themeKey = catImageUri!!.removePrefix("theme://"), modifier = Modifier.fillMaxSize())
                } else {
                  AsyncImage(model = catImageUri, contentDescription = null, contentScale = ContentScale.Crop, modifier = Modifier.fillMaxSize())
                }
              } else {
                Text(catEmoji, fontSize = 28.sp)
              }
            }

            Spacer(modifier = Modifier.width(12.dp))

            OutlinedButton(
              onClick = { showCategoryPickerInDialog = true },
              shape = RoundedCornerShape(8.dp)
            ) {
              Icon(Icons.Default.AddPhotoAlternate, contentDescription = null, modifier = Modifier.size(16.dp))
              Spacer(modifier = Modifier.width(6.dp))
              Text(if (catImageUri != null) "Change Photo" else "Select Photo", fontSize = 12.sp)
            }
          }

          if (showCategoryPickerInDialog) {
            ImagePickerBottomSheet(
              title = "Pick Department Photo",
              currentImage = catImageUri,
              onImageSelected = { selected ->
                catImageUri = selected
                showCategoryPickerInDialog = false
              },
              onDismiss = { showCategoryPickerInDialog = false }
            )
          }
        }
      },
      confirmButton = {
        Button(
          onClick = {
            if (catTitle.isNotBlank()) {
              viewModel.addNewCategory(
                title = catTitle.trim(),
                subtitle = catSubtitle.trim(),
                imageUri = catImageUri,
                emoji = catEmoji.ifBlank { "🛒" }
              )
              showAddCategoryAdminDialog = false
            }
          },
          enabled = catTitle.isNotBlank(),
          colors = ButtonDefaults.buttonColors(containerColor = TerracottaPrimary)
        ) {
          Text("Create Category")
        }
      },
      dismissButton = {
        TextButton(onClick = { showAddCategoryAdminDialog = false }) {
          Text("Cancel")
        }
      }
    )
  }

  // 8. Admin Reel Posting / Editing Dialog
  if (showReelEditModal) {
    AdminReelEditDialog(
      viewModel = viewModel,
      onDismiss = { showReelEditModal = false },
      onSaved = { showReelEditModal = false }
    )
  }

  // 9. Reel Delete Confirmation Dialog
  reelToDelete?.let { reel ->
    AlertDialog(
      onDismissRequest = { reelToDelete = null },
      title = { Text("Delete Store Reel", fontWeight = FontWeight.Bold) },
      text = { Text("Are you sure you want to delete '${reel.title}' from the active story bar? It will no longer be visible to customers.") },
      confirmButton = {
        Button(
          onClick = {
            viewModel.deleteReelFromAdmin(reel.id)
            reelToDelete = null
          },
          colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFC62828))
        ) {
          Text("Delete Reel")
        }
      },
      dismissButton = {
        TextButton(onClick = { reelToDelete = null }) {
          Text("Cancel")
        }
      }
    )
  }

  // 10. Admin Reel Quick Photo Picker Sheet
  activeReelQuickImageEditId?.let { reelId ->
    val currentReel = storeReels.find { it.id == reelId }
    ImagePickerBottomSheet(
      title = "Update Reel Photo: ${currentReel?.title ?: "Store Reel"}",
      currentImage = currentReel?.customImageUri,
      onImageSelected = { newUri ->
        val currentList = viewModel.storeReels.value.toMutableList()
        val idx = currentList.indexOfFirst { it.id == reelId }
        if (idx >= 0) {
          currentList[idx] = currentList[idx].copy(customImageUri = newUri)
          viewModel.storeReels.value = currentList
          viewModel.triggerHeadsUpNotification("Photo Updated 📸", "Reel thumbnail & background image updated.")
        }
        activeReelQuickImageEditId = null
      },
      onDismiss = { activeReelQuickImageEditId = null }
    )
  }

  // 11. Fullscreen Reel Preview Modal (for store admin)
  previewReelInFullscreen?.let { reel ->
    FullscreenReelViewerModal(
      reel = reel,
      onDismiss = { previewReelInFullscreen = null },
      onAddToCart = { prodTitle ->
        viewModel.triggerHeadsUpNotification("Preview Action 🛒", "Add-to-cart triggered for: $prodTitle")
        previewReelInFullscreen = null
      }
    )
  }
}

// -------------------------------------------------------------
// TAB 0: PRODUCTS & INVENTORY EDITOR
// -------------------------------------------------------------
@Composable
private fun AdminProductsTab(
  products: List<ProductEntity>,
  lowStockCount: Int,
  onAddNew: () -> Unit,
  onEdit: (ProductEntity) -> Unit,
  onDelete: (ProductEntity) -> Unit,
  onStockChange: (Long, Int) -> Unit,
  onBulkRestock: () -> Unit,
  onEditPhoto: (ProductEntity) -> Unit
) {
  var searchQuery by remember { mutableStateOf("") }
  var selectedCategory by remember { mutableStateOf("All") }

  val filtered = products.filter { prod ->
    (selectedCategory == "All" || prod.category == selectedCategory) &&
      (searchQuery.isBlank() || prod.title.contains(searchQuery, ignoreCase = true) || prod.artisanName.contains(searchQuery, ignoreCase = true))
  }

  Column(modifier = Modifier.fillMaxSize()) {
    // Action Bar
    Row(
      modifier = Modifier.fillMaxWidth(),
      horizontalArrangement = Arrangement.SpaceBetween,
      verticalAlignment = Alignment.CenterVertically
    ) {
      Button(
        onClick = onAddNew,
        colors = ButtonDefaults.buttonColors(containerColor = TerracottaPrimary),
        shape = RoundedCornerShape(10.dp),
        modifier = Modifier.testTag("admin_add_product_btn")
      ) {
        Icon(Icons.Default.Add, contentDescription = null, modifier = Modifier.size(18.dp))
        Spacer(modifier = Modifier.width(6.dp))
        Text("Add New Item", fontWeight = FontWeight.Bold)
      }

      OutlinedButton(
        onClick = onBulkRestock,
        shape = RoundedCornerShape(10.dp),
        border = androidx.compose.foundation.BorderStroke(1.dp, AmberTertiary),
        colors = ButtonDefaults.outlinedButtonColors(contentColor = AmberTertiary)
      ) {
        Icon(Icons.Default.Refresh, contentDescription = null, modifier = Modifier.size(16.dp))
        Spacer(modifier = Modifier.width(6.dp))
        Text("Restock Low ($lowStockCount)", fontSize = 12.sp, fontWeight = FontWeight.Bold)
      }
    }

    Spacer(modifier = Modifier.height(10.dp))

    // Search input
    OutlinedTextField(
      value = searchQuery,
      onValueChange = { searchQuery = it },
      placeholder = { Text("Search catalog items, farms, brands...") },
      singleLine = true,
      modifier = Modifier.fillMaxWidth(),
      shape = RoundedCornerShape(10.dp)
    )

    Spacer(modifier = Modifier.height(8.dp))

    // Category Filter Chips
    Row(
      modifier = Modifier
        .fillMaxWidth()
        .padding(vertical = 4.dp),
      horizontalArrangement = Arrangement.spacedBy(6.dp)
    ) {
      listOf("All", "Fresh Produce", "Dairy & Eggs", "Bakery & Grains", "Gourmet Essentials").forEach { cat ->
        FilterChip(
          selected = selectedCategory == cat,
          onClick = { selectedCategory = cat },
          label = { Text(cat, fontSize = 11.sp) },
          colors = FilterChipDefaults.filterChipColors(
            selectedContainerColor = TerracottaPrimary,
            selectedLabelColor = Color.White
          )
        )
      }
    }

    Spacer(modifier = Modifier.height(8.dp))

    // Product List
    LazyColumn(
      verticalArrangement = Arrangement.spacedBy(10.dp),
      modifier = Modifier.fillMaxSize()
    ) {
      items(filtered, key = { it.id }) { product ->
        AdminProductCard(
          product = product,
          onEdit = { onEdit(product) },
          onDelete = { onDelete(product) },
          onStockChange = { delta -> onStockChange(product.id, (product.stockQuantity + delta).coerceAtLeast(0)) },
          onEditPhoto = { onEditPhoto(product) }
        )
      }
    }
  }
}

@Composable
private fun AdminProductCard(
  product: ProductEntity,
  onEdit: () -> Unit,
  onDelete: () -> Unit,
  onStockChange: (Int) -> Unit,
  onEditPhoto: () -> Unit
) {
  Card(
    modifier = Modifier.fillMaxWidth(),
    shape = RoundedCornerShape(12.dp),
    colors = CardDefaults.cardColors(containerColor = SandSurface),
    elevation = CardDefaults.cardElevation(1.dp)
  ) {
    Row(
      modifier = Modifier
        .fillMaxWidth()
        .padding(12.dp),
      verticalAlignment = Alignment.CenterVertically
    ) {
      // Thumbnail with quick photo change overlay for Admin
      Box(
        modifier = Modifier
          .size(64.dp)
          .clip(RoundedCornerShape(8.dp))
          .background(SandSurfaceVariant)
          .clickable { onEditPhoto() },
        contentAlignment = Alignment.Center
      ) {
        val customUri = product.customImageUri
        if (customUri != null) {
          if (customUri.startsWith("theme://")) {
            SupermarketProductIllustration(themeKey = customUri.removePrefix("theme://"), modifier = Modifier.fillMaxSize())
          } else {
            AsyncImage(
              model = customUri,
              contentDescription = product.title,
              contentScale = ContentScale.Crop,
              modifier = Modifier.fillMaxSize()
            )
          }
        } else {
          ProductIllustrationBox(
            themeKey = product.imageThemeKey,
            badgeText = product.customBadge,
            modifier = Modifier.fillMaxSize()
          )
        }

        // Camera Icon Overlay Badge for admin quick photo update
        Box(
          modifier = Modifier
            .align(Alignment.BottomEnd)
            .size(22.dp)
            .clip(CircleShape)
            .background(TerracottaPrimary.copy(alpha = 0.9f)),
          contentAlignment = Alignment.Center
        ) {
          Icon(
            imageVector = Icons.Default.CameraAlt,
            contentDescription = "Change Photo",
            tint = Color.White,
            modifier = Modifier.size(12.dp)
          )
        }
      }

      Spacer(modifier = Modifier.width(12.dp))

      Column(modifier = Modifier.weight(1f)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
          Text(
            text = product.title,
            style = MaterialTheme.typography.titleSmall,
            fontWeight = FontWeight.Bold,
            color = TextPrimary,
            modifier = Modifier.weight(1f)
          )
          if (product.isFeatured) {
            Surface(
              shape = RoundedCornerShape(4.dp),
              color = AmberContainer,
              modifier = Modifier.padding(start = 4.dp)
            ) {
              Text(
                text = "FEATURED",
                fontSize = 9.sp,
                fontWeight = FontWeight.Bold,
                color = AmberTertiary,
                modifier = Modifier.padding(horizontal = 4.dp, vertical = 2.dp)
              )
            }
          }
        }

        Text(
          text = "${product.category} • ${product.artisanName}",
          style = MaterialTheme.typography.labelSmall,
          color = TextSecondary,
          fontSize = 11.sp
        )

        Row(
          modifier = Modifier.padding(top = 4.dp),
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
          val priceFormatted = if (product.price % 1.0 == 0.0) "${product.price.toInt()}" else String.format("%.2f", product.price)
          Text(
            text = "₹$priceFormatted",
            style = MaterialTheme.typography.titleSmall,
            fontWeight = FontWeight.Bold,
            color = TerracottaDark
          )

          // Stock Pill
          Surface(
            shape = RoundedCornerShape(6.dp),
            color = if (product.stockQuantity <= 5) AmberContainer else SageContainer
          ) {
            Text(
              text = if (product.stockQuantity <= 5) "Low: ${product.stockQuantity} left" else "Stock: ${product.stockQuantity}",
              style = MaterialTheme.typography.labelSmall,
              fontWeight = FontWeight.Bold,
              color = if (product.stockQuantity <= 5) AmberTertiary else SageSecondary,
              fontSize = 10.sp,
              modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
            )
          }
        }
      }

      // Action Buttons
      Column(horizontalAlignment = Alignment.End) {
        Row(verticalAlignment = Alignment.CenterVertically) {
          // Stock Stepper - / +
          Surface(
            shape = RoundedCornerShape(6.dp),
            color = SandSurfaceVariant,
            modifier = Modifier.clickable { onStockChange(-1) }
          ) {
            Text("-", fontWeight = FontWeight.Bold, modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp))
          }
          Spacer(modifier = Modifier.width(4.dp))
          Surface(
            shape = RoundedCornerShape(6.dp),
            color = SandSurfaceVariant,
            modifier = Modifier.clickable { onStockChange(1) }
          ) {
            Text("+", fontWeight = FontWeight.Bold, modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp))
          }
        }

        Spacer(modifier = Modifier.height(4.dp))

        Row {
          IconButton(onClick = onEditPhoto, modifier = Modifier.size(28.dp)) {
            Icon(Icons.Default.CameraAlt, contentDescription = "Add/Change Photo", tint = TerracottaPrimary, modifier = Modifier.size(16.dp))
          }
          IconButton(onClick = onEdit, modifier = Modifier.size(28.dp)) {
            Icon(Icons.Default.Edit, contentDescription = "Edit", tint = TextSecondary, modifier = Modifier.size(16.dp))
          }
          IconButton(onClick = onDelete, modifier = Modifier.size(28.dp)) {
            Icon(Icons.Default.Delete, contentDescription = "Delete", tint = Color(0xFFC62828), modifier = Modifier.size(16.dp))
          }
        }
      }
    }
  }
}

// -------------------------------------------------------------
// TAB 1: STORE REELS & INSTAGRAM-STYLE STORIES (ADMIN EXCLUSIVE)
// -------------------------------------------------------------
@Composable
private fun AdminReelsTab(
  reels: List<SupermarketReel>,
  onAddNew: () -> Unit,
  onEdit: (SupermarketReel) -> Unit,
  onDelete: (SupermarketReel) -> Unit,
  onPreview: (SupermarketReel) -> Unit,
  onEditPhoto: (SupermarketReel) -> Unit,
  onResetDefaults: () -> Unit
) {
  Column(modifier = Modifier.fillMaxSize()) {
    // Header & Post Reel Button
    Surface(
      shape = RoundedCornerShape(12.dp),
      color = Color(0xFF881337).copy(alpha = 0.08f),
      border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFE11D48).copy(alpha = 0.3f)),
      modifier = Modifier.fillMaxWidth()
    ) {
      Row(
        modifier = Modifier
          .fillMaxWidth()
          .padding(12.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
      ) {
        Column(modifier = Modifier.weight(1f)) {
          Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
              text = "🎬 Store Reels Feed",
              style = MaterialTheme.typography.titleMedium,
              fontWeight = FontWeight.Bold,
              color = Color(0xFF881337)
            )
            Spacer(modifier = Modifier.width(6.dp))
            Surface(
              shape = RoundedCornerShape(6.dp),
              color = Color(0xFFE11D48)
            ) {
              Text(
                text = "${reels.size} LIVE",
                color = Color.White,
                fontWeight = FontWeight.Black,
                fontSize = 10.sp,
                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
              )
            }
          }
          Text(
            text = "Post interactive video-style story reels with offer badges & direct add-to-cart",
            style = MaterialTheme.typography.bodySmall,
            color = Color(0xFF475569),
            fontSize = 11.sp
          )
        }

        Row(verticalAlignment = Alignment.CenterVertically) {
          IconButton(
            onClick = onResetDefaults,
            modifier = Modifier.size(36.dp)
          ) {
            Icon(Icons.Default.Refresh, contentDescription = "Reset", tint = Color(0xFF64748B), modifier = Modifier.size(18.dp))
          }

          Button(
            onClick = onAddNew,
            shape = RoundedCornerShape(10.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFE11D48)),
            modifier = Modifier.testTag("admin_post_new_reel_btn")
          ) {
            Icon(Icons.Default.Add, contentDescription = null, modifier = Modifier.size(16.dp))
            Spacer(modifier = Modifier.width(4.dp))
            Text("Post Reel", fontWeight = FontWeight.Bold, fontSize = 12.5.sp)
          }
        }
      }
    }

    Spacer(modifier = Modifier.height(10.dp))

    if (reels.isEmpty()) {
      Box(
        modifier = Modifier
          .fillMaxWidth()
          .weight(1f),
        contentAlignment = Alignment.Center
      ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
          Text("🎬", fontSize = 48.sp)
          Spacer(modifier = Modifier.height(8.dp))
          Text("No active reels currently posted", fontWeight = FontWeight.Bold, color = TextPrimary)
          Spacer(modifier = Modifier.height(4.dp))
          Text("Tap '+ Post Reel' to add your first store story deal!", fontSize = 12.sp, color = TextSecondary)
          Spacer(modifier = Modifier.height(12.dp))
          Button(onClick = onResetDefaults, colors = ButtonDefaults.buttonColors(containerColor = TerracottaPrimary)) {
            Text("Load Sample Reels")
          }
        }
      }
    } else {
      LazyColumn(
        verticalArrangement = Arrangement.spacedBy(10.dp),
        modifier = Modifier.fillMaxSize()
      ) {
        items(reels, key = { it.id }) { reel ->
          AdminReelItemCard(
            reel = reel,
            onPreview = { onPreview(reel) },
            onEdit = { onEdit(reel) },
            onDelete = { onDelete(reel) },
            onEditPhoto = { onEditPhoto(reel) }
          )
        }
      }
    }
  }
}

@Composable
private fun AdminReelItemCard(
  reel: SupermarketReel,
  onPreview: () -> Unit,
  onEdit: () -> Unit,
  onDelete: () -> Unit,
  onEditPhoto: () -> Unit
) {
  Card(
    modifier = Modifier.fillMaxWidth(),
    shape = RoundedCornerShape(14.dp),
    colors = CardDefaults.cardColors(containerColor = SandSurface),
    elevation = CardDefaults.cardElevation(1.5.dp)
  ) {
    Column(modifier = Modifier.padding(12.dp)) {
      Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
      ) {
        // Reel Circular Story Badge with rainbow gradient & quick photo overlay
        Box(
          modifier = Modifier
            .size(60.dp)
            .clip(CircleShape)
            .background(Brush.sweepGradient(listOf(Color(0xFFF59E0B), Color(0xFFEC4899), Color(0xFF8B5CF6), Color(0xFFF59E0B))))
            .padding(2.5.dp)
            .clip(CircleShape)
            .background(Brush.linearGradient(reel.bgGradient))
            .clickable { onPreview() },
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
            Text(text = reel.emoji, fontSize = 24.sp)
          }

          // Small play icon overlay
          Box(
            modifier = Modifier
              .align(Alignment.BottomEnd)
              .size(18.dp)
              .clip(CircleShape)
              .background(Color.Black.copy(alpha = 0.7f)),
            contentAlignment = Alignment.Center
          ) {
            Icon(Icons.Default.PlayArrow, contentDescription = null, tint = Color.White, modifier = Modifier.size(12.dp))
          }
        }

        Spacer(modifier = Modifier.width(12.dp))

        Column(modifier = Modifier.weight(1f)) {
          Row(verticalAlignment = Alignment.CenterVertically) {
            Surface(
              shape = RoundedCornerShape(4.dp),
              color = Color(0xFFFBBF24)
            ) {
              Text(
                text = reel.offerText,
                color = Color(0xFF0F172A),
                fontWeight = FontWeight.Black,
                fontSize = 10.sp,
                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
              )
            }
            Spacer(modifier = Modifier.width(6.dp))
            Text(
              text = reel.category,
              style = MaterialTheme.typography.labelSmall,
              color = Color(0xFF64748B),
              fontSize = 11.sp,
              fontWeight = FontWeight.Bold
            )
          }

          Spacer(modifier = Modifier.height(2.dp))

          Text(
            text = reel.title,
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF0F172A),
            maxLines = 1
          )

          Text(
            text = reel.subtitle,
            style = MaterialTheme.typography.bodySmall,
            color = Color(0xFF475569),
            fontSize = 11.5.sp,
            maxLines = 1
          )

          Spacer(modifier = Modifier.height(4.dp))

          // Linked Product Tag
          Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
              text = "🛒 ${reel.productTitle}: ",
              fontSize = 11.sp,
              color = Color(0xFF64748B),
              maxLines = 1,
              modifier = Modifier.weight(1f, fill = false)
            )
            Text(
              text = "₹${reel.productPrice.toInt()}",
              fontSize = 12.sp,
              fontWeight = FontWeight.Bold,
              color = Color(0xFF16A34A)
            )
            Spacer(modifier = Modifier.width(4.dp))
            Text(
              text = "₹${reel.productOriginalPrice.toInt()}",
              fontSize = 10.sp,
              color = Color(0xFF94A3B8),
              style = androidx.compose.ui.text.TextStyle(textDecoration = androidx.compose.ui.text.style.TextDecoration.LineThrough)
            )
          }
        }
      }

      Spacer(modifier = Modifier.height(8.dp))
      HorizontalDivider(color = SandBorder.copy(alpha = 0.5f))
      Spacer(modifier = Modifier.height(4.dp))

      // Bottom Actions Row: Watch Reel Preview, Change Photo, Edit, Delete
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
      ) {
        OutlinedButton(
          onClick = onPreview,
          shape = RoundedCornerShape(8.dp),
          modifier = Modifier.height(32.dp),
          colors = ButtonDefaults.outlinedButtonColors(contentColor = Color(0xFFE11D48))
        ) {
          Icon(Icons.Default.PlayCircleOutline, contentDescription = null, modifier = Modifier.size(14.dp))
          Spacer(modifier = Modifier.width(4.dp))
          Text("Watch Fullscreen", fontSize = 11.sp, fontWeight = FontWeight.Bold)
        }

        Row(verticalAlignment = Alignment.CenterVertically) {
          OutlinedButton(
            onClick = onEditPhoto,
            shape = RoundedCornerShape(8.dp),
            modifier = Modifier.height(32.dp)
          ) {
            Icon(Icons.Default.CameraAlt, contentDescription = null, modifier = Modifier.size(14.dp), tint = TerracottaPrimary)
            Spacer(modifier = Modifier.width(4.dp))
            Text("Photo", fontSize = 11.sp)
          }

          Spacer(modifier = Modifier.width(6.dp))

          IconButton(onClick = onEdit, modifier = Modifier.size(32.dp)) {
            Icon(Icons.Default.Edit, contentDescription = "Edit", tint = TextSecondary, modifier = Modifier.size(16.dp))
          }

          IconButton(onClick = onDelete, modifier = Modifier.size(32.dp)) {
            Icon(Icons.Default.Delete, contentDescription = "Delete", tint = Color(0xFFC62828), modifier = Modifier.size(16.dp))
          }
        }
      }
    }
  }
}

@Composable
private fun AdminReelEditDialog(
  viewModel: ArtisanViewModel,
  onDismiss: () -> Unit,
  onSaved: () -> Unit
) {
  val editingId by viewModel.adminReelEditingId.collectAsState()
  val title by viewModel.adminReelTitle.collectAsState()
  val subtitle by viewModel.adminReelSubtitle.collectAsState()
  val emoji by viewModel.adminReelEmoji.collectAsState()
  val offerText by viewModel.adminReelOfferText.collectAsState()
  val category by viewModel.adminReelCategory.collectAsState()
  val productTitle by viewModel.adminReelProductTitle.collectAsState()
  val productPrice by viewModel.adminReelProductPrice.collectAsState()
  val productOriginalPrice by viewModel.adminReelProductOriginalPrice.collectAsState()
  val gradientIdx by viewModel.adminReelGradientIndex.collectAsState()
  val customImageUri by viewModel.adminReelCustomImageUri.collectAsState()
  val formMessage by viewModel.adminReelFormMessage.collectAsState()

  var showReelImagePickerSheet by remember { mutableStateOf(false) }

  val presetOffers = listOf("FLAT 20% OFF", "BUY 1 GET 1", "MEGA SAVER", "WEEKEND SPECIAL", "FREE DELIVERY", "50% OFF", "HOT DEAL", "LIMITED STOCK")
  val presetEmojis = listOf("🥛", "🍎", "🌾", "🍿", "⚡", "🍫", "🍞", "☕", "🥥", "🥦", "🥭", "🥕", "🧀", "🍦")
  val presetCategories = listOf("Dairy", "Fruits", "Grocery", "Snacks", "Vegetables", "Beverages", "Bakery", "Daily", "Sweets")

  val currentGradient = reelGradientPresets.getOrNull(gradientIdx)?.colors ?: reelGradientPresets[0].colors

  AlertDialog(
    onDismissRequest = onDismiss,
    title = {
      Row(verticalAlignment = Alignment.CenterVertically) {
        Icon(Icons.Default.VideoLibrary, contentDescription = null, tint = Color(0xFFE11D48))
        Spacer(modifier = Modifier.width(8.dp))
        Text(
          text = if (editingId != null) "Edit Store Reel" else "Post New Store Reel 🚀",
          fontWeight = FontWeight.Bold
        )
      }
    },
    text = {
      Column(
        modifier = Modifier
          .fillMaxWidth()
          .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(12.dp)
      ) {
        // Error / Info banner
        if (formMessage != null) {
          Surface(
            shape = RoundedCornerShape(8.dp),
            color = Color(0xFFFEE2E2),
            modifier = Modifier.fillMaxWidth()
          ) {
            Text(
              text = formMessage ?: "",
              color = Color(0xFFB91C1C),
              fontSize = 12.sp,
              fontWeight = FontWeight.Bold,
              modifier = Modifier.padding(10.dp)
            )
          }
        }

        // Live Story Banner Preview Card
        Text("Live Story Preview:", style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold, color = TextSecondary)
        Surface(
          shape = RoundedCornerShape(16.dp),
          modifier = Modifier
            .fillMaxWidth()
            .height(130.dp),
          color = Color.Transparent
        ) {
          Box(
            modifier = Modifier
              .fillMaxSize()
              .background(Brush.horizontalGradient(currentGradient))
              .padding(12.dp)
          ) {
            Row(
              modifier = Modifier.fillMaxSize(),
              verticalAlignment = Alignment.CenterVertically
            ) {
              // Left side: Photo / Emoji
              Box(
                modifier = Modifier
                  .size(70.dp)
                  .clip(CircleShape)
                  .background(Color.White.copy(alpha = 0.2f)),
                contentAlignment = Alignment.Center
              ) {
                if (!customImageUri.isNullOrBlank()) {
                  AsyncImage(
                    model = customImageUri,
                    contentDescription = null,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                  )
                } else {
                  Text(text = emoji.ifBlank { "🛒" }, fontSize = 32.sp)
                }
              }

              Spacer(modifier = Modifier.width(12.dp))

              Column(modifier = Modifier.weight(1f)) {
                Surface(
                  shape = RoundedCornerShape(4.dp),
                  color = Color(0xFFFBBF24)
                ) {
                  Text(
                    text = offerText.ifBlank { "SPECIAL DEAL" },
                    color = Color(0xFF0F172A),
                    fontWeight = FontWeight.Black,
                    fontSize = 10.sp,
                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                  )
                }
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                  text = title.ifBlank { "Reel Headline Here" },
                  color = Color.White,
                  fontWeight = FontWeight.Bold,
                  fontSize = 15.sp,
                  maxLines = 1
                )
                Text(
                  text = subtitle.ifBlank { "Description for customers" },
                  color = Color.White.copy(alpha = 0.85f),
                  fontSize = 11.sp,
                  maxLines = 1
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                  text = "₹${productPrice} • ${productTitle.ifBlank { "Featured Product" }}",
                  color = Color.White,
                  fontSize = 11.sp,
                  fontWeight = FontWeight.SemiBold
                )
              }
            }
          }
        }

        // 1. Reel Headline / Title
        OutlinedTextField(
          value = title,
          onValueChange = { viewModel.adminReelTitle.value = it },
          label = { Text("Reel Headline / Title *") },
          placeholder = { Text("e.g. Fresh Farm Milk / Weekend Mango Fest") },
          modifier = Modifier
            .fillMaxWidth()
            .testTag("admin_reel_title_input"),
          singleLine = true
        )

        // 2. Subtitle / Story Description
        OutlinedTextField(
          value = subtitle,
          onValueChange = { viewModel.adminReelSubtitle.value = it },
          label = { Text("Story Description / Tagline") },
          placeholder = { Text("e.g. Directly from local dairy farms at 5 AM") },
          modifier = Modifier.fillMaxWidth(),
          maxLines = 2
        )

        // 3. Category Selector
        Text("Department / Category:", style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold, color = TextSecondary)
        Row(
          modifier = Modifier
            .fillMaxWidth()
            .horizontalScroll(rememberScrollState()),
          horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
          presetCategories.forEach { cat ->
            FilterChip(
              selected = category == cat,
              onClick = { viewModel.adminReelCategory.value = cat },
              label = { Text(cat, fontSize = 12.sp) },
              colors = FilterChipDefaults.filterChipColors(
                selectedContainerColor = TerracottaPrimary,
                selectedLabelColor = Color.White
              )
            )
          }
        }

        // 4. Offer Badge Selector
        Text("Offer Tag Badge:", style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold, color = TextSecondary)
        Row(
          modifier = Modifier
            .fillMaxWidth()
            .horizontalScroll(rememberScrollState()),
          horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
          presetOffers.forEach { off ->
            FilterChip(
              selected = offerText == off,
              onClick = { viewModel.adminReelOfferText.value = off },
              label = { Text(off, fontSize = 11.sp) },
              colors = FilterChipDefaults.filterChipColors(
                selectedContainerColor = Color(0xFFFBBF24),
                selectedLabelColor = Color(0xFF0F172A)
              )
            )
          }
        }

        // Custom Offer Text Input
        OutlinedTextField(
          value = offerText,
          onValueChange = { viewModel.adminReelOfferText.value = it },
          label = { Text("Custom Offer Badge Text") },
          modifier = Modifier.fillMaxWidth(),
          singleLine = true
        )

        // 5. Emoji & Photo Selector
        Text("Icon Emoji or Custom Photo:", style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold, color = TextSecondary)
        Row(
          modifier = Modifier
            .fillMaxWidth()
            .horizontalScroll(rememberScrollState()),
          horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
          presetEmojis.forEach { em ->
            Surface(
              shape = CircleShape,
              color = if (emoji == em && customImageUri == null) TerracottaPrimary.copy(alpha = 0.2f) else SandSurfaceVariant,
              border = if (emoji == em && customImageUri == null) androidx.compose.foundation.BorderStroke(2.dp, TerracottaPrimary) else null,
              modifier = Modifier
                .size(38.dp)
                .clickable {
                  viewModel.adminReelEmoji.value = em
                  viewModel.adminReelCustomImageUri.value = null
                }
            ) {
              Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text(em, fontSize = 18.sp)
              }
            }
          }
        }

        // Photo Upload Button
        Row(
          modifier = Modifier.fillMaxWidth(),
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.SpaceBetween
        ) {
          OutlinedButton(
            onClick = { showReelImagePickerSheet = true },
            shape = RoundedCornerShape(8.dp)
          ) {
            Icon(Icons.Default.AddPhotoAlternate, contentDescription = null, modifier = Modifier.size(16.dp))
            Spacer(modifier = Modifier.width(6.dp))
            Text(if (customImageUri != null) "Change Photo" else "Upload Custom Photo", fontSize = 12.sp)
          }

          if (customImageUri != null) {
            TextButton(
              onClick = { viewModel.adminReelCustomImageUri.value = null }
            ) {
              Text("Remove Photo", color = Color(0xFFC62828), fontSize = 12.sp)
            }
          }
        }

        // 6. Gradient Color Theme Picker
        Text("Background Color Palette:", style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold, color = TextSecondary)
        Row(
          modifier = Modifier
            .fillMaxWidth()
            .horizontalScroll(rememberScrollState()),
          horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
          reelGradientPresets.forEachIndexed { idx, preset ->
            Column(
              horizontalAlignment = Alignment.CenterHorizontally,
              modifier = Modifier.clickable { viewModel.adminReelGradientIndex.value = idx }
            ) {
              Box(
                modifier = Modifier
                  .size(42.dp)
                  .clip(CircleShape)
                  .background(Brush.linearGradient(preset.colors))
                  .border(
                    width = if (gradientIdx == idx) 3.dp else 1.dp,
                    color = if (gradientIdx == idx) Color.Black else Color.Transparent,
                    shape = CircleShape
                  )
              )
              Spacer(modifier = Modifier.height(2.dp))
              Text(
                text = preset.name,
                fontSize = 9.sp,
                fontWeight = if (gradientIdx == idx) FontWeight.Bold else FontWeight.Normal,
                color = if (gradientIdx == idx) TerracottaPrimary else TextSecondary
              )
            }
          }
        }

        // 7. Linked Product Details for Add to Cart
        Text("Featured Product Link (for customer add-to-cart):", style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold, color = TextSecondary)
        OutlinedTextField(
          value = productTitle,
          onValueChange = { viewModel.adminReelProductTitle.value = it },
          label = { Text("Featured Product Title *") },
          placeholder = { Text("e.g. Aavin Fresh Cow Milk (500ml)") },
          modifier = Modifier.fillMaxWidth(),
          singleLine = true
        )

        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
          OutlinedTextField(
            value = productPrice,
            onValueChange = { viewModel.adminReelProductPrice.value = it },
            label = { Text("Deal Price (₹) *") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.weight(1f),
            singleLine = true
          )

          OutlinedTextField(
            value = productOriginalPrice,
            onValueChange = { viewModel.adminReelProductOriginalPrice.value = it },
            label = { Text("MRP Original (₹)") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.weight(1f),
            singleLine = true
          )
        }
      }

      if (showReelImagePickerSheet) {
        ImagePickerBottomSheet(
          title = "Select Reel Story Photo",
          currentImage = customImageUri,
          onImageSelected = { selected ->
            viewModel.adminReelCustomImageUri.value = selected
            showReelImagePickerSheet = false
          },
          onDismiss = { showReelImagePickerSheet = false }
        )
      }
    },
    confirmButton = {
      Button(
        onClick = {
          val success = viewModel.saveReelFromAdmin()
          if (success) {
            onSaved()
          }
        },
        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFE11D48)),
        modifier = Modifier.testTag("admin_reel_save_btn")
      ) {
        Icon(Icons.Default.Send, contentDescription = null, modifier = Modifier.size(16.dp))
        Spacer(modifier = Modifier.width(6.dp))
        Text(if (editingId != null) "Update Reel" else "Publish Reel 🚀", fontWeight = FontWeight.Bold)
      }
    },
    dismissButton = {
      TextButton(onClick = onDismiss) {
        Text("Cancel")
      }
    }
  )
}

// -------------------------------------------------------------
// TAB 2: CATEGORIES & PHOTO MANAGEMENT (ADMIN EXCLUSIVE)
// -------------------------------------------------------------
@Composable
private fun AdminCategoriesTab(
  categories: List<SupermarketCategory>,
  onEditPhoto: (SupermarketCategory) -> Unit,
  onAddNewCategory: () -> Unit
) {
  Column(modifier = Modifier.fillMaxSize()) {
    // Header & Add Category Button
    Row(
      modifier = Modifier.fillMaxWidth(),
      horizontalArrangement = Arrangement.SpaceBetween,
      verticalAlignment = Alignment.CenterVertically
    ) {
      Column {
        Text("Department Photos & Categories", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
        Text("Manage banners and photos for each grocery section", style = MaterialTheme.typography.bodySmall, color = TextSecondary)
      }

      Button(
        onClick = onAddNewCategory,
        colors = ButtonDefaults.buttonColors(containerColor = TerracottaPrimary),
        shape = RoundedCornerShape(10.dp)
      ) {
        Icon(Icons.Default.Add, contentDescription = null, modifier = Modifier.size(16.dp))
        Spacer(modifier = Modifier.width(4.dp))
        Text("Add Dept", fontSize = 12.sp, fontWeight = FontWeight.Bold)
      }
    }

    Spacer(modifier = Modifier.height(12.dp))

    LazyColumn(
      verticalArrangement = Arrangement.spacedBy(10.dp),
      modifier = Modifier.fillMaxSize()
    ) {
      items(categories, key = { it.id }) { cat ->
        Card(
          modifier = Modifier.fillMaxWidth(),
          shape = RoundedCornerShape(12.dp),
          colors = CardDefaults.cardColors(containerColor = SandSurface),
          elevation = CardDefaults.cardElevation(1.dp)
        ) {
          Row(
            modifier = Modifier
              .fillMaxWidth()
              .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
          ) {
            // Category Photo / Icon
            Box(
              modifier = Modifier
                .size(56.dp)
                .clip(RoundedCornerShape(8.dp))
                .background(
                  Brush.linearGradient(
                    colors = if (cat.gradientColors.isNotEmpty()) cat.gradientColors else listOf(Color(0xFFE8F5E9), Color(0xFFC8E6C9))
                  )
                ),
              contentAlignment = Alignment.Center
            ) {
              val uri = cat.customImageUri
              if (uri != null) {
                if (uri.startsWith("theme://")) {
                  SupermarketProductIllustration(themeKey = uri.removePrefix("theme://"), modifier = Modifier.fillMaxSize())
                } else {
                  AsyncImage(model = uri, contentDescription = cat.title, contentScale = ContentScale.Crop, modifier = Modifier.fillMaxSize())
                }
              } else {
                Text(cat.iconEmoji, fontSize = 26.sp)
              }
            }

            Spacer(modifier = Modifier.width(12.dp))

            Column(modifier = Modifier.weight(1f)) {
              Text(
                text = cat.title,
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold,
                color = TextPrimary
              )
              Text(
                text = cat.subtitles,
                style = MaterialTheme.typography.labelSmall,
                color = TextSecondary,
                fontSize = 11.sp,
                maxLines = 1
              )
              if (cat.customImageUri != null) {
                Text(
                  text = "Custom Photo Attached ✓",
                  style = MaterialTheme.typography.labelSmall,
                  color = SuccessGreen,
                  fontSize = 10.sp,
                  fontWeight = FontWeight.SemiBold
                )
              }
            }

            OutlinedButton(
              onClick = { onEditPhoto(cat) },
              shape = RoundedCornerShape(8.dp),
              contentPadding = androidx.compose.foundation.layout.PaddingValues(horizontal = 10.dp, vertical = 6.dp)
            ) {
              Icon(Icons.Default.CameraAlt, contentDescription = null, modifier = Modifier.size(14.dp), tint = TerracottaPrimary)
              Spacer(modifier = Modifier.width(4.dp))
              Text("Change Photo", fontSize = 11.sp, color = TerracottaPrimary, fontWeight = FontWeight.Bold)
            }
          }
        }
      }
    }
  }
}

// -------------------------------------------------------------
// TAB 1: LIVE ORDERS CONTROLLER
// -------------------------------------------------------------
@Composable
private fun AdminOrdersTab(
  orders: List<OrderEntity>,
  onAdvanceStatus: (OrderEntity, Int, String, Float, String, Int) -> Unit,
  onEditDriver: (OrderEntity) -> Unit,
  onDeleteOrder: (String) -> Unit
) {
  if (orders.isEmpty()) {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
      Text("No customer orders recorded yet.", color = TextSecondary)
    }
    return
  }

  LazyColumn(
    verticalArrangement = Arrangement.spacedBy(12.dp),
    modifier = Modifier.fillMaxSize()
  ) {
    items(orders, key = { it.orderId }) { order ->
      Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = SandSurface),
        elevation = CardDefaults.cardElevation(1.dp)
      ) {
        Column(modifier = Modifier.padding(14.dp)) {
          // Top Row: Order ID & Amount
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
          ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
              Box(
                modifier = Modifier
                  .size(28.dp)
                  .clip(CircleShape)
                  .background(TerracottaContainer),
                contentAlignment = Alignment.Center
              ) {
                Icon(Icons.Default.ShoppingBag, contentDescription = null, tint = TerracottaPrimary, modifier = Modifier.size(16.dp))
              }
              Spacer(modifier = Modifier.width(8.dp))
              Text(text = "Order #${order.orderId}", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
            }

            val totalFormatted = if (order.totalAmount % 1.0 == 0.0) "${order.totalAmount.toInt()}" else String.format("%.2f", order.totalAmount)
            Text(
              text = "₹$totalFormatted",
              style = MaterialTheme.typography.titleMedium,
              fontWeight = FontWeight.Bold,
              color = TerracottaDark
            )
          }

          Spacer(modifier = Modifier.height(6.dp))

          // Customer & Location
          Text(
            text = "Customer: ${order.shippingName} • 📍 ${order.shippingAddress}",
            style = MaterialTheme.typography.bodySmall,
            color = TextSecondary,
            maxLines = 1
          )

          // Items summary
          Text(
            text = "Items: ${order.itemsSummary}",
            style = MaterialTheme.typography.labelSmall,
            color = TextMuted,
            fontSize = 11.sp
          )

          Spacer(modifier = Modifier.height(10.dp))

          // Status & Courier Strip
          Surface(
            shape = RoundedCornerShape(8.dp),
            color = SandSurfaceVariant,
            modifier = Modifier.fillMaxWidth()
          ) {
            Row(
              modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
              horizontalArrangement = Arrangement.SpaceBetween,
              verticalAlignment = Alignment.CenterVertically
            ) {
              Text(
                text = "Status: ${order.status}",
                style = MaterialTheme.typography.labelSmall,
                fontWeight = FontWeight.Bold,
                color = TerracottaDark
              )
              Text(
                text = "Courier: ${order.courierDriverName}",
                style = MaterialTheme.typography.labelSmall,
                color = TextSecondary
              )
            }
          }

          Spacer(modifier = Modifier.height(10.dp))

          // Advance Status Buttons Row
          Text(text = "Advance Order Milestones:", style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold, color = TextSecondary)
          Spacer(modifier = Modifier.height(6.dp))

          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(4.dp)
          ) {
            StatusQuickButton(
              label = "Confirmed",
              isSelected = order.statusCode == 1,
              onClick = { onAdvanceStatus(order, 1, "Order Confirmed & Payment Verified", 0.25f, "Central Supermarket Warehouse", 45) },
              modifier = Modifier.weight(1f)
            )
            StatusQuickButton(
              label = "Packing",
              isSelected = order.statusCode == 2,
              onClick = { onAdvanceStatus(order, 2, "Fresh Produce Packed & Quality Checked", 0.50f, "Distribution Hub Station 4", 25) },
              modifier = Modifier.weight(1f)
            )
            StatusQuickButton(
              label = "Out 🛵",
              isSelected = order.statusCode == 3,
              onClick = { onAdvanceStatus(order, 3, "Out for Delivery with Courier", 0.80f, "Entering Customer Neighborhood", 10) },
              modifier = Modifier.weight(1f)
            )
            StatusQuickButton(
              label = "Delivered",
              isSelected = order.statusCode == 4,
              onClick = { onAdvanceStatus(order, 4, "Delivered to Customer Doorstep", 1.0f, "Customer Address Delivered", 0) },
              modifier = Modifier.weight(1f)
            )
          }

          Spacer(modifier = Modifier.height(8.dp))

          // Edit Courier / Delete
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.End,
            verticalAlignment = Alignment.CenterVertically
          ) {
            TextButton(onClick = { onEditDriver(order) }) {
              Icon(Icons.Default.DeliveryDining, contentDescription = null, modifier = Modifier.size(16.dp))
              Spacer(modifier = Modifier.width(4.dp))
              Text("Assign Driver", fontSize = 12.sp)
            }

            TextButton(
              onClick = { onDeleteOrder(order.orderId) },
              colors = ButtonDefaults.textButtonColors(contentColor = Color(0xFFC62828))
            ) {
              Icon(Icons.Default.Delete, contentDescription = null, modifier = Modifier.size(16.dp))
              Spacer(modifier = Modifier.width(4.dp))
              Text("Cancel Order", fontSize = 12.sp)
            }
          }
        }
      }
    }
  }
}

@Composable
private fun StatusQuickButton(
  label: String,
  isSelected: Boolean,
  onClick: () -> Unit,
  modifier: Modifier = Modifier
) {
  Button(
    onClick = onClick,
    modifier = modifier.height(34.dp),
    shape = RoundedCornerShape(6.dp),
    contentPadding = androidx.compose.foundation.layout.PaddingValues(horizontal = 2.dp, vertical = 0.dp),
    colors = ButtonDefaults.buttonColors(
      containerColor = if (isSelected) TerracottaPrimary else SandSurfaceVariant,
      contentColor = if (isSelected) Color.White else TextPrimary
    ),
    border = if (isSelected) null else androidx.compose.foundation.BorderStroke(0.5.dp, SandBorder)
  ) {
    Text(text = label, fontSize = 10.sp, fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal)
  }
}

// -------------------------------------------------------------
// TAB 2: CUSTOMERS & MORE CLUB EDITOR
// -------------------------------------------------------------
@Composable
private fun AdminCustomersTab(
  customers: List<CustomerUserEntity>,
  onEditCustomer: (CustomerUserEntity) -> Unit,
  onDeleteCustomer: (String) -> Unit
) {
  LazyColumn(
    verticalArrangement = Arrangement.spacedBy(10.dp),
    modifier = Modifier.fillMaxSize()
  ) {
    items(customers, key = { it.userId }) { cust ->
      Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = SandSurface),
        elevation = CardDefaults.cardElevation(1.dp)
      ) {
        Row(
          modifier = Modifier
            .fillMaxWidth()
            .padding(14.dp),
          verticalAlignment = Alignment.CenterVertically
        ) {
          Box(
            modifier = Modifier
              .size(44.dp)
              .clip(CircleShape)
              .background(TerracottaContainer),
            contentAlignment = Alignment.Center
          ) {
            Text(
              text = cust.fullName.split(" ").mapNotNull { it.firstOrNull()?.toString() }.take(2).joinToString("").ifBlank { "C" },
              fontWeight = FontWeight.Bold,
              color = TerracottaDark
            )
          }

          Spacer(modifier = Modifier.width(12.dp))

          Column(modifier = Modifier.weight(1f)) {
            Text(text = cust.fullName, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
            Text(text = "${cust.email} • ${cust.phoneNumber}", style = MaterialTheme.typography.labelSmall, color = TextSecondary, fontSize = 11.sp)

            Spacer(modifier = Modifier.height(4.dp))

            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
              Surface(
                shape = RoundedCornerShape(4.dp),
                color = AmberContainer
              ) {
                Text(
                  text = cust.membershipTier,
                  style = MaterialTheme.typography.labelSmall,
                  fontWeight = FontWeight.Bold,
                  color = AmberTertiary,
                  fontSize = 10.sp,
                  modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                )
              }

              Surface(
                shape = RoundedCornerShape(4.dp),
                color = SageContainer
              ) {
                Text(
                  text = "${cust.rewardPoints} Pts",
                  style = MaterialTheme.typography.labelSmall,
                  fontWeight = FontWeight.Bold,
                  color = SageSecondary,
                  fontSize = 10.sp,
                  modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                )
              }
            }
          }

          Row {
            IconButton(onClick = { onEditCustomer(cust) }) {
              Icon(Icons.Default.Edit, contentDescription = "Edit", tint = TerracottaPrimary)
            }
            IconButton(onClick = { onDeleteCustomer(cust.userId) }) {
              Icon(Icons.Default.Delete, contentDescription = "Delete", tint = Color(0xFFC62828))
            }
          }
        }
      }
    }
  }
}

// -------------------------------------------------------------
// TAB 3: BROADCAST NOTIFICATIONS DISPATCHER
// -------------------------------------------------------------
@Composable
private fun AdminBroadcastTab(
  viewModel: ArtisanViewModel
) {
  val title by viewModel.adminBroadcastTitle.collectAsState()
  val body by viewModel.adminBroadcastBody.collectAsState()
  val type by viewModel.adminBroadcastType.collectAsState()

  Column(
    modifier = Modifier
      .fillMaxSize()
      .verticalScroll(rememberScrollState())
  ) {
    Card(
      modifier = Modifier.fillMaxWidth(),
      shape = RoundedCornerShape(14.dp),
      colors = CardDefaults.cardColors(containerColor = SandSurface),
      elevation = CardDefaults.cardElevation(2.dp)
    ) {
      Column(modifier = Modifier.padding(16.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
          Box(
            modifier = Modifier
              .size(36.dp)
              .clip(CircleShape)
              .background(AmberContainer),
            contentAlignment = Alignment.Center
          ) {
            Icon(Icons.Default.Campaign, contentDescription = null, tint = AmberTertiary, modifier = Modifier.size(20.dp))
          }
          Spacer(modifier = Modifier.width(10.dp))
          Column {
            Text(text = "Broadcast Push Alert", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            Text(text = "Dispatches immediate pop-up notification to all customer apps", style = MaterialTheme.typography.labelSmall, color = TextSecondary)
          }
        }

        Spacer(modifier = Modifier.height(14.dp))

        // Preset Templates
        Text(text = "Quick Alert Templates:", style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold, color = TextSecondary)
        Spacer(modifier = Modifier.height(6.dp))
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
          OutlinedButton(
            onClick = {
              viewModel.adminBroadcastTitle.value = "⚡ Super Weekend Flash Sale 20% Off"
              viewModel.adminBroadcastBody.value = "Grab fresh organic avocados, farm milk, and sourdough bread at instant 20% discount!"
              viewModel.adminBroadcastType.value = "PROMO"
            },
            modifier = Modifier.weight(1f),
            shape = RoundedCornerShape(8.dp)
          ) {
            Text("Weekend Sale", fontSize = 10.sp)
          }

          OutlinedButton(
            onClick = {
              viewModel.adminBroadcastTitle.value = "🥦 Fresh Morning Harvest Restocked!"
              viewModel.adminBroadcastBody.value = "100% Organic Strawberries and Crisp Spinach just arrived from local family farms."
              viewModel.adminBroadcastType.value = "ANNOUNCEMENT"
            },
            modifier = Modifier.weight(1f),
            shape = RoundedCornerShape(8.dp)
          ) {
            Text("Fresh Harvest", fontSize = 10.sp)
          }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Title Input
        OutlinedTextField(
          value = title,
          onValueChange = { viewModel.adminBroadcastTitle.value = it },
          label = { Text("Notification Title") },
          singleLine = true,
          modifier = Modifier.fillMaxWidth(),
          shape = RoundedCornerShape(10.dp)
        )

        Spacer(modifier = Modifier.height(8.dp))

        // Message Body
        OutlinedTextField(
          value = body,
          onValueChange = { viewModel.adminBroadcastBody.value = it },
          label = { Text("Notification Body Text") },
          modifier = Modifier.fillMaxWidth(),
          minLines = 3,
          shape = RoundedCornerShape(10.dp)
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Send Button
        Button(
          onClick = { viewModel.broadcastAdminNotification() },
          modifier = Modifier
            .fillMaxWidth()
            .height(48.dp)
            .testTag("admin_send_broadcast_btn"),
          shape = RoundedCornerShape(10.dp),
          colors = ButtonDefaults.buttonColors(containerColor = TerracottaPrimary)
        ) {
          Icon(Icons.Default.Send, contentDescription = null, modifier = Modifier.size(18.dp))
          Spacer(modifier = Modifier.width(8.dp))
          Text("Send Live Push Broadcast 📢", fontWeight = FontWeight.Bold)
        }
      }
    }
  }
}

// -------------------------------------------------------------
// TAB 4: STORE ANALYTICS & INVENTORY HEALTH
// -------------------------------------------------------------
@Composable
private fun AdminAnalyticsTab(
  products: List<ProductEntity>,
  orders: List<OrderEntity>,
  customers: List<CustomerUserEntity>
) {
  val totalSalesRevenue = orders.sumOf { it.totalAmount }
  val totalStockUnits = products.sumOf { it.stockQuantity }

  Column(
    modifier = Modifier
      .fillMaxSize()
      .verticalScroll(rememberScrollState())
  ) {
    Card(
      modifier = Modifier.fillMaxWidth(),
      shape = RoundedCornerShape(14.dp),
      colors = CardDefaults.cardColors(containerColor = SandSurface),
      elevation = CardDefaults.cardElevation(2.dp)
    ) {
      Column(modifier = Modifier.padding(16.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
          Icon(Icons.Default.TrendingUp, contentDescription = null, tint = TerracottaPrimary, modifier = Modifier.size(24.dp))
          Spacer(modifier = Modifier.width(8.dp))
          Text(text = "Store Performance Overview", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
        }

        Spacer(modifier = Modifier.height(14.dp))

        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
          Surface(
            shape = RoundedCornerShape(10.dp),
            color = SageContainer,
            modifier = Modifier.weight(1f)
          ) {
            Column(modifier = Modifier.padding(12.dp)) {
              Text(text = "Total Gross Sales", style = MaterialTheme.typography.labelSmall, color = SageSecondary, fontWeight = FontWeight.Bold)
              val salesFormatted = if (totalSalesRevenue % 1.0 == 0.0) "${totalSalesRevenue.toInt()}" else String.format("%.2f", totalSalesRevenue)
              Text(text = "₹$salesFormatted", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold, color = TerracottaDark)
            }
          }

          Surface(
            shape = RoundedCornerShape(10.dp),
            color = SandSurfaceVariant,
            modifier = Modifier.weight(1f)
          ) {
            Column(modifier = Modifier.padding(12.dp)) {
              Text(text = "Total Stock Units", style = MaterialTheme.typography.labelSmall, color = TextSecondary, fontWeight = FontWeight.Bold)
              Text(text = "$totalStockUnits Units", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold, color = TextPrimary)
            }
          }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(text = "Category Inventory Breakdown", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(8.dp))

        val categories = products.groupBy { it.category }
        categories.forEach { (cat, list) ->
          Row(
            modifier = Modifier
              .fillMaxWidth()
              .padding(vertical = 4.dp),
            horizontalArrangement = Arrangement.SpaceBetween
          ) {
            Text(text = cat, style = MaterialTheme.typography.bodySmall, color = TextPrimary)
            Text(text = "${list.size} products • ${list.sumOf { it.stockQuantity }} units", style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold, color = TerracottaDark)
          }
          HorizontalDivider(color = SandBorder, thickness = 0.5.dp)
        }
      }
    }
  }
}

// -------------------------------------------------------------
// PRODUCT EDIT & ADD DIALOG
// -------------------------------------------------------------
@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun AdminProductEditDialog(
  viewModel: ArtisanViewModel,
  onDismiss: () -> Unit,
  onSaved: () -> Unit
) {
  val editingId by viewModel.adminEditingProductId.collectAsState()
  val title by viewModel.adminProductTitle.collectAsState()
  val category by viewModel.adminProductCategory.collectAsState()
  val price by viewModel.adminProductPrice.collectAsState()
  val origPrice by viewModel.adminProductOriginalPrice.collectAsState()
  val stock by viewModel.adminProductStock.collectAsState()
  val artisan by viewModel.adminProductArtisan.collectAsState()
  val origin by viewModel.adminProductOrigin.collectAsState()
  val desc by viewModel.adminProductDesc.collectAsState()
  val materials by viewModel.adminProductMaterials.collectAsState()
  val dimensions by viewModel.adminProductDimensions.collectAsState()
  val craftTechnique by viewModel.adminProductCraftTechnique.collectAsState()
  val themeKey by viewModel.adminProductImageThemeKey.collectAsState()
  val featured by viewModel.adminProductFeatured.collectAsState()
  val message by viewModel.adminProductFormMessage.collectAsState()

  val categoryOptions = listOf("Fresh Produce", "Dairy & Eggs", "Bakery & Grains", "Beverages & Pantry", "Gourmet Essentials", "Snacks & Delights")
  val themeKeyOptions = listOf("pottery_mug", "leather_journal", "scented_candle", "macrame_hanging", "wooden_bowl", "silver_pendant", "ceramic_vase")
  var categoryExpanded by remember { mutableStateOf(false) }
  var themeKeyExpanded by remember { mutableStateOf(false) }

  AlertDialog(
    onDismissRequest = onDismiss,
    title = {
      Text(
        text = if (editingId != null) "Edit Product #$editingId" else "Add New Catalog Product",
        fontWeight = FontWeight.Bold
      )
    },
    text = {
      Column(
        modifier = Modifier
          .fillMaxWidth()
          .verticalScroll(rememberScrollState())
      ) {
        message?.let { msg ->
          Text(text = msg, color = Color.Red, style = MaterialTheme.typography.labelSmall, modifier = Modifier.padding(bottom = 6.dp))
        }

        // Title
        OutlinedTextField(
          value = title,
          onValueChange = { viewModel.adminProductTitle.value = it },
          label = { Text("Product Title *") },
          singleLine = true,
          modifier = Modifier.fillMaxWidth().testTag("admin_prod_title_input")
        )

        Spacer(modifier = Modifier.height(8.dp))

        // Category Dropdown
        ExposedDropdownMenuBox(
          expanded = categoryExpanded,
          onExpandedChange = { categoryExpanded = !categoryExpanded }
        ) {
          OutlinedTextField(
            value = category,
            onValueChange = {},
            readOnly = true,
            label = { Text("Category") },
            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = categoryExpanded) },
            modifier = Modifier.fillMaxWidth().menuAnchor()
          )
          ExposedDropdownMenu(
            expanded = categoryExpanded,
            onDismissRequest = { categoryExpanded = false }
          ) {
            categoryOptions.forEach { option ->
              DropdownMenuItem(
                text = { Text(option) },
                onClick = {
                  viewModel.adminProductCategory.value = option
                  categoryExpanded = false
                }
              )
            }
          }
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Price & Original Price
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
          OutlinedTextField(
            value = price,
            onValueChange = { viewModel.adminProductPrice.value = it },
            label = { Text("Sale Price (₹) *") },
            modifier = Modifier.weight(1f),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal)
          )
          OutlinedTextField(
            value = origPrice,
            onValueChange = { viewModel.adminProductOriginalPrice.value = it },
            label = { Text("Orig Price (₹)") },
            modifier = Modifier.weight(1f),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal)
          )
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Stock Quantity & Featured Toggle
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
          OutlinedTextField(
            value = stock,
            onValueChange = { viewModel.adminProductStock.value = it },
            label = { Text("Stock Quantity *") },
            modifier = Modifier.weight(1f),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
          )

          Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.weight(1f)) {
            Checkbox(
              checked = featured,
              onCheckedChange = { viewModel.adminProductFeatured.value = it }
            )
            Text(text = "Featured Item", style = MaterialTheme.typography.bodySmall)
          }
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Farm / Brand Name & Origin
        OutlinedTextField(
          value = artisan,
          onValueChange = { viewModel.adminProductArtisan.value = it },
          label = { Text("Farm / Brand Partner") },
          singleLine = true,
          modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
          value = origin,
          onValueChange = { viewModel.adminProductOrigin.value = it },
          label = { Text("Origin / Region") },
          singleLine = true,
          modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        // Description
        OutlinedTextField(
          value = desc,
          onValueChange = { viewModel.adminProductDesc.value = it },
          label = { Text("Product Description") },
          modifier = Modifier.fillMaxWidth(),
          minLines = 2
        )

        Spacer(modifier = Modifier.height(8.dp))

        // Materials & Dimensions
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
          OutlinedTextField(
            value = materials,
            onValueChange = { viewModel.adminProductMaterials.value = it },
            label = { Text("Materials / Ingredients") },
            modifier = Modifier.weight(1f),
            singleLine = true
          )
          OutlinedTextField(
            value = dimensions,
            onValueChange = { viewModel.adminProductDimensions.value = it },
            label = { Text("Dimensions / Size") },
            modifier = Modifier.weight(1f),
            singleLine = true
          )
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Craft Technique
        OutlinedTextField(
          value = craftTechnique,
          onValueChange = { viewModel.adminProductCraftTechnique.value = it },
          label = { Text("Craft Technique / Method") },
          singleLine = true,
          modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(10.dp))

        // Product Photo & Custom Image Section (Admin Only)
        val customImageUri by viewModel.adminProductCustomImageUri.collectAsState()
        var showPhotoPickerInDialog by remember { mutableStateOf(false) }

        Text(text = "Product Photo (Admin Exclusive)", style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(4.dp))
        
        Card(
          shape = RoundedCornerShape(10.dp),
          colors = CardDefaults.cardColors(containerColor = SandSurfaceVariant),
          modifier = Modifier.fillMaxWidth()
        ) {
          Row(
            modifier = Modifier.padding(10.dp),
            verticalAlignment = Alignment.CenterVertically
          ) {
            Box(
              modifier = Modifier
                .size(60.dp)
                .clip(RoundedCornerShape(8.dp))
                .background(SandSurface),
              contentAlignment = Alignment.Center
            ) {
              if (customImageUri != null) {
                if (customImageUri!!.startsWith("theme://")) {
                  SupermarketProductIllustration(themeKey = customImageUri!!.removePrefix("theme://"), modifier = Modifier.fillMaxSize())
                } else {
                  AsyncImage(
                    model = customImageUri,
                    contentDescription = null,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                  )
                }
              } else {
                ProductIllustrationBox(
                  themeKey = themeKey,
                  badgeText = null,
                  modifier = Modifier.fillMaxSize()
                )
              }
            }

            Spacer(modifier = Modifier.width(12.dp))

            Column(modifier = Modifier.weight(1f)) {
              Button(
                onClick = { showPhotoPickerInDialog = true },
                colors = ButtonDefaults.buttonColors(containerColor = TerracottaPrimary),
                shape = RoundedCornerShape(8.dp),
                contentPadding = androidx.compose.foundation.layout.PaddingValues(horizontal = 10.dp, vertical = 6.dp)
              ) {
                Icon(Icons.Default.AddPhotoAlternate, contentDescription = null, modifier = Modifier.size(16.dp))
                Spacer(modifier = Modifier.width(4.dp))
                Text(if (customImageUri != null) "Change Photo" else "Add Photo", fontSize = 11.sp, fontWeight = FontWeight.Bold)
              }

              if (customImageUri != null) {
                Spacer(modifier = Modifier.height(4.dp))
                TextButton(
                  onClick = { viewModel.adminProductCustomImageUri.value = null },
                  contentPadding = androidx.compose.foundation.layout.PaddingValues(horizontal = 4.dp, vertical = 2.dp)
                ) {
                  Text("Remove Custom Photo", fontSize = 10.sp, color = Color(0xFFC62828))
                }
              }
            }
          }
        }

        if (showPhotoPickerInDialog) {
          ImagePickerBottomSheet(
            title = "Select Product Photo",
            currentImage = customImageUri,
            onImageSelected = { selected ->
              viewModel.adminProductCustomImageUri.value = selected
              showPhotoPickerInDialog = false
            },
            onDismiss = { showPhotoPickerInDialog = false }
          )
        }

        Spacer(modifier = Modifier.height(10.dp))

        // Image Theme Key Dropdown
        ExposedDropdownMenuBox(
          expanded = themeKeyExpanded,
          onExpandedChange = { themeKeyExpanded = !themeKeyExpanded }
        ) {
          OutlinedTextField(
            value = themeKey,
            onValueChange = {},
            readOnly = true,
            label = { Text("Fallback Artisan Theme Illustration") },
            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = themeKeyExpanded) },
            modifier = Modifier.fillMaxWidth().menuAnchor()
          )
          ExposedDropdownMenu(
            expanded = themeKeyExpanded,
            onDismissRequest = { themeKeyExpanded = false }
          ) {
            themeKeyOptions.forEach { option ->
              DropdownMenuItem(
                text = { Text(option) },
                onClick = {
                  viewModel.adminProductImageThemeKey.value = option
                  themeKeyExpanded = false
                }
              )
            }
          }
        }
      }
    },
    confirmButton = {
      Button(
        onClick = {
          val success = viewModel.saveProductFromAdmin()
          if (success) {
            onSaved()
          }
        },
        colors = ButtonDefaults.buttonColors(containerColor = TerracottaPrimary),
        modifier = Modifier.testTag("admin_save_product_btn")
      ) {
        Icon(Icons.Default.Save, contentDescription = null, modifier = Modifier.size(16.dp))
        Spacer(modifier = Modifier.width(6.dp))
        Text(if (editingId != null) "Update Product" else "Create Product")
      }
    },
    dismissButton = {
      TextButton(onClick = onDismiss) {
        Text("Cancel")
      }
    }
  )
}

@Composable
private fun AdminMetricPill(
  label: String,
  value: String,
  icon: ImageVector,
  isAlert: Boolean = false,
  modifier: Modifier = Modifier
) {
  Surface(
    shape = RoundedCornerShape(8.dp),
    color = if (isAlert) Color(0xFFD32F2F) else Color(0x33FFFFFF),
    modifier = modifier
  ) {
    Column(
      modifier = Modifier.padding(horizontal = 6.dp, vertical = 6.dp),
      horizontalAlignment = Alignment.CenterHorizontally
    ) {
      Row(verticalAlignment = Alignment.CenterVertically) {
        Icon(icon, contentDescription = null, tint = Color.White, modifier = Modifier.size(12.dp))
        Spacer(modifier = Modifier.width(3.dp))
        Text(text = value, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold, color = Color.White)
      }
      Text(text = label, style = MaterialTheme.typography.labelSmall, fontSize = 9.sp, color = Color(0xFFE0E0E0))
    }
  }
}
