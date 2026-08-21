package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.LocalOffer
import androidx.compose.material.icons.filled.ReceiptLong
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.outlined.LocalOffer
import androidx.compose.material.icons.outlined.ReceiptLong
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.launch
import com.example.ui.AppTab
import com.example.ui.ArtisanViewModel
import com.example.ui.components.AdminLoginDialog
import com.example.ui.components.PushNotificationBanner
import com.example.ui.components.SupermarketDrawerContent
import com.example.ui.screens.AdminAuthScreen
import com.example.ui.screens.AdminDashboardScreen
import com.example.ui.screens.CartScreen
import com.example.ui.screens.CheckoutScreen
import com.example.ui.screens.CustomerAccountScreen
import com.example.ui.screens.DealsScreen
import com.example.ui.screens.NotificationScreen
import com.example.ui.screens.OrderTrackingScreen
import com.example.ui.screens.ProductDetailScreen
import com.example.ui.screens.ShopScreen
import com.example.ui.screens.WishlistScreen
import com.example.ui.theme.ArtisanCraftTheme
import com.example.ui.theme.SageSecondary
import com.example.ui.theme.SandBorder
import com.example.ui.theme.SandSurface
import com.example.ui.theme.SandSurfaceVariant
import com.example.ui.theme.TerracottaDark
import com.example.ui.theme.TerracottaPrimary
import com.example.ui.theme.TextMuted
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary

private val HeaderGreen = Color(0xFF135E35)

class MainActivity : ComponentActivity() {
  private val viewModel: ArtisanViewModel by viewModels()

  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    enableEdgeToEdge()
    setContent {
      ArtisanCraftTheme {
        ArtisanApp(viewModel = viewModel)
      }
    }
  }
}

@Composable
fun ArtisanApp(viewModel: ArtisanViewModel) {
  val currentTab by viewModel.currentTab.collectAsState()
  val selectedProductId by viewModel.selectedProductId.collectAsState()
  val cartItems by viewModel.rawCartItems.collectAsState()
  val unreadNotifs by viewModel.unreadNotificationCount.collectAsState()
  val headsUpNotif by viewModel.headsUpNotification.collectAsState()
  val isAdminMode by viewModel.isAdminMode.collectAsState()
  val isAdminAuthScreenVisible by viewModel.isAdminAuthScreenVisible.collectAsState()
  val showAdminLoginDialog by viewModel.showAdminLoginDialog.collectAsState()

  var isCheckingOut by remember { mutableStateOf(false) }
  val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
  val coroutineScope = rememberCoroutineScope()

  val totalCartQty = cartItems.sumOf { it.quantity }

  ModalNavigationDrawer(
    drawerState = drawerState,
    gesturesEnabled = !isAdminMode && !isAdminAuthScreenVisible && !isCheckingOut && selectedProductId == null,
    drawerContent = {
      SupermarketDrawerContent(
        viewModel = viewModel,
        onCloseDrawer = {
          coroutineScope.launch { drawerState.close() }
        },
        onNavigateToCategory = {
          coroutineScope.launch { drawerState.close() }
        }
      )
    }
  ) {
    Scaffold(
    bottomBar = {
      // Show NavigationBar matching user reference image: Home, Deals, My list, Info, Orders
      if (!isCheckingOut && selectedProductId == null && !isAdminMode && !isAdminAuthScreenVisible) {
        NavigationBar(
          containerColor = SandSurface,
          contentColor = TextPrimary,
          tonalElevation = 8.dp
        ) {
          // Tab 1: Home
          NavigationBarItem(
            selected = currentTab == AppTab.HOME || currentTab == AppTab.SHOP,
            onClick = {
              viewModel.closeCategory()
              viewModel.setTab(AppTab.HOME)
              viewModel.selectProduct(null)
            },
            icon = {
              Icon(
                imageVector = if (currentTab == AppTab.HOME || currentTab == AppTab.SHOP) Icons.Filled.Home else Icons.Outlined.Home,
                contentDescription = "Home"
              )
            },
            label = {
              Text(
                text = "Home",
                style = MaterialTheme.typography.labelSmall,
                fontWeight = if (currentTab == AppTab.HOME || currentTab == AppTab.SHOP) FontWeight.Bold else FontWeight.Normal
              )
            },
            colors = NavigationBarItemDefaults.colors(
              selectedIconColor = HeaderGreen,
              selectedTextColor = HeaderGreen,
              indicatorColor = SandSurfaceVariant
            ),
            modifier = Modifier.testTag("nav_tab_home")
          )

          // Tab 2: Deals
          NavigationBarItem(
            selected = currentTab == AppTab.DEALS,
            onClick = { viewModel.setTab(AppTab.DEALS) },
            icon = {
              Icon(
                imageVector = if (currentTab == AppTab.DEALS) Icons.Filled.LocalOffer else Icons.Outlined.LocalOffer,
                contentDescription = "Deals"
              )
            },
            label = {
              Text(
                text = "Deals",
                style = MaterialTheme.typography.labelSmall,
                fontWeight = if (currentTab == AppTab.DEALS) FontWeight.Bold else FontWeight.Normal
              )
            },
            colors = NavigationBarItemDefaults.colors(
              selectedIconColor = HeaderGreen,
              selectedTextColor = HeaderGreen,
              indicatorColor = SandSurfaceVariant
            ),
            modifier = Modifier.testTag("nav_tab_deals")
          )

          // Tab 3: My List
          NavigationBarItem(
            selected = currentTab == AppTab.MY_LIST,
            onClick = { viewModel.setTab(AppTab.MY_LIST) },
            icon = {
              Icon(
                imageVector = if (currentTab == AppTab.MY_LIST) Icons.Filled.Bookmark else Icons.Outlined.BookmarkBorder,
                contentDescription = "My list"
              )
            },
            label = {
              Text(
                text = "My list",
                style = MaterialTheme.typography.labelSmall,
                fontWeight = if (currentTab == AppTab.MY_LIST) FontWeight.Bold else FontWeight.Normal
              )
            },
            colors = NavigationBarItemDefaults.colors(
              selectedIconColor = HeaderGreen,
              selectedTextColor = HeaderGreen,
              indicatorColor = SandSurfaceVariant
            ),
            modifier = Modifier.testTag("nav_tab_my_list")
          )

          // Tab 4: Info
          NavigationBarItem(
            selected = currentTab == AppTab.INFO || currentTab == AppTab.ACCOUNT,
            onClick = { viewModel.setTab(AppTab.INFO) },
            icon = {
              Icon(
                imageVector = if (currentTab == AppTab.INFO || currentTab == AppTab.ACCOUNT) Icons.Filled.Info else Icons.Outlined.Info,
                contentDescription = "Info"
              )
            },
            label = {
              Text(
                text = "Info",
                style = MaterialTheme.typography.labelSmall,
                fontWeight = if (currentTab == AppTab.INFO || currentTab == AppTab.ACCOUNT) FontWeight.Bold else FontWeight.Normal
              )
            },
            colors = NavigationBarItemDefaults.colors(
              selectedIconColor = HeaderGreen,
              selectedTextColor = HeaderGreen,
              indicatorColor = SandSurfaceVariant
            ),
            modifier = Modifier.testTag("nav_tab_info")
          )

          // Tab 5: Orders Tracking
          NavigationBarItem(
            selected = currentTab == AppTab.ORDERS,
            onClick = { viewModel.setTab(AppTab.ORDERS) },
            icon = {
              Icon(
                imageVector = if (currentTab == AppTab.ORDERS) Icons.Filled.ReceiptLong else Icons.Outlined.ReceiptLong,
                contentDescription = "Orders"
              )
            },
            label = {
              Text(
                text = "Orders",
                style = MaterialTheme.typography.labelSmall,
                fontWeight = if (currentTab == AppTab.ORDERS) FontWeight.Bold else FontWeight.Normal
              )
            },
            colors = NavigationBarItemDefaults.colors(
              selectedIconColor = HeaderGreen,
              selectedTextColor = HeaderGreen,
              indicatorColor = SandSurfaceVariant
            ),
            modifier = Modifier.testTag("nav_tab_orders")
          )
        }
      }
    }
  ) { innerPadding ->
    Box(
      modifier = Modifier
        .fillMaxSize()
        .padding(innerPadding)
    ) {
      // Main screen content router
      when {
        isAdminMode -> {
          AdminDashboardScreen(
            viewModel = viewModel,
            onClose = { viewModel.toggleAdminMode(false) }
          )
        }

        isAdminAuthScreenVisible -> {
          AdminAuthScreen(
            viewModel = viewModel,
            onBack = { viewModel.closeAdminAuthScreen() }
          )
        }

        isCheckingOut -> {
          CheckoutScreen(
            viewModel = viewModel,
            onBack = { isCheckingOut = false },
            onOrderSuccessViewTracking = { orderId ->
              isCheckingOut = false
              viewModel.selectOrder(orderId)
              viewModel.setTab(AppTab.ORDERS)
            }
          )
        }

        selectedProductId != null -> {
          ProductDetailScreen(
            productId = selectedProductId!!,
            viewModel = viewModel,
            onBack = { viewModel.selectProduct(null) }
          )
        }

        else -> {
          when (currentTab) {
            AppTab.HOME, AppTab.SHOP -> {
              ShopScreen(
                viewModel = viewModel,
                onProductClick = { id -> viewModel.selectProduct(id) },
                onOpenDrawer = { coroutineScope.launch { drawerState.open() } }
              )
            }
            AppTab.DEALS -> {
              DealsScreen(
                viewModel = viewModel,
                onProductClick = { id -> viewModel.selectProduct(id) }
              )
            }
            AppTab.MY_LIST -> {
              WishlistScreen(
                viewModel = viewModel,
                onProductClick = { id -> viewModel.selectProduct(id) }
              )
            }
            AppTab.INFO, AppTab.ACCOUNT -> {
              CustomerAccountScreen(
                viewModel = viewModel
              )
            }
            AppTab.ORDERS -> {
              OrderTrackingScreen(
                viewModel = viewModel
              )
            }
            AppTab.CART -> {
              CartScreen(
                viewModel = viewModel,
                onProceedToCheckout = { isCheckingOut = true }
              )
            }
            AppTab.NOTIFICATIONS -> {
              NotificationScreen(
                viewModel = viewModel
              )
            }
          }
        }
      }

      // FLOATING HEADS-UP PUSH NOTIFICATION BANNER
      headsUpNotif?.let { notif ->
        PushNotificationBanner(
          title = notif.title,
          body = notif.body,
          visible = true,
          onDismiss = { viewModel.dismissHeadsUpNotification() },
          onClick = {
            viewModel.dismissHeadsUpNotification()
            viewModel.markNotificationRead(notif.id)
            if (notif.relatedOrderId != null) {
              viewModel.selectOrder(notif.relatedOrderId)
              viewModel.setTab(AppTab.ORDERS)
            } else if (notif.type == "INVENTORY_ALERT") {
              viewModel.setTab(AppTab.HOME)
            } else {
              viewModel.setTab(AppTab.NOTIFICATIONS)
            }
          },
          modifier = Modifier.align(Alignment.TopCenter)
        )
      }

      // RESTRICTED ADMIN LOGIN DIALOG (SECRET CODE PROTECTED)
      if (showAdminLoginDialog) {
        AdminLoginDialog(
          viewModel = viewModel,
          onDismiss = { viewModel.dismissAdminLoginDialog() }
        )
      }
    }
  }
}
}
